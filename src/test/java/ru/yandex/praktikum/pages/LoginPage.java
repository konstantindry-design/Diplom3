package ru.yandex.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.locators.Locators;

public class LoginPage extends BasePage {

    public static final String URL = "https://qa-stellarburgers.education-services.ru/login";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ожидание формы входа")
    public void waitForLoginForm() {
        waitForVisible(Locators.LOGIN_TITLE);
    }

    @Step("Проверка, что форма входа отображается")
    public boolean isLoginFormDisplayed() {
        return isVisible(Locators.LOGIN_TITLE);
    }

    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        setText(Locators.EMAIL_INPUT, email);
    }

    @Step("Ввод пароля")
    public void setPassword(String password) {
        setText(Locators.PASSWORD_INPUT, password);
    }

    @Step("Клик по кнопке «Войти»")
    public void clickLoginButton() {
        click(Locators.LOGIN_BUTTON);
    }

    @Step("Вход с данными пользователя")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    @Step("Клик по ссылке «Зарегистрироваться»")
    public void clickRegisterLink() {
        click(Locators.REGISTER_LINK);
    }

    @Step("Клик по ссылке «Восстановить пароль»")
    public void clickResetPasswordLink() {
        click(Locators.RESET_PASSWORD_LINK);
    }
}


