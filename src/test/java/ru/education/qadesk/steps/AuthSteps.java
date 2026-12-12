package ru.education.qadesk.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import ru.education.qadesk.api.UserApiClient;
import ru.education.qadesk.context.TestContext;
import ru.education.qadesk.models.User;
import ru.education.qadesk.pages.AuthPage;
import ru.education.qadesk.pages.MainPage;
import ru.education.qadesk.utils.DataGenerator;

public class AuthSteps {
    private final TestContext context;
    private final MainPage mainPage = new MainPage();
    private final AuthPage authPage = new AuthPage();
    private final UserApiClient userApi = new UserApiClient();

    public AuthSteps(TestContext context) {
        this.context = context;
    }

    @Дано("пользователь находится на главной странице")
    public void openMainPage() {
        mainPage.openPage();
    }

    @Дано("в системе уже существует зарегистрированный пользователь")
    public void createRegisteredUserViaApi() {
        User user = DataGenerator.generateUniqueUser();
        userApi.registerUser(user);
        context.setUser(user);
    }

    @Дано("пользователь зарегистрирован и авторизован в системе")
    public void registerAndLoginUser() {
        createRegisteredUserViaApi();
        mainPage.openPage()
                .openAuth()
                .login(context.getUser());
        mainPage.shouldBeAuthorized();
    }

    @Когда("пользователь регистрируется с уникальными данными")
    public void registerUniqueUser() {
        User user = DataGenerator.generateUniqueUser();
        context.setUser(user);
        mainPage.openAuth().register(user);
    }

    @Когда("пользователь пытается зарегистрироваться с теми же данными")
    public void registerExistingUser() {
        mainPage.openAuth().register(context.getUser());
    }

    @Когда("пользователь входит в систему со своими учетными данными")
    public void loginUser() {
        mainPage.openAuth().login(context.getUser());
    }

    @Тогда("пользователь успешно авторизован в системе")
    public void verifyAuthorized() {
        mainPage.shouldBeAuthorized();
    }

    @Тогда("отображается сообщение об ошибке регистрации")
    public void verifyRegistrationError() {
        authPage.shouldSeeErrorMessage();
    }
}