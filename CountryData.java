import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Contains the offline country catalogue covering 200+ internationally recognised
 * sovereign states and key territories mapped to authoritative ISO 3166-1 and ISO 4217 codes.
 *
 * How to add a country:
 * Add a Country entry in buildCountries() ensuring its currencyCode exists in CurrencyData.
 */
public final class CountryData {

    private CountryData() {
    }

    public static List<Country> buildCountries() {
        List<Country> countries = new ArrayList<>();

        // --- A ---
        countries.add(c("Afghanistan", "AF", "AFG", "Afghan Afghani", "AFN"));
        countries.add(c("Albania", "AL", "ALB", "Albanian Lek", "ALL"));
        countries.add(c("Algeria", "DZ", "DZA", "Algerian Dinar", "DZD"));
        countries.add(c("Andorra", "AD", "AND", "Euro", "EUR"));
        countries.add(c("Angola", "AO", "AGO", "Angolan Kwanza", "AOA"));
        countries.add(c("Antigua and Barbuda", "AG", "ATG", "East Caribbean Dollar", "XCD"));
        countries.add(c("Argentina", "AR", "ARG", "Argentine Peso", "ARS"));
        countries.add(c("Armenia", "AM", "ARM", "Armenian Dram", "AMD"));
        countries.add(c("Aruba", "AW", "ABW", "Aruban Florin", "AWG"));
        countries.add(c("Australia", "AU", "AUS", "Australian Dollar", "AUD"));
        countries.add(c("Austria", "AT", "AUT", "Euro", "EUR"));
        countries.add(c("Azerbaijan", "AZ", "AZE", "Azerbaijani Manat", "AZN"));

        // --- B ---
        countries.add(c("Bahamas", "BS", "BHS", "Bahamian Dollar", "BSD"));
        countries.add(c("Bahrain", "BH", "BHR", "Bahraini Dinar", "BHD"));
        countries.add(c("Bangladesh", "BD", "BGD", "Bangladeshi Taka", "BDT"));
        countries.add(c("Barbados", "BB", "BRB", "Barbadian Dollar", "BBD"));
        countries.add(c("Belarus", "BY", "BLR", "Belarusian Ruble", "BYN"));
        countries.add(c("Belgium", "BE", "BEL", "Euro", "EUR"));
        countries.add(c("Belize", "BZ", "BLZ", "Belize Dollar", "BZD"));
        countries.add(c("Benin", "BJ", "BEN", "West African CFA Franc", "XOF"));
        countries.add(c("Bermuda", "BM", "BMU", "Bermudian Dollar", "BMD"));
        countries.add(c("Bhutan", "BT", "BTN", "Bhutanese Ngultrum", "BTN"));
        countries.add(c("Bolivia", "BO", "BOL", "Bolivian Boliviano", "BOB"));
        countries.add(c("Bosnia and Herzegovina", "BA", "BIH", "Bosnia and Herzegovina Convertible Mark", "BAM"));
        countries.add(c("Botswana", "BW", "BWA", "Botswana Pula", "BWP"));
        countries.add(c("Brazil", "BR", "BRA", "Brazilian Real", "BRL"));
        countries.add(c("Brunei", "BN", "BRN", "Brunei Dollar", "BND"));
        countries.add(c("Bulgaria", "BG", "BGR", "Euro", "EUR"));
        countries.add(c("Burkina Faso", "BF", "BFA", "West African CFA Franc", "XOF"));
        countries.add(c("Burundi", "BI", "BDI", "Burundian Franc", "BIF"));

        // --- C ---
        countries.add(c("Cabo Verde", "CV", "CPV", "Cape Verdean Escudo", "CVE"));
        countries.add(c("Cambodia", "KH", "KHM", "Cambodian Riel", "KHR"));
        countries.add(c("Cameroon", "CM", "CMR", "Central African CFA Franc", "XAF"));
        countries.add(c("Canada", "CA", "CAN", "Canadian Dollar", "CAD"));
        countries.add(c("Cayman Islands", "KY", "CYM", "Cayman Islands Dollar", "KYD"));
        countries.add(c("Central African Republic", "CF", "CAF", "Central African CFA Franc", "XAF"));
        countries.add(c("Chad", "TD", "TCD", "Central African CFA Franc", "XAF"));
        countries.add(c("Chile", "CL", "CHL", "Chilean Peso", "CLP"));
        countries.add(c("China", "CN", "CHN", "Chinese Yuan", "CNY"));
        countries.add(c("Colombia", "CO", "COL", "Colombian Peso", "COP"));
        countries.add(c("Comoros", "KM", "COM", "Comorian Franc", "KMF"));
        countries.add(c("Congo (Republic of the Congo)", "CG", "COG", "Central African CFA Franc", "XAF"));
        countries.add(c("Costa Rica", "CR", "CRI", "Costa Rican Colon", "CRC"));
        countries.add(c("Cote d'Ivoire", "CI", "CIV", "West African CFA Franc", "XOF"));
        countries.add(c("Croatia", "HR", "HRV", "Euro", "EUR"));
        countries.add(c("Cuba", "CU", "CUB", "Cuban Peso", "CUP"));
        countries.add(c("Curacao", "CW", "CUW", "Caribbean Guilder", "XCG"));
        countries.add(c("Cyprus", "CY", "CYP", "Euro", "EUR"));
        countries.add(c("Czechia", "CZ", "CZE", "Czech Koruna", "CZK"));

        // --- D ---
        countries.add(c("Democratic Republic of the Congo", "CD", "COD", "Congolese Franc", "CDF"));
        countries.add(c("Denmark", "DK", "DNK", "Danish Krone", "DKK"));
        countries.add(c("Djibouti", "DJ", "DJI", "Djiboutian Franc", "DJF"));
        countries.add(c("Dominica", "DM", "DMA", "East Caribbean Dollar", "XCD"));
        countries.add(c("Dominican Republic", "DO", "DOM", "Dominican Peso", "DOP"));

        // --- E ---
        countries.add(c("Ecuador", "EC", "ECU", "US Dollar", "USD"));
        countries.add(c("Egypt", "EG", "EGY", "Egyptian Pound", "EGP"));
        countries.add(c("El Salvador", "SV", "SLV", "US Dollar", "USD"));
        countries.add(c("Equatorial Guinea", "GQ", "GNQ", "Central African CFA Franc", "XAF"));
        countries.add(c("Eritrea", "ER", "ERI", "Eritrean Nakfa", "ERN"));
        countries.add(c("Estonia", "EE", "EST", "Euro", "EUR"));
        countries.add(c("Eswatini", "SZ", "SWZ", "Swazi Lilangeni", "SZL"));
        countries.add(c("Ethiopia", "ET", "ETH", "Ethiopian Birr", "ETB"));

        // --- F ---
        countries.add(c("Falkland Islands", "FK", "FLK", "Falkland Islands Pound", "FKP"));
        countries.add(c("Faroe Islands", "FO", "FRO", "Danish Krone", "DKK"));
        countries.add(c("Fiji", "FJ", "FJI", "Fijian Dollar", "FJD"));
        countries.add(c("Finland", "FI", "FIN", "Euro", "EUR"));
        countries.add(c("France", "FR", "FRA", "Euro", "EUR"));
        countries.add(c("French Polynesia", "PF", "PYF", "CFP Franc", "XPF"));

        // --- G ---
        countries.add(c("Gabon", "GA", "GAB", "Central African CFA Franc", "XAF"));
        countries.add(c("Gambia", "GM", "GMB", "Gambian Dalasi", "GMD"));
        countries.add(c("Georgia", "GE", "GEO", "Georgian Lari", "GEL"));
        countries.add(c("Germany", "DE", "DEU", "Euro", "EUR"));
        countries.add(c("Ghana", "GH", "GHA", "Ghanaian Cedi", "GHS"));
        countries.add(c("Gibraltar", "GI", "GIB", "Gibraltar Pound", "GIP"));
        countries.add(c("Greece", "GR", "GRC", "Euro", "EUR"));
        countries.add(c("Greenland", "GL", "GRL", "Danish Krone", "DKK"));
        countries.add(c("Grenada", "GD", "GRD", "East Caribbean Dollar", "XCD"));
        countries.add(c("Guatemala", "GT", "GTM", "Guatemalan Quetzal", "GTQ"));
        countries.add(c("Guinea", "GN", "GIN", "Guinean Franc", "GNF"));
        countries.add(c("Guinea-Bissau", "GW", "GNB", "West African CFA Franc", "XOF"));
        countries.add(c("Guyana", "GY", "GUY", "Guyanese Dollar", "GYD"));

        // --- H ---
        countries.add(c("Haiti", "HT", "HTI", "Haitian Gourde", "HTG"));
        countries.add(c("Honduras", "HN", "HND", "Honduran Lempira", "HNL"));
        countries.add(c("Hong Kong", "HK", "HKG", "Hong Kong Dollar", "HKD"));
        countries.add(c("Hungary", "HU", "HUN", "Hungarian Forint", "HUF"));

        // --- I ---
        countries.add(c("Iceland", "IS", "ISL", "Icelandic Krona", "ISK"));
        countries.add(c("India", "IN", "IND", "Indian Rupee", "INR"));
        countries.add(c("Indonesia", "ID", "IDN", "Indonesian Rupiah", "IDR"));
        countries.add(c("Iran", "IR", "IRN", "Iranian Rial", "IRR"));
        countries.add(c("Iraq", "IQ", "IRQ", "Iraqi Dinar", "IQD"));
        countries.add(c("Ireland", "IE", "IRL", "Euro", "EUR"));
        countries.add(c("Israel", "IL", "ISR", "Israeli New Shekel", "ILS"));
        countries.add(c("Italy", "IT", "ITA", "Euro", "EUR"));

        // --- J ---
        countries.add(c("Jamaica", "JM", "JAM", "Jamaican Dollar", "JMD"));
        countries.add(c("Japan", "JP", "JPN", "Japanese Yen", "JPY"));
        countries.add(c("Jordan", "JO", "JOR", "Jordanian Dinar", "JOD"));

        // --- K ---
        countries.add(c("Kazakhstan", "KZ", "KAZ", "Kazakhstani Tenge", "KZT"));
        countries.add(c("Kenya", "KE", "KEN", "Kenyan Shilling", "KES"));
        countries.add(c("Kiribati", "KI", "KIR", "Australian Dollar", "AUD"));
        countries.add(c("Kuwait", "KW", "KWT", "Kuwaiti Dinar", "KWD"));
        countries.add(c("Kyrgyzstan", "KG", "KGZ", "Kyrgyzstani Som", "KGS"));

        // --- L ---
        countries.add(c("Laos", "LA", "LAO", "Lao Kip", "LAK"));
        countries.add(c("Latvia", "LV", "LVA", "Euro", "EUR"));
        countries.add(c("Lebanon", "LB", "LBN", "Lebanese Pound", "LBP"));
        countries.add(c("Lesotho", "LS", "LSO", "Lesotho Loti", "LSL"));
        countries.add(c("Liberia", "LR", "LBR", "Liberian Dollar", "LRD"));
        countries.add(c("Libya", "LY", "LBY", "Libyan Dinar", "LYD"));
        countries.add(c("Liechtenstein", "LI", "LIE", "Swiss Franc", "CHF"));
        countries.add(c("Lithuania", "LT", "LTU", "Euro", "EUR"));
        countries.add(c("Luxembourg", "LU", "LUX", "Euro", "EUR"));

        // --- M ---
        countries.add(c("Macao", "MO", "MAC", "Macanese Pataca", "MOP"));
        countries.add(c("Madagascar", "MG", "MDG", "Malagasy Ariary", "MGA"));
        countries.add(c("Malawi", "MW", "MWI", "Malawian Kwacha", "MWK"));
        countries.add(c("Malaysia", "MY", "MYS", "Malaysian Ringgit", "MYR"));
        countries.add(c("Maldives", "MV", "MDV", "Maldivian Rufiyaa", "MVR"));
        countries.add(c("Mali", "ML", "MLI", "West African CFA Franc", "XOF"));
        countries.add(c("Malta", "MT", "MLT", "Euro", "EUR"));
        countries.add(c("Marshall Islands", "MH", "MHL", "US Dollar", "USD"));
        countries.add(c("Mauritania", "MR", "MRT", "Mauritanian Ouguiya", "MRU"));
        countries.add(c("Mauritius", "MU", "MUS", "Mauritian Rupee", "MUR"));
        countries.add(c("Mexico", "MX", "MEX", "Mexican Peso", "MXN"));
        countries.add(c("Micronesia", "FM", "FSM", "US Dollar", "USD"));
        countries.add(c("Moldova", "MD", "MDA", "Moldovan Leu", "MDL"));
        countries.add(c("Monaco", "MC", "MCO", "Euro", "EUR"));
        countries.add(c("Mongolia", "MN", "MNG", "Mongolian Tugrik", "MNT"));
        countries.add(c("Montenegro", "ME", "MNE", "Euro", "EUR"));
        countries.add(c("Morocco", "MA", "MAR", "Moroccan Dirham", "MAD"));
        countries.add(c("Mozambique", "MZ", "MOZ", "Mozambican Metical", "MZN"));
        countries.add(c("Myanmar", "MM", "MMR", "Myanmar Kyat", "MMK"));

        // --- N ---
        countries.add(c("Namibia", "NA", "NAM", "Namibian Dollar", "NAD"));
        countries.add(c("Nauru", "NR", "NRU", "Australian Dollar", "AUD"));
        countries.add(c("Nepal", "NP", "NPL", "Nepalese Rupee", "NPR"));
        countries.add(c("Netherlands", "NL", "NLD", "Euro", "EUR"));
        countries.add(c("New Caledonia", "NC", "NCL", "CFP Franc", "XPF"));
        countries.add(c("New Zealand", "NZ", "NZL", "New Zealand Dollar", "NZD"));
        countries.add(c("Nicaragua", "NI", "NIC", "Nicaraguan Cordoba", "NIO"));
        countries.add(c("Niger", "NE", "NER", "West African CFA Franc", "XOF"));
        countries.add(c("Nigeria", "NG", "NGA", "Nigerian Naira", "NGN"));
        countries.add(c("North Korea", "KP", "PRK", "North Korean Won", "KPW"));
        countries.add(c("North Macedonia", "MK", "MKD", "Macedonian Denar", "MKD"));
        countries.add(c("Norway", "NO", "NOR", "Norwegian Krone", "NOK"));

        // --- O ---
        countries.add(c("Oman", "OM", "OMN", "Omani Rial", "OMR"));

        // --- P ---
        countries.add(c("Pakistan", "PK", "PAK", "Pakistani Rupee", "PKR"));
        countries.add(c("Palau", "PW", "PLW", "US Dollar", "USD"));
        countries.add(c("Palestine", "PS", "PSE", "Israeli New Shekel", "ILS"));
        countries.add(c("Panama", "PA", "PAN", "Panamanian Balboa", "PAB"));
        countries.add(c("Papua New Guinea", "PG", "PNG", "Papua New Guinean Kina", "PGK"));
        countries.add(c("Paraguay", "PY", "PRY", "Paraguayan Guarani", "PYG"));
        countries.add(c("Peru", "PE", "PER", "Peruvian Sol", "PEN"));
        countries.add(c("Philippines", "PH", "PHL", "Philippine Peso", "PHP"));
        countries.add(c("Poland", "PL", "POL", "Polish Zloty", "PLN"));
        countries.add(c("Portugal", "PT", "PRT", "Euro", "EUR"));

        // --- Q ---
        countries.add(c("Qatar", "QA", "QAT", "Qatari Riyal", "QAR"));

        // --- R ---
        countries.add(c("Romania", "RO", "ROU", "Romanian Leu", "RON"));
        countries.add(c("Russia", "RU", "RUS", "Russian Ruble", "RUB"));
        countries.add(c("Rwanda", "RW", "RWA", "Rwandan Franc", "RWF"));

        // --- S ---
        countries.add(c("Saint Helena, Ascension and Tristan da Cunha", "SH", "SHN", "Saint Helena Pound", "SHP"));
        countries.add(c("Saint Kitts and Nevis", "KN", "KNA", "East Caribbean Dollar", "XCD"));
        countries.add(c("Saint Lucia", "LC", "LCA", "East Caribbean Dollar", "XCD"));
        countries.add(c("Saint Vincent and the Grenadines", "VC", "VCT", "East Caribbean Dollar", "XCD"));
        countries.add(c("Samoa", "WS", "WSM", "Samoan Tala", "WST"));
        countries.add(c("San Marino", "SM", "SMR", "Euro", "EUR"));
        countries.add(c("Sao Tome and Principe", "ST", "STP", "Sao Tome and Principe Dobra", "STN"));
        countries.add(c("Saudi Arabia", "SA", "SAU", "Saudi Riyal", "SAR"));
        countries.add(c("Senegal", "SN", "SEN", "West African CFA Franc", "XOF"));
        countries.add(c("Serbia", "RS", "SRB", "Serbian Dinar", "RSD"));
        countries.add(c("Seychelles", "SC", "SYC", "Seychellois Rupee", "SCR"));
        countries.add(c("Sierra Leone", "SL", "SLE", "Sierra Leonean Leone", "SLE"));
        countries.add(c("Singapore", "SG", "SGP", "Singapore Dollar", "SGD"));
        countries.add(c("Sint Maarten", "SX", "SXM", "Caribbean Guilder", "XCG"));
        countries.add(c("Slovakia", "SK", "SVK", "Euro", "EUR"));
        countries.add(c("Slovenia", "SI", "SVN", "Euro", "EUR"));
        countries.add(c("Solomon Islands", "SB", "SLB", "Solomon Islands Dollar", "SBD"));
        countries.add(c("Somalia", "SO", "SOM", "Somali Shilling", "SOS"));
        countries.add(c("South Africa", "ZA", "ZAF", "South African Rand", "ZAR"));
        countries.add(c("South Korea", "KR", "KOR", "South Korean Won", "KRW"));
        countries.add(c("South Sudan", "SS", "SSD", "South Sudanese Pound", "SSP"));
        countries.add(c("Spain", "ES", "ESP", "Euro", "EUR"));
        countries.add(c("Sri Lanka", "LK", "LKA", "Sri Lankan Rupee", "LKR"));
        countries.add(c("Sudan", "SD", "SDN", "Sudanese Pound", "SDG"));
        countries.add(c("Suriname", "SR", "SUR", "Surinamese Dollar", "SRD"));
        countries.add(c("Sweden", "SE", "SWE", "Swedish Krona", "SEK"));
        countries.add(c("Switzerland", "CH", "CHE", "Swiss Franc", "CHF"));
        countries.add(c("Syria", "SY", "SYR", "Syrian Pound", "SYP"));

        // --- T ---
        countries.add(c("Taiwan", "TW", "TWN", "New Taiwan Dollar", "TWD"));
        countries.add(c("Tajikistan", "TJ", "TJK", "Tajikistani Somoni", "TJS"));
        countries.add(c("Tanzania", "TZ", "TZA", "Tanzanian Shilling", "TZS"));
        countries.add(c("Thailand", "TH", "THA", "Thai Baht", "THB"));
        countries.add(c("Timor-Leste", "TL", "TLS", "US Dollar", "USD"));
        countries.add(c("Togo", "TG", "TGO", "West African CFA Franc", "XOF"));
        countries.add(c("Tonga", "TO", "TON", "Tongan Pa'anga", "TOP"));
        countries.add(c("Trinidad and Tobago", "TT", "TTO", "Trinidad and Tobago Dollar", "TTD"));
        countries.add(c("Tunisia", "TN", "TUN", "Tunisian Dinar", "TND"));
        countries.add(c("Turkey", "TR", "TUR", "Turkish Lira", "TRY"));
        countries.add(c("Turkmenistan", "TM", "TKM", "Turkmenistani Manat", "TMT"));
        countries.add(c("Tuvalu", "TV", "TUV", "Australian Dollar", "AUD"));

        // --- U ---
        countries.add(c("Uganda", "UG", "UGA", "Ugandan Shilling", "UGX"));
        countries.add(c("Ukraine", "UA", "UKR", "Ukrainian Hryvnia", "UAH"));
        countries.add(c("United Arab Emirates", "AE", "ARE", "UAE Dirham", "AED"));
        countries.add(c("United Kingdom", "GB", "GBR", "British Pound", "GBP"));
        countries.add(c("United States", "US", "USA", "US Dollar", "USD"));
        countries.add(c("Uruguay", "UY", "URY", "Uruguayan Peso", "UYU"));
        countries.add(c("Uzbekistan", "UZ", "UZB", "Uzbekistani Som", "UZS"));

        // --- V ---
        countries.add(c("Vanuatu", "VU", "VUT", "Vanuatu Vatu", "VUV"));
        countries.add(c("Vatican City", "VA", "VAT", "Euro", "EUR"));
        countries.add(c("Venezuela", "VE", "VEN", "Venezuelan Bolivar", "VES"));
        countries.add(c("Vietnam", "VN", "VNM", "Vietnamese Dong", "VND"));

        // --- W ---
        countries.add(c("Wallis and Futuna", "WF", "WLF", "CFP Franc", "XPF"));

        // --- Y ---
        countries.add(c("Yemen", "YE", "YEM", "Yemeni Rial", "YER"));

        // --- Z ---
        countries.add(c("Zambia", "ZM", "ZMB", "Zambian Kwacha", "ZMW"));
        countries.add(c("Zimbabwe", "ZW", "ZWE", "Zimbabwe Gold", "ZWG"));

        return Collections.unmodifiableList(countries);
    }

    private static Country c(String name, String alpha2, String alpha3,
                             String currencyName, String currencyCode) {
        return new Country(name, alpha2, alpha3, currencyName, currencyCode);
    }
}
