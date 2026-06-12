package com.tp7.soap.rest;

import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import com.tp7.soap.service.UserServiceImpl;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class RestUserServer {
    public static final String BASE_URL = "http://localhost:8091";

    public static void main(String[] args) throws Exception {
        final HttpServer server = HttpServer.create(new InetSocketAddress(8091), 0);
        server.createContext("/rest/users", new UserHandler(new UserServiceImpl()));
        server.setExecutor(null);

        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
            public void run() {
                server.stop(0);
                System.out.println("TP7 REST server stopped.");
            }
        }));

        server.start();
        System.out.println("TP7 REST server started successfully.");
        System.out.println("GET    " + BASE_URL + "/rest/users/1");
        System.out.println("POST   " + BASE_URL + "/rest/users?id=1&name=John%20Doe&email=john@example.com");
        System.out.println("DELETE " + BASE_URL + "/rest/users/1");
        System.out.println("Press Ctrl+C to stop the server.");
    }

    static class UserHandler implements HttpHandler {
        private final UserServiceImpl service;

        UserHandler(UserServiceImpl service) {
            this.service = service;
        }

        public void handle(HttpExchange exchange) throws IOException {
            try {
                String method = exchange.getRequestMethod();
                String path = exchange.getRequestURI().getPath();
                Map<String, String> query = parseQuery(exchange.getRequestURI().getRawQuery());

                if ("POST".equalsIgnoreCase(method) && "/rest/users".equals(path)) {
                    int id = Integer.parseInt(query.get("id"));
                    String message = service.addUser(id, query.get("name"), query.get("email"));
                    send(exchange, 201, json("created", message));
                    return;
                }

                if (path.startsWith("/rest/users/")) {
                    int id = Integer.parseInt(path.substring("/rest/users/".length()));
                    if ("GET".equalsIgnoreCase(method)) {
                        send(exchange, 200, json("result", service.getUser(id)));
                        return;
                    }
                    if ("DELETE".equalsIgnoreCase(method)) {
                        send(exchange, 200, json("deleted", service.deleteUser(id)));
                        return;
                    }
                }

                send(exchange, 404, json("error", "REST route not found."));
            } catch (Exception e) {
                send(exchange, 400, json("error", e.getMessage()));
            }
        }

        private Map<String, String> parseQuery(String rawQuery) throws IOException {
            Map<String, String> values = new HashMap<String, String>();
            if (rawQuery == null || rawQuery.trim().isEmpty()) {
                return values;
            }
            String[] parts = rawQuery.split("&");
            for (String part : parts) {
                String[] pair = part.split("=", 2);
                String key = decode(pair[0]);
                String value = pair.length == 2 ? decode(pair[1]) : "";
                values.put(key, value);
            }
            return values;
        }

        private String decode(String value) throws IOException {
            return URLDecoder.decode(value, "UTF-8");
        }

        private void send(HttpExchange exchange, int status, String body) throws IOException {
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            Headers headers = exchange.getResponseHeaders();
            headers.set("Content-Type", "application/json; charset=utf-8");
            exchange.sendResponseHeaders(status, bytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }

        private String json(String key, String value) {
            return "{\"" + escape(key) + "\":\"" + escape(value) + "\"}";
        }

        private String escape(String value) {
            if (value == null) {
                return "";
            }
            return value.replace("\\", "\\\\").replace("\"", "\\\"");
        }
    }
}
