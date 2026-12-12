package ru.education.qadesk.hooks;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.qameta.allure.selenide.AllureSelenide;

public class Hooks {

    @Before
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;          // 15 сек вместо 4/8 сек на ожидание элементов
        Configuration.pageLoadTimeout = 60000;  // 60 сек вместо 30 сек на загрузку страницы
        Configuration.pageLoadStrategy = "eager"; // не ждать фоновые скрипты/картинки

        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }

    @After
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}