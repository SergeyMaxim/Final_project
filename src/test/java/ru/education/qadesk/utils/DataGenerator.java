package ru.education.qadesk.utils;

import com.github.javafaker.Faker;
import ru.education.qadesk.models.Ad;
import ru.education.qadesk.models.User;

import java.util.Locale;
import java.util.UUID;

public class DataGenerator {
    private static final Faker faker = new Faker(new Locale("ru"));

    public static User generateUniqueUser() {
        String uniquePart = UUID.randomUUID().toString().substring(0, 8);
        return new User("qa_" + uniquePart + "@example.com", "Pass" + uniquePart + "!");
    }

    public static Ad generateAd(String category) {
        return new Ad(
                "Товар " + faker.commerce().productName(),
                faker.lorem().sentence(10),
                category,
                String.valueOf(faker.number().numberBetween(500, 50000)),
                "Москва"
        );
    }
}