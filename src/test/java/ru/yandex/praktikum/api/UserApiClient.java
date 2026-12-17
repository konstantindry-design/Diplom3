package ru.yandex.praktikum.api;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class UserApiClient {

    private static final String BASE_API_URL =
            System.getProperty("base.url", "https://qa-stellarburgers.education-services.ru/api");

    private final Gson gson = new Gson();
    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public String register(User user) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_API_URL + "/auth/register"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(user)))
                .build();

        HttpResponse<String> response = send(request);
        if (response.statusCode() != 200) {
            throw new RuntimeException("API registration failed with status: "
                    + response.statusCode() + ", body: " + response.body());
        }
        return extractToken(response.body());
    }

    public String login(String email, String password) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_API_URL + "/auth/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(
                        gson.toJson(new User(email, password, null))))
                .build();

        HttpResponse<String> response = send(request);
        if (response.statusCode() != 200) {
            throw new RuntimeException("API login failed with status: "
                    + response.statusCode() + ", body: " + response.body());
        }
        return extractToken(response.body());
    }

    public void delete(String token) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_API_URL + "/auth/user"))
                .header("Authorization", token)
                .DELETE()
                .build();

        HttpResponse<String> response = send(request);
        if (response.statusCode() != 200 && response.statusCode() != 202) {
            System.err.println("Warning: delete user failed. Status: "
                    + response.statusCode() + ", body: " + response.body());
        }
    }

    private HttpResponse<String> send(HttpRequest request) {
        try {
            return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException("API request failed: " + request.uri(), e);
        }
    }

    private String extractToken(String body) {
        JsonObject json = gson.fromJson(body, JsonObject.class);
        return json.get("accessToken").getAsString();
    }
}
