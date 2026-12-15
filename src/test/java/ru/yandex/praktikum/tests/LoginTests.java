package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.BaseTest;
import ru.yandex.praktikum.pages.LoginPage;
import ru.yandex.praktikum.pages.MainPage;
import ru.yandex.praktikum.pages.RegisterPage;
import ru.yandex.praktikum.pages.ResetPasswordPage;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class LoginTests extends BaseTest {

    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private ResetPasswordPage resetPasswordPage;

    private String email;
    private final String password = "123456";
    private String accessToken;
    private static final String BASE_API_URL = "https://qa-stellarburgers.education-services.ru/api";
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    @Before
    public void initPagesAndUser() {
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        resetPasswordPage = new ResetPasswordPage(driver);

        email = "test-user-" + UUID.randomUUID().toString() + "@yandex.ru";

        createUserViaApi(email, password);
    }

    @After
    public void deleteUser() {
        if (accessToken != null) {
            deleteUserViaApi(accessToken);
        }
    }

    /**
     * Регистрация пользователя через API: POST /api/auth/register
     * Токен из ответа сохраняем для последующего удаления.
     */
    private void createUserViaApi(String email, String password) {
        String jsonBody = String.format(
                "{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"Виктор\"}", email, password);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_API_URL + "/auth/register"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        try {
            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String body = response.body();
                // accessToken приходит в виде "Bearer eyJ...", сохраняем как есть
                int start = body.indexOf("accessToken\":\"") + "accessToken\":\"".length();
                int end = body.indexOf("\"", start);
                accessToken = body.substring(start, end);
            } else {
                throw new RuntimeException("API registration failed with status: "
                        + response.statusCode() + ", body: " + response.body());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to create user via API", e);
        }
    }

    /**
     * Удаление пользователя через API: DELETE /api/auth/user
     * Требует токен, полученный при регистрации.
     */
    private void deleteUserViaApi(String token) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_API_URL + "/auth/user"))
                .header("Authorization", token) // токен уже содержит "Bearer ..."
                .DELETE()
                .build();

        try {
            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                System.err.println("Warning: delete user failed. Status: "
                        + response.statusCode() + ", body: " + response.body());
            }
        } catch (Exception e) {
            System.err.println("Warning: exception while deleting user: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    public void loginViaMainPageButton() {
        driver.get(MainPage.URL);
        mainPage.clickLoginButton();

        loginPage.waitForLoginForm();
        loginPage.login(email, password);

        assertTrue("После входа через кнопку на главной кнопка «Оформить заказ» не появилась",
                mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    public void loginViaPersonalCabinetButton() {
        driver.get(MainPage.URL);
        mainPage.clickPersonalCabinetButton();

        loginPage.waitForLoginForm();
        loginPage.login(email, password);

        assertTrue("После входа через «Личный Кабинет» кнопка «Оформить заказ» не появилась",
                mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginViaRegistrationPageLink() {
        driver.get(MainPage.URL);
        mainPage.clickLoginButton();
        loginPage.waitForLoginForm();
        loginPage.clickRegisterLink();

        registerPage.waitForRegisterForm();
        registerPage.clickLoginLink();

        loginPage.waitForLoginForm();
        loginPage.login(email, password);

        assertTrue("После входа через страницу регистрации кнопка «Оформить заказ» не появилась",
                mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginViaResetPasswordPageLink() {
        driver.get(MainPage.URL);
        mainPage.clickLoginButton();
        loginPage.waitForLoginForm();
        loginPage.clickResetPasswordLink();

        resetPasswordPage.waitForResetForm();
        resetPasswordPage.clickLoginLink();

        loginPage.waitForLoginForm();
        loginPage.login(email, password);

        assertTrue("После входа через страницу восстановления пароля кнопка «Оформить заказ» не появилась",
                mainPage.isOrderButtonDisplayed());
    }
}
