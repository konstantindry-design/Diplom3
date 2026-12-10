package ru.yandex.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.locators.Locators;

public class MainPage extends BasePage {

    public static final String URL = "https://qa-stellarburgers.education-services.ru/";

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(URL);
    }

    @Step("Клик по кнопке «Войти в аккаунт»")
    public void clickLoginButton() {
        click(Locators.LOGIN_BUTTON_ON_MAIN);
    }

    @Step("Клик по кнопке «Личный Кабинет»")
    public void clickPersonalCabinetButton() {
        click(Locators.PERSONAL_CABINET_BUTTON);
    }

    @Step("Клик по вкладке «Булки»")
    public void clickBunsTab() {
        click(Locators.BUNS_TAB);
    }

    @Step("Клик по вкладке «Соусы»")
    public void clickSaucesTab() {
        click(Locators.SAUCES_TAB);
    }

    @Step("Клик по вкладке «Начинки»")
    public void clickFillingsTab() {
        click(Locators.FILLINGS_TAB);
    }

    @Step("Ожидание загрузки главной страницы")
    public void waitForBunsSection() {
        waitForVisible(Locators.BUNS_SECTION_TITLE);
    }

    @Step("Проверка, что раздел «Соусы» виден")
    public void waitForSaucesSection() {
        waitForVisible(Locators.SAUCES_SECTION_TITLE);
    }

    @Step("Проверка, что раздел «Начинки» виден")
    public void waitForFillingsSection() {
        waitForVisible(Locators.FILLINGS_SECTION_TITLE);
    }

    @Step("Проверка, что кнопка «Оформить заказ» видна")
    public boolean isOrderButtonDisplayed() {
        return isVisible(Locators.MAKE_ORDER_BUTTON);
    }
}



