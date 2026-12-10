package ru.yandex.praktikum.locators;

import org.openqa.selenium.By;

public class Locators {

    // Главная страница
    public static final By LOGIN_BUTTON_ON_MAIN = By.xpath("//button[text()='Войти в аккаунт']");
    public static final By PERSONAL_CABINET_BUTTON = By.xpath("//p[text()='Личный Кабинет']");
    public static final By MAKE_ORDER_BUTTON = By.xpath("//button[text()='Оформить заказ']");

    // Вкладки конструктора
    public static final By BUNS_TAB = By.xpath("//span[text()='Булки']");
    public static final By SAUCES_TAB = By.xpath("//span[text()='Соусы']");
    public static final By FILLINGS_TAB = By.xpath("//span[text()='Начинки']");
    public static final By BUNS_SECTION_TITLE = By.xpath("//h2[text()='Булки']");
    public static final By SAUCES_SECTION_TITLE = By.xpath("//h2[text()='Соусы']");
    public static final By FILLINGS_SECTION_TITLE = By.xpath("//h2[text()='Начинки']");

    // Страница входа
    public static final By LOGIN_TITLE = By.xpath("//h2[text()='Вход']");
    public static final By EMAIL_INPUT = By.xpath("//label[text()='Email']/following-sibling::input");
    public static final By PASSWORD_INPUT = By.xpath("//label[text()='Пароль']/following-sibling::input");
    public static final By LOGIN_BUTTON = By.xpath("//button[text()='Войти']");
    public static final By REGISTER_LINK = By.xpath("//a[text()='Зарегистрироваться']");
    public static final By RESET_PASSWORD_LINK = By.xpath("//a[text()='Восстановить пароль']");

    // Страница регистрации
    public static final By REGISTER_TITLE = By.xpath("//h2[text()='Регистрация']");
    public static final By NAME_INPUT = By.xpath("//label[text()='Имя']/following-sibling::input");
    public static final By REGISTER_EMAIL_INPUT = By.xpath("//label[text()='Email']/following-sibling::input");
    public static final By REGISTER_PASSWORD_INPUT = By.xpath("//label[text()='Пароль']/following-sibling::input");
    public static final By REGISTER_BUTTON = By.xpath("//button[text()='Зарегистрироваться']");
    public static final By WRONG_PASSWORD_ERROR =
            By.xpath("//p[contains(@class, 'input__error') and text()='Некорректный пароль']");
    public static final By LOGIN_LINK_ON_REGISTER_PAGE = By.xpath("//a[text()='Войти']");

    // Страница восстановления пароля
    public static final By RESET_TITLE = By.xpath("//h2[text()='Восстановление пароля']");
    public static final By RESET_EMAIL_INPUT = By.xpath("//label[text()='Email']/following-sibling::input");
    public static final By RESET_BUTTON = By.xpath("//button[text()='Восстановить']");
    public static final By LOGIN_LINK_ON_RESET_PAGE = By.xpath("//a[text()='Войти']");
}

