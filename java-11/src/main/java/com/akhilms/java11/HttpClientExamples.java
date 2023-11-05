package com.akhilms.java11;

import java.net.URI;
import java.net.http.*;
import java.time.Duration;

/**
 * Java 11 - New HTTP Client (java.net.http)
 * Key feature: Built-in HTTP/2 client replacing Apache HttpClient dependency.
 * Supports sync, async, and WebSocket.
 */
public class HttpClientExamples {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        // Synchronous GET
        HttpRequest getRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/get"))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(getRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());
        System.out.println("Body (first 200 chars): " + response.body().substring(0, Math.min(200, response.body().length())));

        // Asynchronous GET — returns CompletableFuture
        client.sendAsync(getRequest, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::statusCode)
                .thenAccept(status -> System.out.println("Async status: " + status))
                .join();

        // POST with JSON body
        HttpRequest postRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/post"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString("{\"name\":\"Akhil\",\"role\":\"developer\"}"))
                .build();

        HttpResponse<String> postResponse = client.send(postRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println("POST status: " + postResponse.statusCode());
    }
}
