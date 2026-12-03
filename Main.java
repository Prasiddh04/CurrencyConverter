import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;

/**
 * Menu-driven offline console application for Global Currency Conversion (200+ countries/territories).
 */
public class Main {

    private static final int PAGE_SIZE = 25;

    private final CurrencyRepository repository;
    private final CurrencyConverter converter;
    private final Scanner scanner;

    public Main(CurrencyRepository repository, CurrencyConverter converter, Scanner scanner) {
        this.repository = repository;
        this.converter = converter;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        try {
            CurrencyRepository repository = new CurrencyRepository();
            CurrencyConverter converter = new CurrencyConverter();
            try (Scanner scanner = new Scanner(System.in)) {
                Main app = new Main(repository, converter, scanner);
                app.run();
            }
        } catch (Exception ex) {
            System.err.println("Startup error: " + ex.getMessage());
        }
    }

    public void run() {
        printBanner();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = promptLine("Choose an option (1-6): ");

            switch (choice) {
                case "1":
                    handleConversionFlow();
                    break;
                case "2":
                    handleViewAllCountries();
                    break;
                case "3":
                    handleSearchCountry();
                    break;
                case "4":
                    handleSearchCurrency();
                    break;
                case "5":
                    handleViewAllCurrencies();
                    break;
                case "6":
                    running = false;
                    System.out.println("\nThank you for using the Offline Global Currency Converter. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid menu choice. Please enter a number from 1 to 6.");
                    break;
            }
        }
    }

    private void printBanner() {
        System.out.println("=========================================================================");
        System.out.println("          GLOBAL CURRENCY CONVERTER (OFFLINE JAVA OOP EDITION)");
        System.out.println("=========================================================================");
        System.out.printf("Supported Countries/Territories : %d%n", repository.getCountryCount());
        System.out.printf("Supported Unique Currencies     : %d%n", repository.getCurrencyCount());
        System.out.println("Central Reference Currency      : USD (1 USD = X currency units)");
        System.out.println("Reference Dataset Date          : " + CurrencyData.DATASET_REFERENCE_DATE);
        System.out.println("Notice: Rates are static offline educational values, not live quotes.");
        System.out.println("=========================================================================");
    }

    private void printMenu() {
        System.out.println("\n------------------------------ MAIN MENU --------------------------------");
        System.out.println("1. Convert Currency (by ISO Code or Country)");
        System.out.println("2. View All Supported Countries");
        System.out.println("3. Search Country by Name or ISO Code");
        System.out.println("4. Search Currency by Name or ISO Code");
        System.out.println("5. View All Supported Currencies");
        System.out.println("6. Exit");
        System.out.println("-------------------------------------------------------------------------");
    }

    private void handleConversionFlow() {
        boolean another = true;
        while (another) {
            System.out.println("\n--- CURRENCY CONVERSION ---");
            System.out.println("Tip: Enter a 3-letter ISO currency code (e.g., INR, GBP, HKD) or a country name/code.");
            System.out.println("     Type 'BACK' at any prompt to return to the main menu.");

            Currency source = promptForCurrency("SOURCE CURRENCY: ");
            if (source == null) {
                return;
            }

            Currency target = promptForCurrency("TARGET CURRENCY: ");
            if (target == null) {
                return;
            }

            BigDecimal amount = promptForAmount("AMOUNT: ");
            if (amount == null) {
                return;
            }

            try {
                ConversionResult result = converter.convert(amount, source, target);
                displayConversionResult(result);
            } catch (IllegalStateException | IllegalArgumentException ex) {
                System.out.println("\nConversion Error: " + ex.getMessage());
            }

            another = promptYesNo("\nPerform another conversion? (Y/N): ");
        }
    }

    private Currency promptForCurrency(String prompt) {
        while (true) {
            String input = promptLine(prompt);
            if (input.equalsIgnoreCase("BACK")) {
                return null;
            }
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Enter an ISO currency code (e.g., USD, INR) or country name.");
                continue;
            }

            // 1. Try direct ISO 4217 currency code match
            Optional<Currency> byCode = repository.findCurrencyByCode(input);
            if (byCode.isPresent()) {
                Currency currency = byCode.get();
                if (!currency.isRateAvailable()) {
                    System.out.println("Selected currency rate is unavailable: " + currency);
                    System.out.println("Please choose a currency with an available USD reference rate.");
                    continue;
                }
                return currency;
            }

            // 2. Try exact country name or ISO alpha-2 / alpha-3 country code
            Optional<Country> exactCountry = repository.findCountryExact(input);
            if (exactCountry.isPresent()) {
                Country country = exactCountry.get();
                Currency currency = repository.requireCurrencyByCode(country.getCurrencyCode());
                System.out.printf("Resolved '%s' -> %s (%s)%n",
                    country.getName(), currency.getName(), currency.getCode());
                if (!currency.isRateAvailable()) {
                    System.out.println("Selected currency rate is unavailable: " + currency);
                    System.out.println("Please choose a country/currency with an available USD reference rate.");
                    continue;
                }
                return currency;
            }

            // 3. Try partial country or currency search to assist the user
            List<Country> countryMatches = repository.searchCountries(input);
            List<Currency> currencyMatches = repository.searchCurrencies(input);

            if (countryMatches.size() == 1) {
                Country c = countryMatches.get(0);
                Currency currency = repository.requireCurrencyByCode(c.getCurrencyCode());
                System.out.printf("Matched country '%s' -> %s (%s)%n",
                    c.getName(), currency.getName(), currency.getCode());
                if (!currency.isRateAvailable()) {
                    System.out.println("Selected currency rate is unavailable: " + currency);
                    continue;
                }
                return currency;
            }

            if (!currencyMatches.isEmpty() || !countryMatches.isEmpty()) {
                System.out.println("Multiple or partial matches found. Please enter an exact ISO code:");
                int shown = 0;
                for (Currency cur : currencyMatches) {
                    if (shown++ >= 8) break;
                    System.out.println("  Currency: " + cur);
                }
                for (Country c : countryMatches) {
                    if (shown++ >= 12) break;
                    System.out.println("  Country : " + c);
                }
            } else {
                System.out.println("Unsupported currency or invalid ISO code: '" + input + "'.");
            }
        }
    }

    private BigDecimal promptForAmount(String prompt) {
        while (true) {
            String raw = promptLine(prompt);
            if (raw.equalsIgnoreCase("BACK")) {
                return null;
            }
            if (raw.isEmpty()) {
                System.out.println("Amount cannot be empty. Enter a valid non-negative number.");
                continue;
            }

            String sanitized = raw.replace(",", "");
            try {
                BigDecimal amount = new BigDecimal(sanitized);
                if (amount.compareTo(BigDecimal.ZERO) < 0) {
                    System.out.println("Invalid amount: negative amounts are not allowed.");
                    continue;
                }
                return amount;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid numeric input '" + raw + "'. Please enter digits only (e.g., 100 or 15.50).");
            }
        }
    }

    private void displayConversionResult(ConversionResult result) {
        Currency src = result.getSourceCurrency();
        Currency tgt = result.getTargetCurrency();

        System.out.println("\n========================= CONVERSION RESULT =============================");
        System.out.printf("Source Currency      : %s (%s) [%s]%n", src.getName(), src.getCode(), src.getSymbol());
        System.out.printf("Target Currency      : %s (%s) [%s]%n", tgt.getName(), tgt.getCode(), tgt.getSymbol());
        System.out.printf("Source USD Ref Rate  : 1 USD = %s %s%n", src.getRatePerUSD().toPlainString(), src.getCode());
        System.out.printf("Target USD Ref Rate  : 1 USD = %s %s%n", tgt.getRatePerUSD().toPlainString(), tgt.getCode());
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("Entered Amount       : %s %s%n",
            formatMoney(result.getSourceAmount()), src.getCode());
        System.out.printf("USD Equivalent       : %s USD (exact: %s USD)%n",
            formatMoney(result.getRoundedUsdEquivalent()),
            result.getUsdEquivalent().setScale(6, RoundingMode.HALF_UP).toPlainString());
        System.out.printf("Converted Amount     : %s %s (%s%s)%n",
            formatMoney(result.getRoundedConvertedAmount()), tgt.getCode(),
            tgt.getSymbol(), formatMoney(result.getRoundedConvertedAmount()));
        if (result.getSourceAmount().compareTo(BigDecimal.ZERO) == 0) {
            System.out.println("Note                 : Zero amount converts to 0.00.");
        }
        System.out.println("Dataset Notice       : Static offline reference rates (" + CurrencyData.DATASET_REFERENCE_DATE + ").");
        System.out.println("=========================================================================");
    }

    private void handleViewAllCountries() {
        List<Country> countries = repository.getAllCountries();
        int total = countries.size();
        System.out.printf("%n=== ALL SUPPORTED COUNTRIES & TERRITORIES (%d TOTAL) ===%n", total);

        for (int start = 0; start < total; start += PAGE_SIZE) {
            int end = Math.min(start + PAGE_SIZE, total);
            printCountryTableHeader();
            for (int i = start; i < end; i++) {
                printCountryRow(i + 1, countries.get(i));
            }
            System.out.printf("Showing %d-%d of %d.%n", start + 1, end, total);

            if (end < total) {
                String input = promptLine("Press Enter for next page, or type 'Q' to stop viewing: ");
                if (input.equalsIgnoreCase("Q")) {
                    break;
                }
            }
        }
    }

    private void handleSearchCountry() {
        String query = promptLine("\nEnter country name or ISO alpha-2/alpha-3 code: ");
        List<Country> matches = repository.searchCountries(query);
        if (matches.isEmpty()) {
            System.out.println("No supported country matched '" + query + "'.");
            return;
        }

        System.out.printf("%nFound %d matching countr%s:%n", matches.size(), matches.size() == 1 ? "y" : "ies");
        printCountryTableHeader();
        for (int i = 0; i < matches.size(); i++) {
            printCountryRow(i + 1, matches.get(i));
        }
    }

    private void handleSearchCurrency() {
        String query = promptLine("\nEnter currency name or ISO 4217 code (e.g., INR, Euro): ");
        List<Currency> matches = repository.searchCurrencies(query);
        if (matches.isEmpty()) {
            System.out.println("No supported currency matched '" + query + "'.");
            return;
        }

        System.out.printf("%nFound %d matching currenc%s:%n", matches.size(), matches.size() == 1 ? "y" : "ies");
        for (Currency currency : matches) {
            System.out.println("-------------------------------------------------------------------------");
            System.out.printf("Code           : %s%n", currency.getCode());
            System.out.printf("Name           : %s%n", currency.getName());
            System.out.printf("Symbol         : %s%n", currency.getSymbol());
            System.out.printf("Classification : %s%n", currency.getCurrencyClassification());
            System.out.printf("USD Rate       : %s%n",
                currency.isRateAvailable()
                    ? "1 USD = " + currency.getRatePerUSD().toPlainString() + " " + currency.getCode()
                    : "Unavailable in offline dataset");

            List<Country> users = repository.getCountriesUsingCurrency(currency.getCode());
            if (!users.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < users.size(); i++) {
                    if (i > 0) sb.append(", ");
                    sb.append(users.get(i).getName()).append(" (").append(users.get(i).getAlpha2()).append(")");
                }
                System.out.println("Used In        : " + sb);
            }
        }
        System.out.println("-------------------------------------------------------------------------");
    }

    private void handleViewAllCurrencies() {
        List<Currency> currencies = repository.getAllCurrencies();
        System.out.printf("%n=== ALL SUPPORTED CURRENCIES (%d UNIQUE ISO CODES) ===%n", currencies.size());
        System.out.printf("%-4s %-5s %-42s %-8s %-15s %-10s%n",
            "#", "Code", "Currency Name", "Symbol", "Units per USD", "Countries");
        System.out.println("-------------------------------------------------------------------------------------------");

        for (int i = 0; i < currencies.size(); i++) {
            Currency c = currencies.get(i);
            String rate = c.isRateAvailable() ? c.getRatePerUSD().toPlainString() : "UNAVAILABLE";
            int countryCount = repository.getCountriesUsingCurrency(c.getCode()).size();
            System.out.printf("%-4d %-5s %-42s %-8s %-15s %-10d%n",
                i + 1,
                c.getCode(),
                truncate(c.getName(), 42),
                truncate(c.getSymbol(), 8),
                rate,
                countryCount);
        }
    }

    private void printCountryTableHeader() {
        System.out.printf("%-4s %-38s %-4s %-4s %-36s %-5s %-7s %-14s%n",
            "#", "Country", "A2", "A3", "Official Currency", "ISO", "Symbol", "Per 1 USD");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
    }

    private void printCountryRow(int index, Country country) {
        Currency currency = repository.requireCurrencyByCode(country.getCurrencyCode());
        String rateStr = currency.isRateAvailable()
            ? currency.getRatePerUSD().toPlainString()
            : "UNAVAILABLE";
        System.out.printf("%-4d %-38s %-4s %-4s %-36s %-5s %-7s %-14s%n",
            index,
            truncate(country.getName(), 38),
            country.getAlpha2(),
            country.getAlpha3(),
            truncate(country.getCurrencyName(), 36),
            country.getCurrencyCode(),
            truncate(currency.getSymbol(), 7),
            rateStr);
    }

    private String promptLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return "6";
        }
        return scanner.nextLine().trim();
    }

    private boolean promptYesNo(String prompt) {
        while (true) {
            String ans = promptLine(prompt).toUpperCase(Locale.ROOT);
            if (ans.equals("Y") || ans.equals("YES")) {
                return true;
            }
            if (ans.equals("N") || ans.equals("NO")) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }

    private static String formatMoney(BigDecimal value) {
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);
        nf.setGroupingUsed(true);
        return nf.format(value.setScale(2, RoundingMode.HALF_UP));
    }

    private static String truncate(String text, int maxLen) {
        if (text.length() <= maxLen) {
            return text;
        }
        return text.substring(0, maxLen - 3) + "...";
    }
}
