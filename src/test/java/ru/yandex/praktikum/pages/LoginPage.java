package ru.yandex.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By loginTitle = By.xpath("//h2[text()='Вход']");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By resetPasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить, что отображается форма входа")
    public boolean isLoginFormDisplayed() {
        return isDisplayed(loginTitle);
    }

    @Step("Дождаться отображения формы входа")
    public void waitForLoginForm() {
        waitForVisibility(loginTitle);
    }

    @Step("Ввести email: {email}")
    public void enterEmail(String email) {
        inputText(emailInput, email);
    }

    @Step("Ввести пароль")
    public void enterPassword(String password) {
        inputText(passwordInput, password);
    }

    @Step("Нажать кнопку «Войти»")
    public void clickLoginButton() {
        click(loginButton);
    }

    // Полный сценарий входа: заполнить оба поля и нажать «Войти»
    @Step("Выполнить вход с email: {email}")
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    @Step("Перейти на страницу регистрации по ссылке «Зарегистрироваться»")
    public void clickRegisterLink() {
        click(registerLink);
    }

    @Step("Перейти к восстановлению пароля по ссылке «Восстановить пароль»")
    public void clickResetPasswordLink() {
        click(resetPasswordLink);
    }
}