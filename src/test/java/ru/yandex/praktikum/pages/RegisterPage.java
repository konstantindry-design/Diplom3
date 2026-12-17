package ru.yandex.praktikum.pages;

import io.qameta.allure.Step;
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

    @Step("Дождаться отображения формы регистрации")
    public void waitForRegisterForm() {
        waitForVisibility(registerTitle);
    }

    @Step("Ввести имя: {name}")
    public void setName(String name) {
        inputText(nameInput, name);
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        inputText(registerEmailInput, email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        inputText(registerPasswordInput, password);
    }

    @Step("Нажать кнопку «Зарегистрироваться»")
    public void clickRegisterButton() {
        click(registerButton);
    }

    @Step("Проверить, что отображается ошибка «Некорректный пароль»")
    public boolean isWrongPasswordErrorShown() {
        return isDisplayed(wrongPasswordError);
    }

    @Step("Перейти на страницу входа по ссылке «Войти»")
    public void clickLoginLink() {
        click(loginLinkOnRegisterPage);
    }
}