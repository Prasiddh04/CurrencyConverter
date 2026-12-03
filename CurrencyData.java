import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Contains the complete offline USD reference exchange rate dataset (dated 2 December 2026).
 * Convention: 1 USD = the specified number of currency units.
 *
 * How to add or edit a currency:
 * Add or update a single entry in buildInitialCurrencies().
 * Do not duplicate ISO 4217 currency codes.
 */
public final class CurrencyData {

    public static final String DATASET_REFERENCE_DATE = "2 December 2026";

    private CurrencyData() {
    }

    public static List<Currency> buildInitialCurrencies() {
        List<Currency> list = new ArrayList<>();

        // Base Anchor Currency
        list.add(new BaseAnchorCurrency("USD", "US Dollar", "$", new BigDecimal("1.0000")));

        // Shared / Monetary-Union Currencies
        list.add(shared("EUR", "Euro", "\u20ac", "0.91827", "Eurozone & European microstates"));
        list.add(shared("XAF", "Central African CFA Franc", "FCFA", "602.35", "CEMAC Monetary Union"));
        list.add(shared("XOF", "West African CFA Franc", "CFA", "602.35", "UEMOA Monetary Union"));
        list.add(shared("XCD", "East Caribbean Dollar", "EC$", "2.7338", "Eastern Caribbean Currency Union"));
        list.add(shared("XPF", "CFP Franc", "CFPF", "109.88", "French Pacific Territories"));
        list.add(shared("XCG", "Caribbean Guilder", "Cg", "1.7992", "Curacao & Sint Maarten"));
        list.add(shared("AUD", "Australian Dollar", "A$", "1.5069", "Australia & Pacific partner states"));
        list.add(shared("NZD", "New Zealand Dollar", "NZ$", "1.8400", "New Zealand & associated Pacific states"));
        list.add(shared("CHF", "Swiss Franc", "CHF", "0.84457", "Switzerland & Liechtenstein"));
        list.add(shared("DKK", "Danish Krone", "kr", "6.8663", "Denmark, Greenland & Faroe Islands"));

        // National & Territorial Currencies (alphabetical / catalogue order)
        list.add(national("AFN", "Afghan Afghani", "Af", "67.405"));
        list.add(national("ALL", "Albanian Lek", "L", "82.44"));
        list.add(national("DZD", "Algerian Dinar", "DA", "137.74"));
        list.add(national("AOA", "Angolan Kwanza", "Kz", "918.91"));
        list.add(national("ARS", "Argentine Peso", "$", "1616.69"));
        list.add(national("AMD", "Armenian Dram", "AMD", "360.02"));
        list.add(national("AWG", "Aruban Florin", "Afl.", "1.7907"));
        list.add(national("AZN", "Azerbaijani Manat", "AZN", "1.7002"));
        list.add(national("BSD", "Bahamian Dollar", "B$", "1.0084"));
        list.add(national("BHD", "Bahraini Dinar", "BD", "0.376"));
        list.add(national("BDT", "Bangladeshi Taka", "Tk", "125.35"));
        list.add(national("BBD", "Barbadian Dollar", "Bds$", "2.0324"));
        list.add(national("BYN", "Belarusian Ruble", "Br", "3.0172"));
        list.add(national("BZD", "Belize Dollar", "BZ$", "2.0265"));
        list.add(national("BMD", "Bermudian Dollar", "BD$", "1.0000"));
        list.add(national("BTN", "Bhutanese Ngultrum", "Nu.", "92.56"));
        list.add(national("BOB", "Bolivian Boliviano", "Bs.", "11.934"));
        list.add(national("BAM", "Bosnia and Herzegovina Convertible Mark", "KM", "1.796"));
        list.add(national("BWP", "Botswana Pula", "P", "14.101"));
        list.add(national("BRL", "Brazilian Real", "R$", "5.5784"));
        list.add(national("BND", "Brunei Dollar", "B$", "1.2923"));
        list.add(national("BIF", "Burundian Franc", "FBu", "3014.78"));
        list.add(national("KHR", "Cambodian Riel", "KHR", "4077.64"));
        list.add(national("CVE", "Cape Verdean Escudo", "Esc", "101.25"));
        list.add(national("KYD", "Cayman Islands Dollar", "CI$", "0.8372"));
        list.add(national("CLP", "Chilean Peso", "CLP$", "1028.61"));
        list.add(national("COP", "Colombian Peso", "COL$", "3466.49"));
        list.add(national("KMF", "Comorian Franc", "CF", "452.92"));
        list.add(national("CDF", "Congolese Franc", "FC", "2285.21"));
        list.add(national("CRC", "Costa Rican Colon", "CRC", "442.21"));
        list.add(national("CUP", "Cuban Peso", "CUP", "24.00"));
        list.add(national("CZK", "Czech Koruna", "Kc", "22.371"));
        list.add(national("DJF", "Djiboutian Franc", "Fdj", "177.73"));
        list.add(national("DOP", "Dominican Peso", "RD$", "61.524"));
        list.add(national("EGP", "Egyptian Pound", "E\u00a3", "54.118"));
        list.add(national("ERN", "Eritrean Nakfa", "Nfk", "15.177"));
        list.add(national("ETB", "Ethiopian Birr", "Br", "162.52"));
        list.add(national("FKP", "Falkland Islands Pound", "FK\u00a3", "0.76647"));
        list.add(national("FJD", "Fijian Dollar", "FJ$", "2.298"));
        list.add(national("GMD", "Gambian Dalasi", "D", "73.70"));
        list.add(national("GEL", "Georgian Lari", "GEL", "2.5889"));
        list.add(national("GHS", "Ghanaian Cedi", "GHc", "11.878"));
        list.add(national("GIP", "Gibraltar Pound", "GI\u00a3", "0.77594"));
        list.add(national("GTQ", "Guatemalan Quetzal", "Q", "7.6451"));
        list.add(national("GNF", "Guinean Franc", "FG", "8878.00"));
        list.add(national("GYD", "Guyanese Dollar", "GY$", "211.09"));
        list.add(national("HTG", "Haitian Gourde", "G", "131.05"));
        list.add(national("HNL", "Honduran Lempira", "L", "26.898"));
        list.add(national("HUF", "Hungarian Forint", "Ft", "338.88"));
        list.add(national("ISK", "Icelandic Krona", "kr", "125.95"));
        list.add(national("IDR", "Indonesian Rupiah", "Rp", "18371.00"));
        list.add(national("IRR", "Iranian Rial", "IRR", "1968443.00"));
        list.add(national("IQD", "Iraqi Dinar", "IQD", "1515.20"));
        list.add(national("ILS", "Israeli New Shekel", "ILS", "3.2572"));
        list.add(national("JMD", "Jamaican Dollar", "J$", "157.22"));
        list.add(national("JOD", "Jordanian Dinar", "JD", "0.709"));
        list.add(national("JPY", "Japanese Yen", "\u00a5", "160.48"));
        list.add(national("KZT", "Kazakhstani Tenge", "KZT", "455.33"));
        list.add(national("KES", "Kenyan Shilling", "KSh", "130.08"));
        list.add(national("KWD", "Kuwaiti Dinar", "KD", "0.31095"));
        list.add(national("KGS", "Kyrgyzstani Som", "KGS", "87.52"));
        list.add(national("LAK", "Lao Kip", "LAK", "22479.00"));
        list.add(national("LBP", "Lebanese Pound", "LBP", "90242.00"));
        list.add(national("LSL", "Lesotho Loti", "L", "17.42"));
        list.add(national("LRD", "Liberian Dollar", "L$", "163.65"));
        list.add(national("LYD", "Libyan Dinar", "LD", "6.4849"));
        list.add(national("MOP", "Macanese Pataca", "MOP$", "8.0781"));
        list.add(national("MKD", "Macedonian Denar", "den", "56.682"));
        list.add(national("MGA", "Malagasy Ariary", "Ar", "4605.47"));
        list.add(national("MWK", "Malawian Kwacha", "MK", "1734.60"));
        list.add(national("MYR", "Malaysian Ringgit", "RM", "4.1442"));
        list.add(national("MVR", "Maldivian Rufiyaa", "Rf", "15.438"));
        list.add(national("MRU", "Mauritanian Ouguiya", "UM", "40.739"));
        list.add(national("MUR", "Mauritian Rupee", "Rs", "47.343"));
        list.add(national("MXN", "Mexican Peso", "Mex$", "19.631"));
        list.add(national("MDL", "Moldovan Leu", "MDL", "18.47"));
        list.add(national("MNT", "Mongolian Tugrik", "MNT", "3611.33"));
        list.add(national("MAD", "Moroccan Dirham", "MAD", "10.082"));
        list.add(national("MZN", "Mozambican Metical", "MT", "63.731"));
        list.add(national("MMK", "Myanmar Kyat", "K", "2099.43"));
        list.add(national("NAD", "Namibian Dollar", "N$", "17.43"));
        list.add(national("NPR", "Nepalese Rupee", "NRs", "148.18"));
        list.add(national("TWD", "New Taiwan Dollar", "NT$", "32.95"));
        list.add(national("NIO", "Nicaraguan Cordoba", "C$", "36.624"));
        list.add(national("NGN", "Nigerian Naira", "NGN", "1374.98"));
        list.add(national("NOK", "Norwegian Krone", "kr", "9.8117"));
        list.add(national("OMR", "Omani Rial", "RO", "0.3845"));
        list.add(national("PKR", "Pakistani Rupee", "Rs", "276.96"));
        list.add(national("PAB", "Panamanian Balboa", "B/.", "1.0011"));
        list.add(national("PGK", "Papua New Guinean Kina", "K", "4.5303"));
        list.add(national("PYG", "Paraguayan Guarani", "PYG", "6325.00"));
        list.add(national("PEN", "Peruvian Sol", "S/", "3.4774"));
        list.add(national("PHP", "Philippine Peso", "PHP", "63.868"));
        list.add(national("PLN", "Polish Zloty", "zl", "4.0787"));
        list.add(national("QAR", "Qatari Riyal", "QR", "3.64"));
        list.add(national("RON", "Romanian Leu", "lei", "4.9064"));
        list.add(national("RUB", "Russian Ruble", "RUB", "82.86"));
        list.add(national("RWF", "Rwandan Franc", "RF", "1478.65"));
        list.add(national("SHP", "Saint Helena Pound", "SH\u00a3", "0.76647"));
        list.add(national("SVC", "Salvadoran Colon", "SVC", "8.7533"));
        list.add(national("WST", "Samoan Tala", "WS$", "2.8085"));
        list.add(national("STN", "Sao Tome and Principe Dobra", "Db", "22.246"));
        list.add(national("SAR", "Saudi Riyal", "SAR", "3.75"));
        list.add(national("RSD", "Serbian Dinar", "din", "108.06"));
        list.add(national("SCR", "Seychellois Rupee", "SR", "14.42"));
        list.add(national("SLE", "Sierra Leonean Leone", "Le", "23.063"));
        list.add(national("SBD", "Solomon Islands Dollar", "SI$", "8.0974"));
        list.add(national("SOS", "Somali Shilling", "Sh.So.", "571.01"));
        list.add(national("ZAR", "South African Rand", "R", "17.364"));
        list.add(national("KRW", "South Korean Won", "KRW", "1327.57"));
        list.add(national("SSP", "South Sudanese Pound", "SSP", "6050.00"));
        list.add(national("SDG", "Sudanese Pound", "SDG", "600.16"));
        list.add(national("SRD", "Surinamese Dollar", "Sr$", "37.235"));
        list.add(national("SZL", "Swazi Lilangeni", "E", "17.421"));
        list.add(national("SEK", "Swedish Krona", "kr", "10.292"));
        list.add(national("SYP", "Syrian Pound", "SYP", "122.12"));
        list.add(national("TJS", "Tajikistani Somoni", "SM", "9.2926"));
        list.add(national("TZS", "Tanzanian Shilling", "TSh", "2681.24"));
        list.add(national("THB", "Thai Baht", "THB", "33.947"));
        list.add(national("TOP", "Tongan Pa'anga", "T$", "2.4385"));
        list.add(national("TTD", "Trinidad and Tobago Dollar", "TT$", "6.7478"));
        list.add(national("TND", "Tunisian Dinar", "DT", "3.0744"));
        list.add(national("TRY", "Turkish Lira", "TRY", "50.84"));
        list.add(national("TMT", "Turkmenistani Manat", "m", "3.50"));
        list.add(national("UGX", "Ugandan Shilling", "USh", "4299.76"));
        list.add(national("UAH", "Ukrainian Hryvnia", "UAH", "45.171"));
        list.add(national("UYU", "Uruguayan Peso", "$U", "40.84"));
        list.add(national("UZS", "Uzbekistani Som", "UZS", "12018.00"));
        list.add(national("VUV", "Vanuatu Vatu", "VT", "121.97"));
        list.add(national("VES", "Venezuelan Bolivar", "Bs.S", "929.11"));
        list.add(national("VND", "Vietnamese Dong", "VND", "26023.00"));
        list.add(national("YER", "Yemeni Rial", "YER", "236.66"));
        list.add(national("ZMW", "Zambian Kwacha", "ZK", "21.03"));
        list.add(national("ZWG", "Zimbabwe Gold", "ZiG", "26.83"));
        list.add(national("GBP", "British Pound", "\u00a3", "0.76647"));
        list.add(national("INR", "Indian Rupee", "Rs", "92.56"));
        list.add(national("CAD", "Canadian Dollar", "C$", "1.4258"));
        list.add(national("SGD", "Singapore Dollar", "S$", "1.2923"));
        list.add(national("AED", "UAE Dirham", "AED", "3.6725"));
        list.add(national("HKD", "Hong Kong Dollar", "HK$", "7.8428"));
        list.add(national("LKR", "Sri Lankan Rupee", "Rs", "332.76"));
        list.add(national("CNY", "Chinese Yuan", "\u00a5", "6.6566"));

        // Explicit unavailable currency (not present in the supplied offline dataset)
        list.add(new UnavailableCurrency(
            "KPW",
            "North Korean Won",
            "KPW",
            "Absent from the 2 December 2026 supplied reference rate dataset."
        ));

        return Collections.unmodifiableList(list);
    }

    private static Currency national(String code, String name, String symbol, String rate) {
        return new NationalCurrency(code, name, symbol, new BigDecimal(rate));
    }

    private static Currency shared(String code, String name, String symbol, String rate, String union) {
        return new SharedCurrency(code, name, symbol, new BigDecimal(rate), union);
    }
}
