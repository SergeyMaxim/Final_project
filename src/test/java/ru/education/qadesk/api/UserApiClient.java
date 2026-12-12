package ru.education.qadesk.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import ru.education.qadesk.models.User;

import java.util.Map;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class UserApiClient {
    private static final String BASE_URI = "https://qa-desk.education-services.ru";
    private static final String REGISTER_ENDPOINT = "/api/signup";

    public void registerUser(User user) {
        RestAssured.given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(Map.of(
                        "email", user.getEmail(),
                        "password", user.getPassword(),
                        "submitPassword", user.getPassword()
                ))
                .when()
                .post(REGISTER_ENDPOINT)
                .then()
                .statusCode(anyOf(is(200), is(201)));
    }
}