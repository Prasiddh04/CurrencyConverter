import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Lightweight built-in HTTP server (standard JDK only) exposing the offline
 * CurrencyRepository and CurrencyConverter engine to the local HTML/CSS frontend.
 */
public class WebServer {

    private static final int DEFAULT_PORT = 8080;

    public static void main(String[] args) throws IOException {
        int port = resolvePort(args);

        CurrencyRepository repository = new CurrencyRepository();
        CurrencyConverter converter = new CurrencyConverter();
        Path webDir = Paths.get("web").toAbsolutePath();

        // Bind to all interfaces (0.0.0.0) so cloud platforms like Render can route traffic to the container.
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> handleStatic(exchange, webDir, "index.html", "text/html; charset=utf-8"));
        server.createContext("/styles.css", exchange -> handleStatic(exchange, webDir, "styles.css", "text/css; charset=utf-8"));
        server.createContext("/api/data", exchange -> handleData(exchange, repository));
        server.createContext("/api/convert", exchange -> handleConvert(exchange, repository, converter));

        server.setExecutor(null);
        server.start();

        System.out.println("Global Currency Converter Web UI running at: http://0.0.0.0:" + port);
        System.out.println("Local access: http://localhost:" + port);
        System.out.println("Press Ctrl+C to stop the server.");
    }

    /**
     * Resolves the listening port from CLI argument, PORT environment variable (Render), or default 8080.
     */
    private static int resolvePort(String[] args) {
        if (args.length > 0 && args[0] != null && !args[0].trim().isEmpty()) {
            return Integer.parseInt(args[0].trim());
        }
        String envPort = System.getenv("PORT");
        if (envPort != null && !envPort.trim().isEmpty()) {
            return Integer.parseInt(envPort.trim());
        }
        return DEFAULT_PORT;
    }

    private static void handleStatic(HttpExchange exchange, Path webDir,
                                     String fileName, String contentType) throws IOException {
        String method = exchange.getRequestMethod();
        if (!"GET".equalsIgnoreCase(method) && !"HEAD".equalsIgnoreCase(method)) {
            sendResponse(exchange, 405, "text/plain; charset=utf-8", "Method Not Allowed");
            return;
        }
        Path file = webDir.resolve(fileName).normalize();
        if (!file.startsWith(webDir) || !Files.exists(file)) {
            sendResponse(exchange, 404, "text/plain; charset=utf-8", "Not Found");
            return;
        }
        byte[] bytes = Files.readAllBytes(file);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        if ("HEAD".equalsIgnoreCase(method)) {
            exchange.sendResponseHeaders(200, -1);
            exchange.close();
            return;
        }
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static void handleData(HttpExchange exchange, CurrencyRepository repository) throws IOException {
        StringBuilder json = new StringBuilder(16384);
        json.append("{");
        json.append("\"datasetDate\":\"").append(escapeJson(CurrencyData.DATASET_REFERENCE_DATE)).append("\",");
        json.append("\"countryCount\":").append(repository.getCountryCount()).append(",");
        json.append("\"currencyCount\":").append(repository.getCurrencyCount()).append(",");

        json.append("\"currencies\":[");
        List<Currency> currencies = repository.getAllCurrencies();
        for (int i = 0; i < currencies.size(); i++) {
            Currency c = currencies.get(i);
            if (i > 0) json.append(",");
            json.append("{");
            json.append("\"code\":\"").append(escapeJson(c.getCode())).append("\",");
            json.append("\"name\":\"").append(escapeJson(c.getName())).append("\",");
            json.append("\"symbol\":\"").append(escapeJson(c.getSymbol())).append("\",");
            json.append("\"available\":").append(c.isRateAvailable()).append(",");
            json.append("\"rate\":").append(
                c.isRateAvailable() ? "\"" + escapeJson(c.getRatePerUSD().toPlainString()) + "\"" : "null"
            );
            json.append("}");
        }
        json.append("],");

        json.append("\"countries\":[");
        List<Country> countries = repository.getAllCountries();
        for (int i = 0; i < countries.size(); i++) {
            Country country = countries.get(i);
            if (i > 0) json.append(",");
            json.append("{");
            json.append("\"name\":\"").append(escapeJson(country.getName())).append("\",");
            json.append("\"alpha2\":\"").append(escapeJson(country.getAlpha2())).append("\",");
            json.append("\"alpha3\":\"").append(escapeJson(country.getAlpha3())).append("\",");
            json.append("\"currencyName\":\"").append(escapeJson(country.getCurrencyName())).append("\",");
            json.append("\"currencyCode\":\"").append(escapeJson(country.getCurrencyCode())).append("\"");
            json.append("}");
        }
        json.append("]");
        json.append("}");

        sendResponse(exchange, 200, "application/json; charset=utf-8", json.toString());
    }

    private static void handleConvert(HttpExchange exchange,
                                      CurrencyRepository repository,
                                      CurrencyConverter converter) throws IOException {
        Map<String, String> params = parseQuery(exchange.getRequestURI().getRawQuery());
        String from = params.get("from");
        String to = params.get("to");
        String amountStr = params.get("amount");

        try {
            if (amountStr == null || amountStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Please enter an amount to convert.");
            }
            Currency source = repository.requireCurrencyByCode(from);
            Currency target = repository.requireCurrencyByCode(to);
            BigDecimal amount;
            try {
                amount = new BigDecimal(amountStr.trim().replace(",", ""));
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Invalid numeric amount: " + amountStr);
            }

            ConversionResult result = converter.convert(amount, source, target);

            String json = "{"
                + "\"sourceCode\":\"" + escapeJson(source.getCode()) + "\","
                + "\"sourceRate\":\"" + escapeJson(source.getRatePerUSD().toPlainString()) + "\","
                + "\"targetCode\":\"" + escapeJson(target.getCode()) + "\","
                + "\"targetRate\":\"" + escapeJson(target.getRatePerUSD().toPlainString()) + "\","
                + "\"formattedSourceAmount\":\"" + escapeJson(formatMoney(result.getSourceAmount())) + "\","
                + "\"formattedUsdEquivalent\":\"" + escapeJson(formatMoney(result.getRoundedUsdEquivalent())) + "\","
                + "\"usdEquivalentExact\":\"" + escapeJson(result.getUsdEquivalent().setScale(6, RoundingMode.HALF_UP).toPlainString()) + "\","
                + "\"formattedConvertedAmount\":\"" + escapeJson(formatMoney(result.getRoundedConvertedAmount())) + "\""
                + "}";

            sendResponse(exchange, 200, "application/json; charset=utf-8", json);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            String errJson = "{\"error\":\"" + escapeJson(ex.getMessage()) + "\"}";
            sendResponse(exchange, 400, "application/json; charset=utf-8", errJson);
        }
    }

    private static Map<String, String> parseQuery(String rawQuery) {
        Map<String, String> map = new HashMap<>();
        if (rawQuery == null || rawQuery.isEmpty()) {
            return map;
        }
        for (String pair : rawQuery.split("&")) {
            int idx = pair.indexOf('=');
            if (idx > 0) {
                String key = URLDecoder.decode(pair.substring(0, idx), StandardCharsets.UTF_8);
                String val = URLDecoder.decode(pair.substring(idx + 1), StandardCharsets.UTF_8);
                map.put(key, val);
            }
        }
        return map;
    }

    private static void sendResponse(HttpExchange exchange, int status,
                                     String contentType, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static String formatMoney(BigDecimal value) {
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);
        nf.setGroupingUsed(true);
        return nf.format(value.setScale(2, RoundingMode.HALF_UP));
    }

    private static String escapeJson(String text) {
        if (text == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            switch (ch) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\b': sb.append("\\b"); break;
                case '\f': sb.append("\\f"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (ch < 0x20) {
                        sb.append(String.format("\\u%04x", (int) ch));
                    } else {
                        sb.append(ch);
                    }
            }
        }
        return sb.toString();
    }
}
