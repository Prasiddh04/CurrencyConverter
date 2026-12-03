import java.math.BigDecimal;

/**
 * Represents a shared or monetary-union currency used across multiple countries/territories
 * (such as EUR, XAF, XOF, XCD, XPF, XCG).
 */
public class SharedCurrency extends Currency {

    private final String unionDescription;

    public SharedCurrency(String code, String name, String symbol,
                          BigDecimal usdReferenceRate, String unionDescription) {
        super(code, name, symbol, requireNonNullRate(code, usdReferenceRate));
        this.unionDescription = (unionDescription == null || unionDescription.trim().isEmpty())
            ? "Multi-Country Shared Currency"
            : unionDescription.trim();
    }

    private static BigDecimal requireNonNullRate(String code, BigDecimal rate) {
        if (rate == null) {
            throw new IllegalArgumentException("USD reference rate cannot be null for: " + code);
        }
        return rate;
    }

    public String getUnionDescription() {
        return unionDescription;
    }

    @Override
    public BigDecimal getRatePerUSD() {
        return getStoredUsdReferenceRate();
    }

    @Override
    public boolean isRateAvailable() {
        return true;
    }

    @Override
    public String getCurrencyClassification() {
        return "Shared Currency (" + unionDescription + ")";
    }
}
