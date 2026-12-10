package ru.yandex.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.locators.Locators;

public class RegisterPage extends BasePage {

    public static final String URL = "https://qa-stellarburgers.education-services.ru/register";

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ожидание формы регистрации")
    public void waitForRegisterForm() {
        waitForVisible(Locators.REGISTER_TITLE);
    }

    @Step("Ввод имени: {name}")
    public void setName(String name) {
        setText(Locators.NAME_INPUT, name);
    }

    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        setText(Locators.REGISTER_EMAIL_INPUT, email);
    }

    @Step("Ввод пароля")
    public void setPassword(String password) {
        setText(Locators.REGISTER_PASSWORD_INPUT, password);
    }

    @Step("Клик по кнопке «Зарегистрироваться»")
    public void clickRegisterButton() {
        click(Locators.REGISTER_BUTTON);
    }

    @Step("Проверка ошибки «Некорректный пароль»")
    public boolean isWrongPasswordErrorShown() {
        return isVisible(Locators.WRONG_PASSWORD_ERROR);
    }

    @Step("Клик по ссылке «Войти»")
    public void clickLoginLink() {
        click(Locators.LOGIN_LINK_ON_REGISTER_PAGE);
    }
}


