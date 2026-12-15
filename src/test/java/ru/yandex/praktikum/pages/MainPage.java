package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    public static final String URL = "https://qa-stellarburgers.education-services.ru/";

    // Главная страница
    private final By loginButtonOnMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalCabinetButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By makeOrderButton = By.xpath("//button[text()='Оформить заказ']");

    // Вкладки конструктора
    private final By bunsTab = By.xpath("//span[text()='Булки']");
    private final By saucesTab = By.xpath("//span[text()='Соусы']");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']");
    private final By bunsSectionTitle = By.xpath("//h2[text()='Булки']");
    private final By saucesSectionTitle = By.xpath("//h2[text()='Соусы']");
    private final By fillingsSectionTitle = By.xpath("//h2[text()='Начинки']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public void clickLoginButtonOnMain() {
        click(loginButtonOnMain);
    }

    public void clickLoginButton() {
        click(loginButtonOnMain);
    }

    public void clickPersonalCabinetButton() {
        click(personalCabinetButton);
    }

    public boolean isOrderButtonDisplayed() {
        return isDisplayed(makeOrderButton);
    }

    public void clickSaucesTab() {
        click(saucesTab);
    }

    public void clickFillingsTab() {
        click(fillingsTab);
    }

    public boolean isBunsSectionDisplayed() {
        return isDisplayed(bunsSectionTitle);
    }

    public boolean isSaucesSectionDisplayed() {
        return isDisplayed(saucesSectionTitle);
    }

    public boolean isFillingsSectionDisplayed() {
        return isDisplayed(fillingsSectionTitle);
    }
}
