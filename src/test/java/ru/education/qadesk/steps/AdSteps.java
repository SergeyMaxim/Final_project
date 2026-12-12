package ru.education.qadesk.steps;


import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.education.qadesk.context.TestContext;
import ru.education.qadesk.models.Ad;
import ru.education.qadesk.pages.MainPage;
import ru.education.qadesk.utils.DataGenerator;
import ru.education.qadesk.pages.ProfilePage;

public class AdSteps {
    private final TestContext context;
    private final MainPage mainPage = new MainPage();

    public AdSteps(TestContext context) {
        this.context = context;
    }

    @Дано("у пользователя уже есть созданное объявление в категории {string}")
    @Когда("пользователь создает новое объявление в категории {string}")
    public void createAd(String category) {
        Ad ad = DataGenerator.generateAd(category);
        context.setAd(ad);
        mainPage.clickCreateAd().fillAdForm(ad).submitNewAd();
    }

    @Когда("пользователь изменяет название своего объявления на {string}")
    public void editAdTitle(String newTitle) {
        String oldTitle = context.getAd().getTitle();
        mainPage.openProfile()
                .shouldBeOpened()
                .clickEditOnAd(oldTitle)
                .updateTitle(newTitle);
        context.getAd().setTitle(newTitle);
    }

    @Когда("пользователь удаляет свое объявление")
    public void deleteAd() {
        String title = context.getAd().getTitle();
        mainPage.openPage();
        mainPage.searchByTitle(title);
        mainPage.openAdByTitle(title);
        new ProfilePage().clickDeleteButton();
    }

    @Тогда("созданное объявление отображается в списке объявлений")
    public void verifyAdCreated() {
        mainPage.searchByTitle(context.getAd().getTitle());
        mainPage.shouldSeeAdWithTitle(context.getAd().getTitle());
    }

    @Тогда("в списке объявлений отображается обновленное название {string}")
    public void verifyAdUpdated(String updatedTitle) {
        mainPage.openPage();
        mainPage.searchByTitle(updatedTitle);
        mainPage.shouldSeeAdWithTitle(updatedTitle);
    }

    @Тогда("удаленное объявление больше не отображается в списке")
    public void verifyAdDeleted() {
        mainPage.openPage();
        mainPage.searchByTitle(context.getAd().getTitle());
        mainPage.shouldNotSeeAdWithTitle(context.getAd().getTitle());
    }
}