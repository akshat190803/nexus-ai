package com.nexusai.orchestrator;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.web.server.context.ConfigurableWebServerApplicationContext;
import org.springframework.http.MediaType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NexusAiApplicationTest {

    private static ConfigurableWebServerApplicationContext context;
    private static HttpClient client;

    @BeforeAll
    static void startApplication() {
        context = (ConfigurableWebServerApplicationContext) SpringApplication.run(
                NexusAiApplication.class, "--server.address=127.0.0.1", "--server.port=0",
                "--spring.application.name=nexus-ai-orchestrator", "--nexusai.version=0.1.0");
        client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
    }

    @AfterAll
    static void stopApplication() {
        if (client != null) {
            client.close();
        }
        if (context != null) {
            context.close();
        }
    }

    @Test
    void contextLoads() {
        assertTrue(context.isActive());
    }

    @Test
    void returnsApplicationHealth() throws Exception {
        JSONAssert.assertEquals("""
                {"application":"nexus-ai-orchestrator","status":"UP","version":"0.1.0"}
                """, getJson("/api/v1/health"), true);
    }

    @Test
    void returnsPlatformInformation() throws Exception {
        JSONAssert.assertEquals("""
                {
                  "name":"NexusAI",
                  "version":"0.1.0",
                  "description":"AI Knowledge and Agent Orchestration Platform",
                  "developmentStage":"FOUNDATION"
                }
                """, getJson("/api/v1/info"), true);
    }

    @Test
    void returnsActuatorHealth() throws Exception {
        JSONAssert.assertEquals("""
                {"status":"UP"}
                """, getJson("/actuator/health"), false);
    }

    private String getJson(String path) throws IOException, InterruptedException {
        int port = context.getWebServer().getPort();
        HttpRequest request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + path))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(200, response.statusCode());
        MediaType contentType = MediaType.parseMediaType(response.headers().firstValue("Content-Type").orElseThrow());
        assertTrue(MediaType.APPLICATION_JSON.isCompatibleWith(contentType)
                || MediaType.parseMediaType("application/*+json").includes(contentType));
        return response.body();
    }
}
