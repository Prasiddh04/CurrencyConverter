import java.util.Objects;

/**
 * Represents a country or territory with ISO 3166-1 identifiers and its official ISO 4217 currency code.
 */
public class Country {

    private final String name;
    private final String alpha2;
    private final String alpha3;
    private final String currencyName;
    private final String currencyCode;

    public Country(String name, String alpha2, String alpha3,
                   String currencyName, String currencyCode) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Country name cannot be blank.");
        }
        if (alpha2 == null || !alpha2.trim().toUpperCase().matches("[A-Z]{2}")) {
            throw new IllegalArgumentException("Invalid ISO 3166-1 alpha-2 code for " + name + ": " + alpha2);
        }
        if (alpha3 == null || !alpha3.trim().toUpperCase().matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Invalid ISO 3166-1 alpha-3 code for " + name + ": " + alpha3);
        }
        if (currencyName == null || currencyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Official currency name cannot be blank for " + name);
        }
        if (currencyCode == null || !currencyCode.trim().toUpperCase().matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Invalid ISO 4217 currency code for " + name + ": " + currencyCode);
        }

        this.name = name.trim();
        this.alpha2 = alpha2.trim().toUpperCase();
        this.alpha3 = alpha3.trim().toUpperCase();
        this.currencyName = currencyName.trim();
        this.currencyCode = currencyCode.trim().toUpperCase();
    }

    public String getName() {
        return name;
    }

    public String getAlpha2() {
        return alpha2;
    }

    public String getAlpha3() {
        return alpha3;
    }

    public String getCurrencyName() {
        return currencyName;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    @Override
    public String toString() {
        return String.format("%s (%s/%s) - %s [%s]",
            name, alpha2, alpha3, currencyName, currencyCode);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Country)) {
            return false;
        }
        Country other = (Country) obj;
        return alpha2.equals(other.alpha2) && alpha3.equals(other.alpha3);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alpha2, alpha3);
    }
}
