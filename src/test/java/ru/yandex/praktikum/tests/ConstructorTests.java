package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import ru.yandex.praktikum.BaseTest;
import ru.yandex.praktikum.pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTests extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void bunsSectionVisible() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);

        assertTrue("Раздел «Булки» не отображается после открытия главной страницы",
                mainPage.isBunsSectionDisplayed());
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void saucesSectionVisible() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();

        assertTrue("Раздел «Соусы» не отображается после клика по вкладке",
                mainPage.isSaucesSectionDisplayed());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void fillingsSectionVisible() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();

        assertTrue("Раздел «Начинки» не отображается после клика по вкладке",
                mainPage.isFillingsSectionDisplayed());
    }
}