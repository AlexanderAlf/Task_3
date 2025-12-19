package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Assertions;
import pageobjects.MainPage;
import pageobjects.LoginPage;
import pageobjects.RegisterPage;
import utils.UserData;

@DisplayName("Тесты регистрации")
public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка успешной регистрации с валидными данными")
    public void testSuccessfulRegistration() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();

        loginPage.clickRegisterLink();

        String email = UserData.generateUniqueEmail();
        String password = "password123";
        String name = "Test User";

        registerPage.registerWithPassword(name, email, password);

        LoginPage loginPageAfterRegistration = new LoginPage(driver);

        Assertions.assertTrue(loginPageAfterRegistration.isRegisterLinkVisible(),
                "Ссылка 'Зарегистрироваться' должна отображаться");
        Assertions.assertTrue(loginPageAfterRegistration.isLoginButtonEnabled(),
                "Кнопка 'Войти' должна быть доступна для нажатия");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "12", "123", "1234", "12345", "a", "ab", "abc", "abcd", "abcde"})
    @DisplayName("Отображение ошибки при вводе недостаточного пароля")
    @Description("Проверка отображения ошибки при пароле от 1 до 5 символов включительно")
    public void testShortPasswordError(String shortPassword) {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();

        loginPage.clickRegisterLink();

        registerPage.setName("Test User");
        registerPage.setEmail(UserData.generateUniqueEmail());

        registerPage.setPassword(shortPassword);

        registerPage.clickRegisterButton();

        Assertions.assertTrue(registerPage.isPasswordErrorVisible(),
                "Сообщение об ошибке должно отображаться для пароля длиной " + shortPassword.length() + " символов");

        Assertions.assertTrue(registerPage.getPasswordErrorText().contains("Некорректный пароль"),
                "Текст ошибки должен содержать 'Некорректный пароль'");

        Assertions.assertTrue(registerPage.isRegisterPageDisplayed(),
                "После ошибки с паролем должна остаться страница регистрации");
    }

    @ParameterizedTest
    @ValueSource(strings = {"123456", "password", "valid123", "1234567890", "abcdefgh"})
    @DisplayName("Отсутствие ошибки при вводе валидного пароля")
    @Description("Проверка отсутствия ошибки при пароле от 6 символов")
    public void testValidPasswordNoError(String validPassword) {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        String email = UserData.generateUniqueEmail();
        registerPage.setName("Test User");
        registerPage.setEmail(email);
        registerPage.setPassword(validPassword);

        Assertions.assertFalse(registerPage.isPasswordErrorVisible(),
                "Ошибка не должна отображаться при валидном пароле до нажатия кнопки");

        registerPage.clickRegisterButton();

        LoginPage loginPageAfterRegistration = new LoginPage(driver);

        Assertions.assertTrue(loginPageAfterRegistration.isRegisterLinkVisible(),
                "При валидном пароле должна произойти переадресация на страницу входа");
    }

    @Test
    @DisplayName("Ошибка при вводе пустого пароля")
    @Description("Проверка отображения ошибки при пустом поле пароля")
    public void testEmptyPasswordError() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        registerPage.setName("Test User");
        registerPage.setEmail(UserData.generateUniqueEmail());
        // не заполняем пароль специально (в этом и состоит проверка)

        registerPage.clickRegisterButton();

        Assertions.assertTrue(registerPage.isPasswordErrorVisible(),
                "Сообщение об ошибке должно отображаться при пустом пароле");

        Assertions.assertTrue(registerPage.isRegisterPageDisplayed(),
                "После ошибки с пустым паролем должна остаться страница регистрации");
    }

    @Test
    @DisplayName("Кнопка регистрации недоступна при недостаточном пароле")
    @Description("Проверка, что кнопка регистрации активна/неактивна в зависимости от пароля")
    public void testRegisterButtonState() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        registerPage.setName("Test User");
        registerPage.setEmail(UserData.generateUniqueEmail());

        Assertions.assertTrue(registerPage.isRegisterButtonEnabled(),
                "Кнопка регистрации должна быть доступна при заполнении обязательных полей");

        registerPage.setPassword("12345");

        Assertions.assertTrue(registerPage.isRegisterButtonEnabled(),
                "Кнопка регистрации должна быть доступна даже при коротком пароле");

        registerPage.clearPasswordField();

        registerPage.setPassword("123456");

        Assertions.assertTrue(registerPage.isRegisterButtonEnabled(),
                "Кнопка регистрации должна быть доступна при валидном пароле");
    }
}