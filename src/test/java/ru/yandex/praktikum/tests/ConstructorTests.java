package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import ru.yandex.praktikum.BaseTest;
import ru.yandex.praktikum.locators.Locators;
import ru.yandex.praktikum.pages.MainPage;

public class ConstructorTests extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void bunsSectionVisible() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForBunsSection();
        mainPage.waitForVisible(Locators.BUNS_SECTION_TITLE);
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void saucesSectionVisible() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForBunsSection();
        mainPage.clickSaucesTab();
        mainPage.waitForVisible(Locators.SAUCES_SECTION_TITLE);
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void fillingsSectionVisible() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForBunsSection();
        mainPage.clickFillingsTab();
        mainPage.waitForVisible(Locators.FILLINGS_SECTION_TITLE);
    }
}




