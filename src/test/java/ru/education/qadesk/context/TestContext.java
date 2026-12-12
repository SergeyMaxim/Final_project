package ru.education.qadesk.context;

import ru.education.qadesk.models.Ad;
import ru.education.qadesk.models.User;

public class TestContext {
    private User user;
    private Ad ad;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Ad getAd() {
        return ad;
    }

    public void setAd(Ad ad) {
        this.ad = ad;
    }
}