package ru.yandex.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    public static final String URL = "https://qa-stellarburgers.education-services.ru/";

    // Главная страница
    private final By loginButtonOnMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalCabinetButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By makeOrderButton = By.xpath("//button[text()='Оформить заказ']");

    // Вкладки конструктора
    private final By bunsTab = By.xpath("//div[contains(@class,'tab_tab__')][span[text()='Булки']]");
    private final By saucesTab = By.xpath("//div[contains(@class,'tab_tab__')][span[text()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[contains(@class,'tab_tab__')][span[text()='Начинки']]");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать кнопку «Войти в аккаунт»")
    public void clickLoginButton() {
        click(loginButtonOnMain);
    }

    @Step("Нажать кнопку «Личный Кабинет»")
    public void clickPersonalCabinetButton() {
        click(personalCabinetButton);
    }

    @Step("Проверить, что отображается кнопка «Оформить заказ»")
    public boolean isOrderButtonDisplayed() {
        return isDisplayed(makeOrderButton);
    }

    @Step("Кликнуть по вкладке «Булки»")
    public void clickBunsTab() {
        click(bunsTab);
    }

    @Step("Кликнуть по вкладке «Соусы»")
    public void clickSaucesTab() {
        click(saucesTab);
    }

    @Step("Кликнуть по вкладке «Начинки»")
    public void clickFillingsTab() {
        click(fillingsTab);
    }

    // Проверка активной вкладки по атрибуту class:
    // у текущего раздела в className есть tab_tab_type_current__2BEPc
    @Step("Проверить, что вкладка «Булки» активна")
    public boolean isBunsSectionSelected() {
        return isTabSelected(bunsTab);
    }

    @Step("Проверить, что вкладка «Соусы» активна")
    public boolean isSaucesSectionSelected() {
        return isTabSelected(saucesTab);
    }

    @Step("Проверить, что вкладка «Начинки» активна")
    public boolean isFillingsSectionSelected() {
        return isTabSelected(fillingsTab);
    }

    private boolean isTabSelected(By tab) {
        try {
            waitForVisibility(tab);
            return driver.findElement(tab).getAttribute("class")
                    .contains("tab_tab_type_current__2BEPc");
        } catch (Exception e) {
            return false;
        }
    }
}