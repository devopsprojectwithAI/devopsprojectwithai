package com.example;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void greetsWorldByDefault() {
        assertTrue(App.greeting(null).startsWith("Hello, World!"));
    }

    @Test
    void greetsByName() {
        assertTrue(App.greeting("Naren").startsWith("Hello, Naren!"));
    }

    @Test
    void healthEndpointReturnsOk() throws Exception {
        HttpServer server = App.start(0);
        try {
            int port = server.getAddress().getPort();
            HttpResponse<String> res = HttpClient.newHttpClient().send(
                    HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/health")).build(),
                    HttpResponse.BodyHandlers.ofString());
            assertEquals(200, res.statusCode());
            assertEquals("OK", res.body());
        } finally {
            server.stop(0);
        }
    }
}
