import java.math.BigDecimal;
import java.util.Objects;

/**
 * Abstract parent class representing an ISO 4217 currency anchored to USD.
 * Demonstrates abstraction and encapsulation of currency state and validation.
 */
public abstract class Currency {

    private final String code;
    private final String name;
    private final String symbol;
    private final BigDecimal usdReferenceRate;

    protected Currency(String code, String name, String symbol, BigDecimal usdReferenceRate) {
        if (code == null || !code.trim().toUpperCase().matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Invalid ISO 4217 currency code: " + code);
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Currency name cannot be blank for code: " + code);
        }
        if (usdReferenceRate != null && usdReferenceRate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "USD reference rate must be strictly positive for currency: " + code
            );
        }

        this.code = code.trim().toUpperCase();
        this.name = name.trim();
        this.symbol = (symbol == null || symbol.trim().isEmpty()) ? this.code : symbol.trim();
        this.usdReferenceRate = usdReferenceRate;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    protected BigDecimal getStoredUsdReferenceRate() {
        return usdReferenceRate;
    }

    /**
     * Returns how many units of this currency equal 1 USD, or null if unavailable.
     */
    public abstract BigDecimal getRatePerUSD();

    /**
     * Returns true if a valid positive USD reference rate is available.
     */
    public abstract boolean isRateAvailable();

    /**
     * Returns a descriptive classification of this currency implementation.
     */
    public abstract String getCurrencyClassification();

    @Override
    public String toString() {
        String rateDisplay = isRateAvailable()
            ? getRatePerUSD().toPlainString() + " per USD"
            : "Rate Unavailable";
        return String.format("%s (%s) [%s] - %s", name, code, symbol, rateDisplay);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Currency)) {
            return false;
        }
        Currency other = (Currency) obj;
        return code.equals(other.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
