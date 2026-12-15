package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.BaseTest;
import ru.yandex.praktikum.pages.LoginPage;
import ru.yandex.praktikum.pages.RegisterPage;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class RegistrationTests extends BaseTest {

    private LoginPage loginPage;
    private RegisterPage registerPage;

    private final String name = "Виктор";
    private final String password = "123456";
    private String email;

    private String accessToken;
    private static final String BASE_API_URL = "https://qa-stellarburgers.education-services.ru/api";
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    @Before
    public void initPages() {
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        email = "test-user-" + System.currentTimeMillis() + "@yandex.ru";
        driver.get(RegisterPage.URL);
        registerPage.waitForRegisterForm();
    }

    @After
    public void deleteCreatedUser() {
        if (accessToken == null) {
            return;
        }
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_API_URL + "/auth/user"))
                    .header("Authorization", accessToken) // токен уже содержит "Bearer ..."
                    .DELETE()
                    .build();
            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                System.err.println("Warning: delete user failed. Status: "
                        + response.statusCode() + ", body: " + response.body());
            }
        } catch (Exception e) {
            System.err.println("Warning: exception while deleting user: " + e.getMessage());
        }
        accessToken = null;
    }

    private String loginViaApi(String email, String password) throws Exception {
        String json = String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_API_URL + "/auth/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();
        int start = body.indexOf("accessToken\":\"") + "accessToken\":\"".length();
        return body.substring(start, body.indexOf("\"", start));
    }

    @Test
    @DisplayName("Успешная регистрация открывает страницу входа")
    public void successfulRegistrationLeadsToLoginPage() {
        registerPage.setName(name);
        registerPage.setEmail(email);
        registerPage.setPassword(password);
        registerPage.clickRegisterButton();

        loginPage.waitForLoginForm();
        check(loginPage.isLoginFormDisplayed(),
                "После успешной регистрации не открылась страница входа");

        try {
            accessToken = loginViaApi(email, password);
        } catch (Exception e) {
            System.err.println("Warning: could not get token for cleanup: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Ошибка при пароле короче 6 символов")
    public void shortPasswordShowsError() {
        registerPage.setName(name);
        registerPage.setEmail(email);
        registerPage.setPassword("123");
        registerPage.clickRegisterButton();

        registerPage.waitForRegisterForm();
        check(registerPage.isWrongPasswordErrorShown(),
                "Ошибка «Некорректный пароль» не появилась");
    }
}
