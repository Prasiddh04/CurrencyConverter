import java.math.BigDecimal;

/**
 * Represents the central USD base anchor currency (1 USD = 1.0000 USD).
 */
public class BaseAnchorCurrency extends Currency {

    public BaseAnchorCurrency(String code, String name, String symbol, BigDecimal usdReferenceRate) {
        super(code, name, symbol, requireNonNullRate(code, usdReferenceRate));
        if (usdReferenceRate.compareTo(BigDecimal.ONE) != 0) {
            throw new IllegalArgumentException("Base anchor currency rate must equal 1.0000: " + code);
        }
    }

    private static BigDecimal requireNonNullRate(String code, BigDecimal rate) {
        if (rate == null) {
            throw new IllegalArgumentException("Base anchor rate cannot be null for: " + code);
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
        return "Base Anchor Currency";
    }
}
