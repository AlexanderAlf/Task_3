package utils;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static config.TestConfig.API_URL;
import static config.TestConfig.REGISTER_ENDPOINT;
import static config.TestConfig.LOGIN_ENDPOINT;
import static config.TestConfig.USER_ENDPOINT;
import static config.TestConfig.LOGOUT_ENDPOINT;

public class UserAPI {

    @Step("Создание пользователя через API")
    public static UserData createUser(String email, String password, String name) {
        String requestBody = String.format(
                "{\"email\": \"%s\", \"password\": \"%s\", \"name\": \"%s\"}",
                email, password, name
        );

        Response response = given()
                .header("Content-type", "application/json")
                .body(requestBody)
                .when()
                .post(API_URL + REGISTER_ENDPOINT);

        System.out.println("Register response code: " + response.statusCode());
        System.out.println("Register response body: " + response.body().asString());

        if (response.statusCode() == 200) {
            // Извлекаем данные из ответа вручную
            String accessToken = response.path("accessToken");
            String refreshToken = response.path("refreshToken");
            String userEmail = response.path("user.email");
            String userName = response.path("user.name");

            UserData createdUser = new UserData();
            createdUser.setEmail(userEmail != null ? userEmail : email);
            createdUser.setPassword(password);
            createdUser.setName(userName != null ? userName : name);
            createdUser.setAccessToken(accessToken);
            createdUser.setRefreshToken(refreshToken);

            return createdUser;
        }
        return null;
    }

    @Step("Удаление пользователя через API")
    public static boolean deleteUser(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) {
            System.err.println("Access token is null or empty");
            return false;
        }

        try {
            Response response = given()
                    .header("Authorization", accessToken)
                    .when()
                    .delete(API_URL + USER_ENDPOINT);

            System.out.println("Delete response code: " + response.statusCode());
            System.out.println("Delete response body: " + response.body().asString());

            return response.statusCode() == 202;
        } catch (Exception e) {
            System.err.println("Ошибка при удалении пользователя: " + e.getMessage());
            return false;
        }
    }

    @Step("Авторизация пользователя через API")
    public static UserData login(String email, String password) {
        String requestBody = String.format(
                "{\"email\": \"%s\", \"password\": \"%s\"}",
                email, password
        );

        Response response = given()
                .header("Content-type", "application/json")
                .body(requestBody)
                .when()
                .post(API_URL + LOGIN_ENDPOINT);

        System.out.println("Login response code: " + response.statusCode());
        System.out.println("Login response body: " + response.body().asString());

        if (response.statusCode() == 200) {
            String accessToken = response.path("accessToken");
            String refreshToken = response.path("refreshToken");
            String userEmail = response.path("user.email");
            String userName = response.path("user.name");

            UserData userData = new UserData();
            userData.setEmail(userEmail != null ? userEmail : email);
            userData.setPassword(password);
            userData.setName(userName != null ? userName : "User");
            userData.setAccessToken(accessToken);
            userData.setRefreshToken(refreshToken);

            return userData;
        }
        return null;
    }

    @Step("Выход пользователя через API")
    public static boolean logout(String refreshToken) {
        if (refreshToken == null || refreshToken.isEmpty()) {
            System.err.println("Refresh token is null or empty");
            return false;
        }

        String body = String.format("{\"token\": \"%s\"}", refreshToken);

        Response response = given()
                .header("Content-type", "application/json")
                .body(body)
                .when()
                .post(API_URL + LOGOUT_ENDPOINT);

        System.out.println("Logout response code: " + response.statusCode());
        System.out.println("Logout response body: " + response.body().asString());

        return response.statusCode() == 200;
    }
}