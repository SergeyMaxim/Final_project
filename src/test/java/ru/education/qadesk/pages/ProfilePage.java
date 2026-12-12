package ru.education.qadesk.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class ProfilePage {
    private final SelenideElement profileHeader = $(byText("\u041c\u043e\u0439 \u043f\u0440\u043e\u0444\u0438\u043b\u044c"));
    private final SelenideElement deleteButton = $(byText("\u0423\u0434\u0430\u043b\u0438\u0442\u044c"));

    public ProfilePage shouldBeOpened() {
        profileHeader.shouldBe(visible);
        return this;
    }

    public AdFormPage clickEditOnAd(String title) {
        SelenideElement card = $(byXpath("//div[contains(@class,'card')][.//h2[normalize-space()='" + title + "']]"))
                .shouldBe(visible);
        card.scrollIntoView("{block: 'center'}");
        card.$("button.editButton").shouldBe(visible).click();
        return new AdFormPage();
    }

    public void clickDeleteButton() {
        deleteButton.scrollIntoView("{block: 'center'}").shouldBe(visible).click();
        deleteButton.shouldNotBe(visible);
    }

    public void shouldSeeAd(String title) {
        $(byXpath("//div[contains(@class,'card')]//h2[normalize-space()='" + title + "']")).shouldBe(visible);
    }

    public void shouldNotSeeAd(String title) {
        $(byXpath("//div[contains(@class,'card')]//h2[normalize-space()='" + title + "']")).shouldNot(exist);
    }
}