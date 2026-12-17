package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.BaseTest;
import ru.yandex.praktikum.api.User;
import ru.yandex.praktikum.api.UserApiClient;
import ru.yandex.praktikum.pages.LoginPage;
import ru.yandex.praktikum.pages.MainPage;
import ru.yandex.praktikum.pages.RegisterPage;
import ru.yandex.praktikum.pages.ResetPasswordPage;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class LoginTests extends BaseTest {

    private final UserApiClient userApiClient = new UserApiClient();

    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private ResetPasswordPage resetPasswordPage;

    private String email;
    private final String password = "123456";
    private String accessToken;

    @Before
    public void initPagesAndUser() {
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        resetPasswordPage = new ResetPasswordPage(driver);

        email = "test-user-" + UUID.randomUUID().toString() + "@yandex.ru";
        accessToken = userApiClient.register(new User(email, password, "Виктор"));
    }

    @After
    public void deleteUser() {
        if (accessToken != null) {
            userApiClient.delete(accessToken);
            accessToken = null;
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

