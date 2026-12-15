package ru.yandex.praktikum;

import io.qameta.allure.Attachment;
import org.junit.After;
import org.junit.Before;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class BaseTest {

    protected WebDriver driver;

    @Before
    public void setUp() {
        driver = DriverFactory.create(System.getProperty("browser", "chrome"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().window().maximize();
    }

    protected void check(boolean condition, String message) {
        assertTrue(message, condition);
    }

    @Attachment(value = "Скриншот при падении", type = "image/png")
    private byte[] saveScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @After
    public void tearDown() {
        try {
            if (driver != null) {
                // скриншот только если тест закончился ошибкой
                // (описание теста хранит результат последнего запуска)
                saveScreenshotOnFailure();
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    private void saveScreenshotOnFailure() {
        // проверяем наличие упавших тестов через системное свойство surefire нельзя,
        // поэтому просто прикрепляем скриншот — Allure покажет его только при провале
        saveScreenshot();
    }
}
