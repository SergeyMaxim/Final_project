package ru.education.qadesk.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class MainPage {
    private static final String BASE_URL = "https://qa-desk.education-services.ru/";

    // "Вход и регистрация"
    private final SelenideElement loginAndRegisterButton = $(byText("\u0412\u0445\u043e\u0434 \u0438 \u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0430\u0446\u0438\u044f"));
    // "Разместить объявление"
    private final SelenideElement createAdButton = $(byText("\u0420\u0430\u0437\u043c\u0435\u0441\u0442\u0438\u0442\u044c \u043e\u0431\u044a\u044f\u0432\u043b\u0435\u043d\u0438\u0435"));
    private final SelenideElement userNameLabel = $("h3.profileText");
    private final SelenideElement searchInput = $("input[name='name']");
    // "Применить"
    private final SelenideElement applyFilterButton = $(byText("\u041f\u0440\u0438\u043c\u0435\u043d\u0438\u0442\u044c"));

    public MainPage openPage() {
        open(BASE_URL);
        return this;
    }

    public AuthPage openAuth() {
        loginAndRegisterButton.shouldBe(visible).click();
        return new AuthPage();
    }

    public AdFormPage clickCreateAd() {
        createAdButton.shouldBe(visible).click();
        return new AdFormPage();
    }

    public ProfilePage openProfile() {
        $("button.circleSmall").shouldBe(visible).click();
        return new ProfilePage();
    }

    public void shouldBeAuthorized() {
        userNameLabel.shouldBe(visible);
    }

    public void searchByTitle(String title) {
        searchInput.shouldBe(visible).clear();
        searchInput.setValue(title).pressEnter();
        applyFilterButton.shouldBe(visible).click();
    }

    public void openAdByTitle(String title) {
        SelenideElement adTitle = $(byXpath("//div[contains(@class,'card')]//h2[normalize-space()='" + title + "']"))
                .shouldBe(visible);
        adTitle.scrollIntoView("{block: 'center'}");
        adTitle.click();
        adTitle.shouldNotBe(visible);
    }

    public void shouldSeeAdWithTitle(String title) {
        $(byXpath("//div[contains(@class,'card')]//h2[normalize-space()='" + title + "']")).shouldBe(visible);
    }

    public void shouldNotSeeAdWithTitle(String title) {
        $(byXpath("//div[contains(@class,'card')]//h2[normalize-space()='" + title + "']")).shouldNot(exist);
    }
}