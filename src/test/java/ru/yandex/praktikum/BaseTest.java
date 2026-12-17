package ru.yandex.praktikum;

import io.qameta.allure.Attachment;
import org.junit.Before;
import org.junit.Rule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    // Падение фиксируется в failed(), скриншот и закрытие браузера — в finished(),
    // который вызывается строго после failed(). Так скриншот снимается
    // с ещё живого браузера, а не с закрытой сессии
    @Rule
    public TestWatcher screenshotRule = new TestWatcher() {
        @Override
        protected void failed(Throwable e, Description description) {
            testFailed = true;
        }

        @Override
        protected void finished(Description description) {
            try {
                if (testFailed && driver != null) {
                    saveScreenshot();
                }
            } finally {
                testFailed = false;
                if (driver != null) {
                    driver.quit();
                    driver = null;
                }
            }
        }
    };

    private boolean testFailed;

    @Before
    public void setUp() {
        driver = DriverFactory.create(System.getProperty("browser", "chrome"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().window().maximize();
    }

    @Attachment(value = "Скриншот при падении", type = "image/png")
    private byte[] saveScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
