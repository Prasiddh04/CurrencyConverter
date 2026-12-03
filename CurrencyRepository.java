import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Central in-memory repository providing O(1) HashMap lookups for currencies and countries,
 * while enforcing data integrity (no duplicate codes, no duplicate countries, no dangling mappings).
 */
public class CurrencyRepository {

    private final Map<String, Currency> currenciesByCode;
    private final List<Currency> sortedCurrencies;
    private final List<Country> sortedCountries;
    private final Map<String, Country> countriesByAlpha2;
    private final Map<String, Country> countriesByAlpha3;
    private final Map<String, Country> countriesByNameLower;
    private final Map<String, List<Country>> countriesByCurrencyCode;

    public CurrencyRepository() {
        this(CurrencyData.buildInitialCurrencies(), CountryData.buildCountries());
    }

    public CurrencyRepository(List<Currency> currencies, List<Country> countries) {
        if (currencies == null || countries == null) {
            throw new IllegalArgumentException("Currency and country lists must not be null.");
        }

        Map<String, Currency> currencyMap = new LinkedHashMap<>();
        for (Currency currency : currencies) {
            if (currency == null) {
                throw new IllegalArgumentException("Currency list cannot contain null entries.");
            }
            String code = currency.getCode();
            if (currencyMap.containsKey(code)) {
                throw new IllegalStateException("Duplicate ISO 4217 currency code detected: " + code);
            }
            currencyMap.put(code, currency);
        }

        Map<String, Country> alpha2Map = new HashMap<>();
        Map<String, Country> alpha3Map = new HashMap<>();
        Map<String, Country> nameMap = new HashMap<>();
        Map<String, List<Country>> byCurrency = new HashMap<>();
        Set<String> seenNames = new HashSet<>();

        for (Country country : countries) {
            if (country == null) {
                throw new IllegalArgumentException("Country list cannot contain null entries.");
            }
            String nameKey = country.getName().toLowerCase(Locale.ROOT);
            if (!seenNames.add(nameKey)) {
                throw new IllegalStateException("Duplicate country name detected: " + country.getName());
            }
            if (alpha2Map.containsKey(country.getAlpha2())) {
                throw new IllegalStateException("Duplicate ISO alpha-2 country code detected: " + country.getAlpha2());
            }
            if (alpha3Map.containsKey(country.getAlpha3())) {
                throw new IllegalStateException("Duplicate ISO alpha-3 country code detected: " + country.getAlpha3());
            }
            if (!currencyMap.containsKey(country.getCurrencyCode())) {
                throw new IllegalStateException(
                    "Invalid currency mapping for country '" + country.getName()
                    + "': unknown ISO 4217 code '" + country.getCurrencyCode() + "'"
                );
            }

            alpha2Map.put(country.getAlpha2(), country);
            alpha3Map.put(country.getAlpha3(), country);
            nameMap.put(nameKey, country);
            byCurrency.computeIfAbsent(country.getCurrencyCode(), k -> new ArrayList<>()).add(country);
        }

        List<Currency> currencyList = new ArrayList<>(currencyMap.values());
        currencyList.sort(Comparator.comparing(Currency::getCode));

        List<Country> countryList = new ArrayList<>(countries);
        countryList.sort(Comparator.comparing(Country::getName, String.CASE_INSENSITIVE_ORDER));

        for (Map.Entry<String, List<Country>> entry : byCurrency.entrySet()) {
            entry.getValue().sort(Comparator.comparing(Country::getName, String.CASE_INSENSITIVE_ORDER));
            entry.setValue(Collections.unmodifiableList(entry.getValue()));
        }

        this.currenciesByCode = Collections.unmodifiableMap(currencyMap);
        this.sortedCurrencies = Collections.unmodifiableList(currencyList);
        this.sortedCountries = Collections.unmodifiableList(countryList);
        this.countriesByAlpha2 = Collections.unmodifiableMap(alpha2Map);
        this.countriesByAlpha3 = Collections.unmodifiableMap(alpha3Map);
        this.countriesByNameLower = Collections.unmodifiableMap(nameMap);
        this.countriesByCurrencyCode = Collections.unmodifiableMap(byCurrency);
    }

    public Optional<Currency> findCurrencyByCode(String isoCode) {
        if (isoCode == null) {
            return Optional.empty();
        }
        String normalized = isoCode.trim().toUpperCase(Locale.ROOT);
        if (!normalized.matches("[A-Z]{3}")) {
            return Optional.empty();
        }
        return Optional.ofNullable(currenciesByCode.get(normalized));
    }

    public Currency requireCurrencyByCode(String isoCode) {
        if (isoCode == null || !isoCode.trim().toUpperCase(Locale.ROOT).matches("[A-Z]{3}")) {
            throw new IllegalArgumentException(
                "Invalid ISO 4217 currency code '" + isoCode + "'. Expected a 3-letter code (e.g., INR, USD, GBP)."
            );
        }
        String normalized = isoCode.trim().toUpperCase(Locale.ROOT);
        Currency currency = currenciesByCode.get(normalized);
        if (currency == null) {
            throw new IllegalArgumentException("Unsupported currency code: " + normalized);
        }
        return currency;
    }

    public Optional<Country> findCountryExact(String query) {
        if (query == null || query.trim().isEmpty()) {
            return Optional.empty();
        }
        String trimmed = query.trim();
        String upper = trimmed.toUpperCase(Locale.ROOT);
        if (countriesByAlpha2.containsKey(upper)) {
            return Optional.of(countriesByAlpha2.get(upper));
        }
        if (countriesByAlpha3.containsKey(upper)) {
            return Optional.of(countriesByAlpha3.get(upper));
        }
        return Optional.ofNullable(countriesByNameLower.get(trimmed.toLowerCase(Locale.ROOT)));
    }

    public List<Country> searchCountries(String query) {
        if (query == null || query.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String qLower = query.trim().toLowerCase(Locale.ROOT);
        String qUpper = query.trim().toUpperCase(Locale.ROOT);

        List<Country> matches = new ArrayList<>();
        for (Country country : sortedCountries) {
            if (country.getName().toLowerCase(Locale.ROOT).contains(qLower)
                || country.getAlpha2().equals(qUpper)
                || country.getAlpha3().equals(qUpper)
                || country.getCurrencyCode().equals(qUpper)
                || country.getCurrencyName().toLowerCase(Locale.ROOT).contains(qLower)) {
                matches.add(country);
            }
        }
        return matches;
    }

    public List<Currency> searchCurrencies(String query) {
        if (query == null || query.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String qLower = query.trim().toLowerCase(Locale.ROOT);
        String qUpper = query.trim().toUpperCase(Locale.ROOT);

        List<Currency> matches = new ArrayList<>();
        for (Currency currency : sortedCurrencies) {
            if (currency.getCode().contains(qUpper)
                || currency.getName().toLowerCase(Locale.ROOT).contains(qLower)) {
                matches.add(currency);
            }
        }
        return matches;
    }

    public List<Country> getCountriesUsingCurrency(String currencyCode) {
        if (currencyCode == null) {
            return Collections.emptyList();
        }
        return countriesByCurrencyCode.getOrDefault(
            currencyCode.trim().toUpperCase(Locale.ROOT),
            Collections.emptyList()
        );
    }

    public List<Currency> getAllCurrencies() {
        return sortedCurrencies;
    }

    public List<Country> getAllCountries() {
        return sortedCountries;
    }

    public int getCurrencyCount() {
        return sortedCurrencies.size();
    }

    public int getCountryCount() {
        return sortedCountries.size();
    }
}
