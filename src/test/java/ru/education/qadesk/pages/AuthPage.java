package ru.education.qadesk.pages;

import com.codeborne.selenide.SelenideElement;
import ru.education.qadesk.models.User;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class AuthPage {
    private final SelenideElement emailInput = $("[name='email']");
    private final SelenideElement passwordInput = $("[name='password']");
    private final SelenideElement submitPasswordInput = $("[name='submitPassword']");
    private final SelenideElement loginButton = $(byXpath("//button[normalize-space()='Войти']"));
    private final SelenideElement noAccountButton = $(byXpath("//button[normalize-space()='Нет аккаунта']"));
    private final SelenideElement createAccountButton = $(byXpath("//button[normalize-space()='Создать аккаунт']"));

    public void login(User user) {
        emailInput.setValue(user.getEmail());
        passwordInput.setValue(user.getPassword());
        loginButton.click();
    }

    public void register(User user) {
        if (!submitPasswordInput.isDisplayed()) {
            noAccountButton.click();
        }
        emailInput.setValue(user.getEmail());
        passwordInput.setValue(user.getPassword());
        submitPasswordInput.setValue(user.getPassword());
        createAccountButton.click();
    }

    public void shouldSeeErrorMessage() {
        $("[class*='error'], [class*='Error'], span[style*='red']").shouldBe(visible);
    }
}