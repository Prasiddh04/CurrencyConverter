import java.math.BigDecimal;

/**
 * Represents a standard national or territorial currency with a valid USD reference rate.
 */
public class NationalCurrency extends Currency {

    public NationalCurrency(String code, String name, String symbol, BigDecimal usdReferenceRate) {
        super(code, name, symbol, requireNonNullRate(code, usdReferenceRate));
    }

    private static BigDecimal requireNonNullRate(String code, BigDecimal rate) {
        if (rate == null) {
            throw new IllegalArgumentException("USD reference rate cannot be null for: " + code);
        }
        return rate;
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
        return "National Currency";
    }
}
