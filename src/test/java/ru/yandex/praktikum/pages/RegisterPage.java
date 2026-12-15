package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    public static final String URL = "https://qa-stellarburgers.education-services.ru/register";

    private final By registerTitle = By.xpath("//h2[text()='Регистрация']");
    private final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By registerEmailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By registerPasswordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By wrongPasswordError =
            By.xpath("//p[contains(@class, 'input__error') and text()='Некорректный пароль']");
    private final By loginLinkOnRegisterPage = By.xpath("//a[text()='Войти']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void waitForRegisterForm() {
        waitForVisibility(registerTitle);
    }

    public void setName(String name) {
        inputText(nameInput, name);
    }

    public void setEmail(String email) {
        inputText(registerEmailInput, email);
    }

    public void setPassword(String password) {
        inputText(registerPasswordInput, password);
    }

    public void clickRegisterButton() {
        click(registerButton);
    }

    public boolean isWrongPasswordErrorShown() {
        return isDisplayed(wrongPasswordError);
    }

    public void clickLoginLink() {
        click(loginLinkOnRegisterPage);
    }
}
