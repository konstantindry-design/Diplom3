package ru.yandex.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.locators.Locators;

public class ResetPasswordPage extends BasePage {

    public static final String URL = "https://qa-stellarburgers.education-services.ru/forgot-password";

    public ResetPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ожидание формы восстановления пароля")
    public void waitForResetForm() {
        waitForVisible(Locators.RESET_TITLE);
    }

    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        setText(Locators.RESET_EMAIL_INPUT, email);
    }

    @Step("Клик по кнопке «Восстановить»")
    public void clickResetButton() {
        click(Locators.RESET_BUTTON);
    }

    @Step("Клик по ссылке «Войти»")
    public void clickLoginLink() {
        click(Locators.LOGIN_LINK_ON_RESET_PAGE);
    }
}
