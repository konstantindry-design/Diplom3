package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.BaseTest;
import ru.yandex.praktikum.pages.LoginPage;
import ru.yandex.praktikum.pages.MainPage;
import ru.yandex.praktikum.pages.RegisterPage;
import ru.yandex.praktikum.pages.ResetPasswordPage;

public class LoginTests extends BaseTest {

    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private ResetPasswordPage resetPasswordPage;

    private String email;
    private final String password = "123456";

    @Before
    public void initPagesAndUser() {
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        resetPasswordPage = new ResetPasswordPage(driver);

        // перед каждым тестом создаём пользователя через UI:
        // после регистрации он не залогинен, можно тестировать вход
        email = "test-user-" + System.currentTimeMillis() + "@yandex.ru";
        driver.get(RegisterPage.URL);
        registerPage.waitForRegisterForm();
        registerPage.setName("Виктор");
        registerPage.setEmail(email);
        registerPage.setPassword(password);
        registerPage.clickRegisterButton();
        loginPage.waitForLoginForm();
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    public void loginViaMainPageButton() {
        driver.get(MainPage.URL);
        mainPage.clickLoginButton();

        loginPage.waitForLoginForm();
        loginPage.login(email, password);

        check(mainPage.isOrderButtonDisplayed(),
                "После входа через кнопку на главной кнопка «Оформить заказ» не появилась");
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    public void loginViaPersonalCabinetButton() {
        driver.get(MainPage.URL);
        mainPage.clickPersonalCabinetButton();

        loginPage.waitForLoginForm();
        loginPage.login(email, password);

        check(mainPage.isOrderButtonDisplayed(),
                "После входа через «Личный Кабинет» кнопка «Оформить заказ» не появилась");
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

        check(mainPage.isOrderButtonDisplayed(),
                "После входа через страницу регистрации кнопка «Оформить заказ» не появилась");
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

        check(mainPage.isOrderButtonDisplayed(),
                "После входа через страницу восстановления пароля кнопка «Оформить заказ» не появилась");
    }
}

