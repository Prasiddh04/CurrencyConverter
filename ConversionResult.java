import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Immutable result object encapsulating all details of a USD-triangulated conversion.
 */
public final class ConversionResult {

    public static final int DISPLAY_SCALE = 2;

    private final Currency sourceCurrency;
    private final Currency targetCurrency;
    private final BigDecimal sourceAmount;
    private final BigDecimal usdEquivalent;
    private final BigDecimal convertedAmount;

    public ConversionResult(Currency sourceCurrency,
                            Currency targetCurrency,
                            BigDecimal sourceAmount,
                            BigDecimal usdEquivalent,
                            BigDecimal convertedAmount) {
        this.sourceCurrency = sourceCurrency;
        this.targetCurrency = targetCurrency;
        this.sourceAmount = sourceAmount;
        this.usdEquivalent = usdEquivalent;
        this.convertedAmount = convertedAmount;
    }

    public Currency getSourceCurrency() {
        return sourceCurrency;
    }

    public Currency getTargetCurrency() {
        return targetCurrency;
    }

    public BigDecimal getSourceAmount() {
        return sourceAmount;
    }

    public BigDecimal getUsdEquivalent() {
        return usdEquivalent;
    }

    public BigDecimal getRoundedUsdEquivalent() {
        return usdEquivalent.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP);
    }

    public BigDecimal getConvertedAmount() {
        return convertedAmount;
    }

    public BigDecimal getRoundedConvertedAmount() {
        return convertedAmount.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP);
    }

    public BigDecimal getRoundedSourceAmount() {
        return sourceAmount.setScale(DISPLAY_SCALE, RoundingMode.HALF_UP);
    }
}
