package ru.yandex.praktikum;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private DriverFactory() { }

    public static WebDriver create(String browser) {
        if ("chrome".equalsIgnoreCase(browser)) {
            WebDriverManager.chromedriver().setup();
            return new ChromeDriver();
        }
        if ("yandex".equalsIgnoreCase(browser)) {
            System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\yandexdriver.exe");
            ChromeOptions options = new ChromeOptions();
            options.setBinary("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe");
            return new ChromeDriver(options);
        }
        throw new IllegalArgumentException("Браузер не поддерживается: " + browser);
    }
}



