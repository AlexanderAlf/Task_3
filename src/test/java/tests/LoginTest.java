package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import pageobjects.MainPage;
import pageobjects.LoginPage;
import pageobjects.RegisterPage;
import pageobjects.ForgotPasswordPage;
import utils.UserData;

@DisplayName("Тесты входа в аккаунт")
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной странице")
    @Description("Проверка входа через основную кнопку на главной странице")
    public void testLoginFromMainPageButton() {
        UserData user = createTestUser();

        try {
            MainPage mainPage = new MainPage(driver);
            LoginPage loginPage = new LoginPage(driver);

            mainPage.open();
            mainPage.clickLoginButton();

            loginPage.login(user.getEmail(), user.getPassword());

            Assertions.assertTrue(mainPage.isOrderButtonVisible(),
                    "Кнопка 'Оформить заказ' должна отображаться");
            Assertions.assertEquals("Оформить заказ", mainPage.getOrderButtonText(),
                    "Текст кнопки должен быть 'Оформить заказ'");

        } finally {
            deleteTestUser();
        }
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет' на главной странице")
    @Description("Проверка входа через кнопку личного кабинета")
    public void testLoginFromProfileButton() {
        UserData user = createTestUser();

        try {
            MainPage mainPage = new MainPage(driver);
            LoginPage loginPage = new LoginPage(driver);

            mainPage.open();
            mainPage.clickProfileButton();

            loginPage.login(user.getEmail(), user.getPassword());

            Assertions.assertTrue(mainPage.isOrderButtonVisible(),
                    "Кнопка 'Оформить заказ' должна отображаться");

        } finally {
            deleteTestUser();
        }
    }

    @Test
    @DisplayName("Вход через кнопку 'Войти' в форме регистрации")
    @Description("Проверка входа через форму регистрации")
    public void testLoginFromRegistrationForm() {
        UserData user = createTestUser();

        try {
            MainPage mainPage = new MainPage(driver);
            LoginPage loginPage = new LoginPage(driver);
            RegisterPage registerPage = new RegisterPage(driver);

            mainPage.open();
            mainPage.clickLoginButton();
            loginPage.clickRegisterLink();

            registerPage.clickLoginLink();

            loginPage.login(user.getEmail(), user.getPassword());

            Assertions.assertTrue(mainPage.isOrderButtonVisible(),
                    "Кнопка 'Оформить заказ' должна отображаться");

        } finally {
            deleteTestUser();
        }
    }

    @Test
    @DisplayName("Вход через кнопку 'Войти' в форме восстановления пароля")
    @Description("Проверка входа через форму восстановления пароля")
    public void testLoginFromForgotPasswordForm() {
        UserData user = createTestUser();

        try {
            MainPage mainPage = new MainPage(driver);
            LoginPage loginPage = new LoginPage(driver);
            ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);

            mainPage.open();
            mainPage.clickLoginButton();
            loginPage.clickForgotPasswordLink();

            forgotPasswordPage.clickLoginLink();

            loginPage.login(user.getEmail(), user.getPassword());

            Assertions.assertTrue(mainPage.isOrderButtonVisible(),
                    "Кнопка 'Оформить заказ' должна отображаться");

        } finally {
            deleteTestUser();
        }
    }
}