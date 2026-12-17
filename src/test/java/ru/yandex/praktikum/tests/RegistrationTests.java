package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.BaseTest;
import ru.yandex.praktikum.api.UserApiClient;
import ru.yandex.praktikum.pages.LoginPage;
import ru.yandex.praktikum.pages.RegisterPage;

import static org.junit.Assert.assertTrue;

public class RegistrationTests extends BaseTest {

    private final UserApiClient userApiClient = new UserApiClient();

    private LoginPage loginPage;
    private RegisterPage registerPage;

    private final String name = "Виктор";
    private final String password = "123456";
    private String email;

    private String accessToken;

    @Before
    public void initPages() {
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        // уникальная почта на каждый прогон, чтобы не упереться в «уже зарегистрирован»
        email = "test-user-" + System.currentTimeMillis() + "@yandex.ru";
        driver.get(RegisterPage.URL);
        registerPage.waitForRegisterForm();
    }

    @After
    public void deleteCreatedUser() {
        if (accessToken != null) {
            userApiClient.delete(accessToken);
            accessToken = null;
        }
    }

    @Test
    @DisplayName("Успешная регистрация открывает страницу входа")
    public void successfulRegistrationLeadsToLoginPage() {
        registerPage.setName(name);
        registerPage.setEmail(email);
        registerPage.setPassword(password);
        registerPage.clickRegisterButton();

        loginPage.waitForLoginForm();
        assertTrue("После успешной регистрации не открылась страница входа",
                loginPage.isLoginFormDisplayed());

        // получаем токен, чтобы @After мог удалить пользователя
        try {
            accessToken = userApiClient.login(email, password);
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
        assertTrue("Ошибка «Некорректный пароль» не появилась",
                registerPage.isWrongPasswordErrorShown());
    }
}
