import java.math.BigDecimal;

/**
 * Explicitly represents an official ISO 4217 currency whose USD reference rate
 * is absent from the offline dataset, avoiding invented rates or silent substitutions.
 */
public class UnavailableCurrency extends Currency {

    private final String reason;

    public UnavailableCurrency(String code, String name, String symbol, String reason) {
        super(code, name, symbol, null);
        this.reason = (reason == null || reason.trim().isEmpty())
            ? "Not present in the 2 December 2026 offline reference rate table."
            : reason.trim();
    }

    public String getReason() {
        return reason;
    }

    @Override
    public BigDecimal getRatePerUSD() {
        return null;
    }

    @Override
    public boolean isRateAvailable() {
        return false;
    }

    @Override
    public String getCurrencyClassification() {
        return "Rate Unavailable (" + reason + ")";
    }
}
