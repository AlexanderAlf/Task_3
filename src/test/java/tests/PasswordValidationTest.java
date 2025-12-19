package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import pageobjects.MainPage;
import pageobjects.LoginPage;
import pageobjects.RegisterPage;
import utils.UserData;

@DisplayName("Тесты проверки пароля при регистрации")
public class PasswordValidationTest extends BaseTest {

    @Test
    @DisplayName("Отображение ошибки при вводе недостаточного пароля - полный сценарий")
    @Description("Проверка полного сценария: переход на регистрацию, заполнение пароля 1-5 символов, нажатие кнопки, проверка ошибки")
    public void testPasswordErrorScenario() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.open();
        Assertions.assertTrue(mainPage.isLoginButtonVisible(), "Кнопка 'Войти в аккаунт' должна быть видна");
        mainPage.clickLoginButton();

        Assertions.assertTrue(loginPage.isLoginButtonEnabled(), "Должны быть на странице входа");

        loginPage.clickRegisterLink();

        Assertions.assertTrue(registerPage.isRegisterPageDisplayed(), "Должны быть на странице регистрации");

        String shortPassword = "123";

        registerPage.setName("Test User");
        registerPage.setEmail(UserData.generateUniqueEmail());
        registerPage.setPassword(shortPassword);

        registerPage.clickRegisterButton();

        try {
            Thread.sleep(1000); // Краткая пауза для стабильности теста
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assertions.assertTrue(registerPage.isPasswordErrorVisible(),
                "Сообщение 'Некорректный пароль' должно отображаться под полем 'Пароль'");

        String errorText = registerPage.getPasswordErrorText();
        Assertions.assertTrue(errorText.contains("Некорректный пароль"),
                "Текст ошибки должен содержать 'Некорректный пароль'. Фактический текст: " + errorText);

        Assertions.assertTrue(registerPage.isRegisterPageDisplayed(),
                "После ошибки с паролем пользователь должен остаться на странице регистрации");

    }

    @Test
    @DisplayName("Проверка разных длин коротких паролей")
    @Description("Проверка ошибки для паролей длиной 1, 2, 3, 4, 5 символов")
    public void testVariousShortPasswords() {
        String[] shortPasswords = {"1", "12", "123", "1234", "12345", "a", "ab", "abc", "abcd", "abcde"};

        for (String password : shortPasswords) {
            tearDown();
            setUp();

            MainPage mainPage = new MainPage(driver);
            LoginPage loginPage = new LoginPage(driver);
            RegisterPage registerPage = new RegisterPage(driver);

            mainPage.open();
            mainPage.clickLoginButton();
            loginPage.clickRegisterLink();

            registerPage.setName("Test User");
            registerPage.setEmail(UserData.generateUniqueEmail());
            registerPage.setPassword(password);

            registerPage.clickRegisterButton();

            Assertions.assertTrue(registerPage.isPasswordErrorVisible(),
                    "Ошибка должна отображаться для пароля длиной " + password.length() + " символов: '" + password + "'");

            Assertions.assertTrue(registerPage.getPasswordErrorText().contains("Некорректный пароль"),
                    "Текст ошибки должен содержать 'Некорректный пароль'");
        }
    }
}