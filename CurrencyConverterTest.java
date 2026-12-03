import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Pure-Java automated verification suite covering dataset integrity,
 * BigDecimal USD triangulation math, shared currencies, OOP polymorphism,
 * and edge-case validation.
 */
public class CurrencyConverterTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("Running CurrencyConverter Automated Test Suite...\n");

        CurrencyRepository repo = new CurrencyRepository();
        CurrencyConverter converter = new CurrencyConverter();

        testDatasetIntegrity(repo);
        testAllSuppliedRatesPresent(repo);
        testCoreConversions(repo, converter);
        testSameCurrencyConversions(repo, converter);
        testSharedCurrencies(repo, converter);
        testValidationAndErrorHandling(repo, converter);
        testPolymorphism(converter);

        System.out.println("\n=========================================");
        System.out.printf("Tests Passed: %d | Tests Failed: %d%n", passed, failed);
        System.out.println("=========================================");

        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testDatasetIntegrity(CurrencyRepository repo) {
        assertTrue("Country count >= 150 (actual: " + repo.getCountryCount() + ")",
            repo.getCountryCount() >= 150);
        assertTrue("Unique currency count >= 153 (actual: " + repo.getCurrencyCount() + ")",
            repo.getCurrencyCount() >= 153);

        Currency kpw = repo.requireCurrencyByCode("KPW");
        assertTrue("KPW is explicitly UnavailableCurrency", kpw instanceof UnavailableCurrency);
        assertTrue("KPW rate marked unavailable", !kpw.isRateAvailable());
        assertEquals("North Korea maps to KPW", "KPW",
            repo.findCountryExact("North Korea").orElseThrow().getCurrencyCode());
    }

    private static void testAllSuppliedRatesPresent(CurrencyRepository repo) {
        Map<String, String> expectedRates = new LinkedHashMap<>();
        expectedRates.put("USD", "1.0000");
        expectedRates.put("AFN", "67.405");
        expectedRates.put("ALL", "82.44");
        expectedRates.put("DZD", "137.74");
        expectedRates.put("AOA", "918.91");
        expectedRates.put("ARS", "1616.69");
        expectedRates.put("AMD", "360.02");
        expectedRates.put("AWG", "1.7907");
        expectedRates.put("AZN", "1.7002");
        expectedRates.put("BSD", "1.0084");
        expectedRates.put("BHD", "0.376");
        expectedRates.put("BDT", "125.35");
        expectedRates.put("BBD", "2.0324");
        expectedRates.put("BYN", "3.0172");
        expectedRates.put("BZD", "2.0265");
        expectedRates.put("BMD", "1.0000");
        expectedRates.put("BTN", "92.56");
        expectedRates.put("BOB", "11.934");
        expectedRates.put("BAM", "1.796");
        expectedRates.put("BWP", "14.101");
        expectedRates.put("BRL", "5.5784");
        expectedRates.put("BND", "1.2923");
        expectedRates.put("BIF", "3014.78");
        expectedRates.put("KHR", "4077.64");
        expectedRates.put("CVE", "101.25");
        expectedRates.put("XCG", "1.7992");
        expectedRates.put("KYD", "0.8372");
        expectedRates.put("XAF", "602.35");
        expectedRates.put("XPF", "109.88");
        expectedRates.put("CLP", "1028.61");
        expectedRates.put("COP", "3466.49");
        expectedRates.put("KMF", "452.92");
        expectedRates.put("CDF", "2285.21");
        expectedRates.put("CRC", "442.21");
        expectedRates.put("CUP", "24.00");
        expectedRates.put("CZK", "22.371");
        expectedRates.put("DKK", "6.8663");
        expectedRates.put("DJF", "177.73");
        expectedRates.put("DOP", "61.524");
        expectedRates.put("XCD", "2.7338");
        expectedRates.put("EGP", "54.118");
        expectedRates.put("ERN", "15.177");
        expectedRates.put("ETB", "162.52");
        expectedRates.put("FKP", "0.76647");
        expectedRates.put("FJD", "2.298");
        expectedRates.put("GMD", "73.70");
        expectedRates.put("GEL", "2.5889");
        expectedRates.put("GHS", "11.878");
        expectedRates.put("GIP", "0.77594");
        expectedRates.put("GTQ", "7.6451");
        expectedRates.put("GNF", "8878.00");
        expectedRates.put("GYD", "211.09");
        expectedRates.put("HTG", "131.05");
        expectedRates.put("HNL", "26.898");
        expectedRates.put("HUF", "338.88");
        expectedRates.put("ISK", "125.95");
        expectedRates.put("IDR", "18371.00");
        expectedRates.put("IRR", "1968443.00");
        expectedRates.put("IQD", "1515.20");
        expectedRates.put("ILS", "3.2572");
        expectedRates.put("JMD", "157.22");
        expectedRates.put("JOD", "0.709");
        expectedRates.put("JPY", "160.48");
        expectedRates.put("KZT", "455.33");
        expectedRates.put("KES", "130.08");
        expectedRates.put("KWD", "0.31095");
        expectedRates.put("KGS", "87.52");
        expectedRates.put("LAK", "22479.00");
        expectedRates.put("LBP", "90242.00");
        expectedRates.put("LSL", "17.42");
        expectedRates.put("LRD", "163.65");
        expectedRates.put("LYD", "6.4849");
        expectedRates.put("MOP", "8.0781");
        expectedRates.put("MKD", "56.682");
        expectedRates.put("MGA", "4605.47");
        expectedRates.put("MWK", "1734.60");
        expectedRates.put("MYR", "4.1442");
        expectedRates.put("MVR", "15.438");
        expectedRates.put("MRU", "40.739");
        expectedRates.put("MUR", "47.343");
        expectedRates.put("MXN", "19.631");
        expectedRates.put("MDL", "18.47");
        expectedRates.put("MNT", "3611.33");
        expectedRates.put("MAD", "10.082");
        expectedRates.put("MZN", "63.731");
        expectedRates.put("MMK", "2099.43");
        expectedRates.put("NAD", "17.43");
        expectedRates.put("NPR", "148.18");
        expectedRates.put("TWD", "32.95");
        expectedRates.put("NIO", "36.624");
        expectedRates.put("NGN", "1374.98");
        expectedRates.put("NOK", "9.8117");
        expectedRates.put("OMR", "0.3845");
        expectedRates.put("PKR", "276.96");
        expectedRates.put("PAB", "1.0011");
        expectedRates.put("PGK", "4.5303");
        expectedRates.put("PYG", "6325.00");
        expectedRates.put("PEN", "3.4774");
        expectedRates.put("PHP", "63.868");
        expectedRates.put("PLN", "4.0787");
        expectedRates.put("QAR", "3.64");
        expectedRates.put("RON", "4.9064");
        expectedRates.put("RUB", "82.86");
        expectedRates.put("RWF", "1478.65");
        expectedRates.put("SHP", "0.76647");
        expectedRates.put("SVC", "8.7533");
        expectedRates.put("WST", "2.8085");
        expectedRates.put("STN", "22.246");
        expectedRates.put("SAR", "3.75");
        expectedRates.put("RSD", "108.06");
        expectedRates.put("SCR", "14.42");
        expectedRates.put("SLE", "23.063");
        expectedRates.put("SBD", "8.0974");
        expectedRates.put("SOS", "571.01");
        expectedRates.put("ZAR", "17.364");
        expectedRates.put("KRW", "1327.57");
        expectedRates.put("SSP", "6050.00");
        expectedRates.put("SDG", "600.16");
        expectedRates.put("SRD", "37.235");
        expectedRates.put("SZL", "17.421");
        expectedRates.put("SEK", "10.292");
        expectedRates.put("CHF", "0.84457");
        expectedRates.put("SYP", "122.12");
        expectedRates.put("TJS", "9.2926");
        expectedRates.put("TZS", "2681.24");
        expectedRates.put("THB", "33.947");
        expectedRates.put("TOP", "2.4385");
        expectedRates.put("TTD", "6.7478");
        expectedRates.put("TND", "3.0744");
        expectedRates.put("TRY", "50.84");
        expectedRates.put("TMT", "3.50");
        expectedRates.put("UGX", "4299.76");
        expectedRates.put("UAH", "45.171");
        expectedRates.put("UYU", "40.84");
        expectedRates.put("UZS", "12018.00");
        expectedRates.put("VUV", "121.97");
        expectedRates.put("VES", "929.11");
        expectedRates.put("VND", "26023.00");
        expectedRates.put("XOF", "602.35");
        expectedRates.put("YER", "236.66");
        expectedRates.put("ZMW", "21.03");
        expectedRates.put("ZWG", "26.83");
        expectedRates.put("EUR", "0.91827");
        expectedRates.put("GBP", "0.76647");
        expectedRates.put("INR", "92.56");
        expectedRates.put("CAD", "1.4258");
        expectedRates.put("AUD", "1.5069");
        expectedRates.put("SGD", "1.2923");
        expectedRates.put("AED", "3.6725");
        expectedRates.put("NZD", "1.8400");
        expectedRates.put("HKD", "7.8428");
        expectedRates.put("LKR", "332.76");
        expectedRates.put("CNY", "6.6566");

        for (Map.Entry<String, String> entry : expectedRates.entrySet()) {
            Currency c = repo.requireCurrencyByCode(entry.getKey());
            assertTrue("Rate available for " + entry.getKey(), c.isRateAvailable());
            assertBigDecimalEquals("Exact rate for " + entry.getKey(),
                new BigDecimal(entry.getValue()), c.getRatePerUSD());
        }
    }

    private static void testCoreConversions(CurrencyRepository repo, CurrencyConverter converter) {
        verifyConversion(repo, converter, "15", "GBP", "INR", "1811.42");
        verifyConversion(repo, converter, "100", "USD", "INR", "9256.00");
        verifyConversion(repo, converter, "1000", "INR", "HKD", "84.73");
        verifyConversion(repo, converter, "100", "EUR", "GBP", "83.47");
        verifyConversion(repo, converter, "100", "HKD", "USD", "12.75");
        verifyConversion(repo, converter, "100", "USD", "USD", "100.00");
    }

    private static void verifyConversion(CurrencyRepository repo, CurrencyConverter converter,
                                         String amountStr, String srcCode, String tgtCode,
                                         String expectedRoundedStr) {
        Currency src = repo.requireCurrencyByCode(srcCode);
        Currency tgt = repo.requireCurrencyByCode(tgtCode);
        BigDecimal amount = new BigDecimal(amountStr);

        ConversionResult result = converter.convert(amount, src, tgt);

        BigDecimal expectedUsd = amount.divide(src.getRatePerUSD(), MathContext.DECIMAL128)
            .setScale(2, RoundingMode.HALF_UP);
        assertBigDecimalEquals(amountStr + " " + srcCode + " -> " + tgtCode + " USD eq",
            expectedUsd, result.getRoundedUsdEquivalent());

        assertBigDecimalEquals(amountStr + " " + srcCode + " -> " + tgtCode + " converted",
            new BigDecimal(expectedRoundedStr), result.getRoundedConvertedAmount());
    }

    private static void testSameCurrencyConversions(CurrencyRepository repo, CurrencyConverter converter) {
        String[] codes = {"USD", "INR", "GBP", "EUR", "JPY", "KWD", "IRR"};
        for (String code : codes) {
            Currency c = repo.requireCurrencyByCode(code);
            ConversionResult r = converter.convert(new BigDecimal("250.75"), c, c);
            assertBigDecimalEquals("Same-currency conversion for " + code,
                new BigDecimal("250.75"), r.getRoundedConvertedAmount());
        }
    }

    private static void testSharedCurrencies(CurrencyRepository repo, CurrencyConverter converter) {
        Country de = repo.findCountryExact("Germany").orElseThrow();
        Country fr = repo.findCountryExact("France").orElseThrow();
        Country it = repo.findCountryExact("Italy").orElseThrow();
        Currency eurDe = repo.requireCurrencyByCode(de.getCurrencyCode());
        Currency eurFr = repo.requireCurrencyByCode(fr.getCurrencyCode());
        Currency eurIt = repo.requireCurrencyByCode(it.getCurrencyCode());

        assertTrue("Germany, France, Italy share same EUR object",
            eurDe == eurFr && eurFr == eurIt && eurDe instanceof SharedCurrency);

        List<Country> xafCountries = repo.getCountriesUsingCurrency("XAF");
        List<Country> xofCountries = repo.getCountriesUsingCurrency("XOF");
        List<Country> xcdCountries = repo.getCountriesUsingCurrency("XCD");

        assertTrue("XAF shared by 6 countries", xafCountries.size() == 6);
        assertTrue("XOF shared by 8 countries", xofCountries.size() == 8);
        assertTrue("XCD shared by 6 countries", xcdCountries.size() == 6);

        // XAF and XOF have identical peg to EUR (602.35 per USD), so 1000 XAF == 1000.00 XOF
        ConversionResult xafToXof = converter.convert(
            new BigDecimal("1000"),
            repo.requireCurrencyByCode("XAF"),
            repo.requireCurrencyByCode("XOF")
        );
        assertBigDecimalEquals("1000 XAF to XOF", new BigDecimal("1000.00"), xafToXof.getRoundedConvertedAmount());
    }

    private static void testValidationAndErrorHandling(CurrencyRepository repo, CurrencyConverter converter) {
        Currency usd = repo.requireCurrencyByCode("USD");
        Currency inr = repo.requireCurrencyByCode("INR");
        Currency kpw = repo.requireCurrencyByCode("KPW");

        // Invalid ISO codes
        assertTrue("Empty code lookup empty", repo.findCurrencyByCode("").isEmpty());
        assertTrue("2-letter code lookup empty", repo.findCurrencyByCode("US").isEmpty());
        assertTrue("Unknown code lookup empty", repo.findCurrencyByCode("ZZZ").isEmpty());
        assertThrows("requireCurrencyByCode rejects invalid ISO",
            IllegalArgumentException.class, () -> repo.requireCurrencyByCode("12A"));

        // Missing exchange rate (KPW)
        assertThrows("Missing exchange rate rejects conversion",
            IllegalStateException.class, () -> converter.convert(new BigDecimal("100"), kpw, usd));

        // Zero amount handled cleanly
        ConversionResult zeroRes = converter.convert(BigDecimal.ZERO, usd, inr);
        assertBigDecimalEquals("Zero amount converts to 0.00",
            new BigDecimal("0.00"), zeroRes.getRoundedConvertedAmount());

        // Negative amount rejected
        assertThrows("Negative amount rejected",
            IllegalArgumentException.class, () -> converter.convert(new BigDecimal("-10"), usd, inr));

        // Zero / negative rate rejected at construction
        assertThrows("Zero rate rejected",
            IllegalArgumentException.class,
            () -> new NationalCurrency("ZZZ", "Test", "T", BigDecimal.ZERO));
        assertThrows("Negative rate rejected",
            IllegalArgumentException.class,
            () -> new NationalCurrency("ZZZ", "Test", "T", new BigDecimal("-1.5")));

        // Duplicate currency code rejected
        assertThrows("Duplicate currency code rejected",
            IllegalStateException.class,
            () -> new CurrencyRepository(
                Arrays.asList(
                    new NationalCurrency("USD", "US Dollar", "$", BigDecimal.ONE),
                    new NationalCurrency("USD", "US Dollar Duplicate", "$", BigDecimal.ONE)
                ),
                Collections.emptyList()
            ));

        // Duplicate country rejected
        assertThrows("Duplicate country rejected",
            IllegalStateException.class,
            () -> new CurrencyRepository(
                Collections.singletonList(new NationalCurrency("INR", "Indian Rupee", "Rs", new BigDecimal("92.56"))),
                Arrays.asList(
                    new Country("India", "IN", "IND", "Indian Rupee", "INR"),
                    new Country("India", "IN", "IND", "Indian Rupee", "INR")
                )
            ));

        // Invalid currency mapping rejected
        assertThrows("Invalid country-currency mapping rejected",
            IllegalStateException.class,
            () -> new CurrencyRepository(
                Collections.singletonList(new NationalCurrency("USD", "US Dollar", "$", BigDecimal.ONE)),
                Collections.singletonList(new Country("India", "IN", "IND", "Indian Rupee", "INR"))
            ));
    }

    private static void testPolymorphism(CurrencyConverter converter) {
        Currency customA = new Currency("AAA", "Custom A", "A", new BigDecimal("2.00")) {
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
                return "Custom Polymorphic Implementation";
            }
        };
        Currency customB = new NationalCurrency("BBB", "Custom B", "B", new BigDecimal("5.00"));
        BigDecimal result = converter.convertRounded(new BigDecimal("10"), customA, customB);
        assertBigDecimalEquals("Polymorphic Currency conversion (10 AAA -> BBB)",
            new BigDecimal("25.00"), result);
    }

    private static void assertTrue(String label, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + label);
        } else {
            failed++;
            System.err.println("[FAIL] " + label);
        }
    }

    private static void assertEquals(String label, Object expected, Object actual) {
        if ((expected == null && actual == null) || (expected != null && expected.equals(actual))) {
            passed++;
            System.out.println("[PASS] " + label);
        } else {
            failed++;
            System.err.println("[FAIL] " + label + " | expected=" + expected + ", actual=" + actual);
        }
    }

    private static void assertBigDecimalEquals(String label, BigDecimal expected, BigDecimal actual) {
        if (expected != null && actual != null && expected.compareTo(actual) == 0) {
            passed++;
            System.out.println("[PASS] " + label + " (" + actual.toPlainString() + ")");
        } else {
            failed++;
            System.err.println("[FAIL] " + label + " | expected=" + expected + ", actual=" + actual);
        }
    }

    private static void assertThrows(String label, Class<? extends Throwable> expectedEx, Runnable action) {
        try {
            action.run();
            failed++;
            System.err.println("[FAIL] " + label + " | expected " + expectedEx.getSimpleName() + " but nothing thrown");
        } catch (Throwable t) {
            if (expectedEx.isInstance(t)) {
                passed++;
                System.out.println("[PASS] " + label);
            } else {
                failed++;
                System.err.println("[FAIL] " + label + " | expected " + expectedEx.getSimpleName()
                    + " but threw " + t.getClass().getSimpleName());
            }
        }
    }
}
