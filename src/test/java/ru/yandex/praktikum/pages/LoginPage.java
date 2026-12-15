package ru.yandex.praktikum.pages;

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

    public boolean isLoginFormDisplayed() {
        return isDisplayed(loginTitle);
    }

    public void waitForLoginForm() {
        waitForVisibility(loginTitle);
    }

    public void enterEmail(String email) {
        inputText(emailInput, email);
    }

    public void enterPassword(String password) {
        inputText(passwordInput, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    // Полный сценарий входа: заполнить оба поля и нажать «Войти»
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public void clickRegisterLink() {
        click(registerLink);
    }

    public void clickResetPasswordLink() {
        click(resetPasswordLink);
    }
}
