import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executors;

public class HttpDemoServer {
    private static void respond(HttpExchange ex, int status, String html)
            throws IOException {
        byte[] body = html.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        ex.getResponseHeaders().set("Cache-Control", "no-store");

        if (status == 204) {
            ex.sendResponseHeaders(204, -1);
            ex.close();
            return;
        }

        ex.sendResponseHeaders(status, body.length);
        try (OutputStream out = ex.getResponseBody()) {
            out.write(body);
        }
    }

    private static void page(HttpExchange ex, int status, String title,
                             String message) throws IOException {
        String html = "<!doctype html><html><head><meta charset='UTF-8'>" +
            "<title>" + title + "</title></head><body><h1>" + title +
            "</h1><p>" + message + "</p><p>Status code: " + status +
            "</p><p><a href='/'>Home</a></p></body></html>";
        respond(ex, status, html);
    }

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(
            new InetSocketAddress("127.0.0.1", 8080), 0);
        server.setExecutor(Executors.newFixedThreadPool(8));

        server.createContext("/", ex -> {
            String path = ex.getRequestURI().getPath();
            String method = ex.getRequestMethod();
            System.out.println(method + " " + path + " " + ex.getProtocol());

            if (path.equals("/")) {
                String html = """
                    <!doctype html><html><head><meta charset="UTF-8">
                    <title>HTTP Demo</title></head><body>
                    <h1>HTTP Protocol Demonstration</h1>
                    <p>Choose a test:</p><ul>
                    <li><a href="/success">200 OK</a></li>
                    <li><a href="/created">201 Created</a></li>
                    <li><a href="/redirect">301 Redirect</a></li>
                    <li><a href="/no-content">204 No Content</a></li>
                    <li><a href="/bad-request">400 Bad Request</a></li>
                    <li><a href="/forbidden">403 Forbidden</a></li>
                    <li><a href="/not-found">404 Not Found</a></li>
                    <li><a href="/method">405 Method Not Allowed (POST test)</a></li>
                    <li><a href="/conflict">409 Conflict</a></li>
                    <li><a href="/server-error">500 Internal Server Error</a></li>
                    </ul></body></html>
                    """;
                respond(ex, 200, html);
                return;
            }

            if (path.equals("/redirect")) {
                ex.getResponseHeaders().set("Location", "/success");
                ex.sendResponseHeaders(301, -1);
                ex.close();
                return;
            }

            if (path.equals("/method") && !method.equals("GET")) {
                ex.getResponseHeaders().set("Allow", "GET");
                page(ex, 405, "405 Method Not Allowed",
                     "This endpoint accepts GET requests only.");
                return;
            }

            switch (path) {
                case "/success" -> page(ex, 200, "200 OK", "Request succeeded.");
                case "/created" -> page(ex, 201, "201 Created",
                                         "Simulated resource creation response.");
                case "/no-content" -> respond(ex, 204, "");
                case "/bad-request" -> page(ex, 400, "400 Bad Request",
                                             "Simulated invalid request.");
                case "/forbidden" -> page(ex, 403, "403 Forbidden",
                                           "Simulated access denied response.");
                case "/not-found" -> page(ex, 404, "404 Not Found",
                                           "The requested route was not found.");
                case "/method" -> page(ex, 200, "200 OK",
                                        "GET is allowed on this endpoint.");
                case "/conflict" -> page(ex, 409, "409 Conflict",
                                          "Simulated resource conflict.");
                case "/server-error" -> page(ex, 500, "500 Internal Server Error",
                                               "Simulated server error.");
                default -> page(ex, 404, "404 Not Found",
                                "No route matches this URL.");
            }
        });

        server.start();
        System.out.println("Server started at http://127.0.0.1:8080/");
        System.out.println("Press Ctrl+C to stop.");
    }
}

