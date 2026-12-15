package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    // Ожидание видимости элемента
    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Ожидание кликабельности элемента
    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Клик по элементу после ожидания
    protected void click(By locator) {
        waitForClickable(locator).click();
    }

    // Ввод текста в поле
    protected void inputText(By locator, String text) {
        WebElement field = waitForVisibility(locator);
        field.clear();
        field.sendKeys(text);
    }

    // Проверка, что элемент отображается
    public boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Скролл к элементу (если он за пределами экрана)
    protected void scrollTo(By locator) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView();", driver.findElement(locator));
    }
}




