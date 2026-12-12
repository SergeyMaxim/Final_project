package ru.education.qadesk.pages;

import com.codeborne.selenide.SelenideElement;
import ru.education.qadesk.models.Ad;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class AdFormPage {
    private final SelenideElement pageHeader = $(byText("Новое объявление"));
    private final SelenideElement titleInput = $("input[name='name']");
    private final SelenideElement categoryDropdown = $("input[name='category']");
    private final SelenideElement cityDropdown = $("input[name='city']");
    private final SelenideElement descriptionInput = $("textarea[name='description'], input[name='description']");
    private final SelenideElement priceInput = $("input[name='price']");
    private final SelenideElement publishButton = $(byText("Опубликовать"));
    private final SelenideElement saveChangesButton = $(byText("Сохранить изменения"));

    public AdFormPage fillAdForm(Ad ad) {
        pageHeader.shouldBe(visible);
        titleInput.setValue(ad.getTitle());
        selectFromDropdown(categoryDropdown, ad.getCategory());
        $$(byText("Новый")).findBy(visible).click();
        selectFromDropdown(cityDropdown, ad.getCity());
        descriptionInput.setValue(ad.getDescription());
        priceInput.setValue(ad.getPrice());
        return this;
    }

    public void submitNewAd() {
        publishButton.click();
        publishButton.shouldNotBe(visible);
    }

    public void updateTitle(String newTitle) {
        titleInput.clear();
        titleInput.setValue(newTitle);
        saveChangesButton.click();
        saveChangesButton.shouldNotBe(visible);
    }

    private void selectFromDropdown(SelenideElement dropdown, String optionText) {
        if (!optionText.equals(dropdown.getValue())) {
            dropdown.click();
            $$(byText(optionText)).findBy(visible).click();
        }
    }
}