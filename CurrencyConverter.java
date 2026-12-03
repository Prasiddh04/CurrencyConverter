import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 * Core mathematical conversion engine using USD triangulation and BigDecimal precision.
 * Operates polymorphically on Currency abstractions without knowing concrete currency subclasses.
 */
public class CurrencyConverter {

    private static final MathContext CALCULATION_CONTEXT = MathContext.DECIMAL128;

    /**
     * Converts an amount from source currency to target currency using USD triangulation:
     *   Step 1: Amount in USD = Source Amount / Source USD Rate
     *   Step 2: Target Amount = Amount in USD * Target USD Rate
     */
    public ConversionResult convert(BigDecimal amount, Currency source, Currency target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target currencies must not be null.");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Amount must not be null.");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative: " + amount.toPlainString());
        }

        validateCurrencyRate(source, "source");
        validateCurrencyRate(target, "target");

        BigDecimal sourceRate = source.getRatePerUSD();
        BigDecimal targetRate = target.getRatePerUSD();

        BigDecimal usdEquivalent = amount.divide(sourceRate, CALCULATION_CONTEXT);
        BigDecimal targetAmount = usdEquivalent.multiply(targetRate, CALCULATION_CONTEXT);

        return new ConversionResult(source, target, amount, usdEquivalent, targetAmount);
    }

    /**
     * Convenience helper returning the final rounded target amount (2 decimal places, HALF_UP).
     */
    public BigDecimal convertRounded(BigDecimal amount, Currency source, Currency target) {
        return convert(amount, source, target).getRoundedConvertedAmount();
    }

    private void validateCurrencyRate(Currency currency, String role) {
        if (!currency.isRateAvailable() || currency.getRatePerUSD() == null) {
            throw new IllegalStateException(
                "Exchange rate is unavailable in the offline dataset for " + role
                + " currency: " + currency.getCode() + " (" + currency.getName() + ")."
            );
        }
        if (currency.getRatePerUSD().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "Exchange rate must be strictly positive for " + role
                + " currency: " + currency.getCode()
            );
        }
    }

    public static BigDecimal roundForDisplay(BigDecimal value) {
        return value.setScale(ConversionResult.DISPLAY_SCALE, RoundingMode.HALF_UP);
    }
}
