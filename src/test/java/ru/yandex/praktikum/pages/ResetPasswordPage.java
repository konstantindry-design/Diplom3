package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResetPasswordPage extends BasePage {

    private final By resetTitle = By.xpath("//h2[text()='Восстановление пароля']");
    private final By resetEmailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By resetButton = By.xpath("//button[text()='Восстановить']");
    private final By loginLinkOnResetPage = By.xpath("//a[text()='Войти']");

    public ResetPasswordPage(WebDriver driver) {
        super(driver);
    }

    public void waitForResetForm() {
        waitForVisibility(resetTitle);
    }

    public void enterEmail(String email) {
        inputText(resetEmailInput, email);
    }

    public void clickResetButton() {
        click(resetButton);
    }

    public void clickLoginLink() {
        click(loginLinkOnResetPage);
    }
}
