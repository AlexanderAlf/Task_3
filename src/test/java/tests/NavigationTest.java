package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import pageobjects.MainPage;
import pageobjects.LoginPage;
import pageobjects.ProfilePage;
import utils.UserData;

@DisplayName("Тесты навигации")
public class NavigationTest extends BaseTest {

    @Test
    @DisplayName("Переход в личный кабинет")
    @Description("Проверка перехода в личный кабинет после авторизации")
    public void testNavigateToProfile() {
        UserData user = createTestUser();

        try {
            MainPage mainPage = new MainPage(driver);
            LoginPage loginPage = new LoginPage(driver);
            ProfilePage profilePage = new ProfilePage(driver);

            mainPage.open();
            mainPage.clickProfileButton();
            loginPage.login(user.getEmail(), user.getPassword());

            mainPage.clickProfileButton();

            Assertions.assertTrue(profilePage.isProfileTabActive(),
                    "Вкладка 'Профиль' должна быть активной");
            Assertions.assertTrue(profilePage.isOrderHistoryLinkEnabled(),
                    "Кнопка 'История заказов' должна быть доступна для нажатия");

        } finally {
            deleteTestUser();
        }
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    @Description("Проверка перехода из личного кабинета обратно в конструктор")
    public void testNavigateFromProfileToConstructor() {
        UserData user = createTestUser();

        try {
            MainPage mainPage = new MainPage(driver);
            LoginPage loginPage = new LoginPage(driver);
            ProfilePage profilePage = new ProfilePage(driver);

            mainPage.open();
            mainPage.clickProfileButton();
            loginPage.login(user.getEmail(), user.getPassword());
            mainPage.clickProfileButton();

            Assertions.assertTrue(profilePage.isProfileTabActive(),
                    "Должны быть в личном кабинете");

            profilePage.clickConstructorLink();

            Assertions.assertTrue(mainPage.isConstructorHeaderVisible(),
                    "Должен отображаться элемент 'Соберите бургер'");
            Assertions.assertEquals("Соберите бургер", mainPage.getConstructorHeaderText(),
                    "Текст элемента должен быть 'Соберите бургер'");

        } finally {
            deleteTestUser();
        }
    }

    @Test
    @DisplayName("Выход из аккаунта")
    @Description("Проверка выхода из аккаунта через личный кабинет")
    public void testLogout() {
        UserData user = createTestUser();

        try {
            MainPage mainPage = new MainPage(driver);
            LoginPage loginPage = new LoginPage(driver);
            ProfilePage profilePage = new ProfilePage(driver);

            mainPage.open();
            mainPage.clickProfileButton();
            loginPage.login(user.getEmail(), user.getPassword());
            mainPage.clickProfileButton();

            Assertions.assertTrue(profilePage.isProfileTabActive(),
                    "Должны быть в личном кабинете");

            profilePage.clickLogoutButton();

            LoginPage loginPageAfterLogout = new LoginPage(driver);

            Assertions.assertTrue(loginPageAfterLogout.isRegisterLinkVisible(),
                    "Кнопка 'Зарегистрироваться' должна отображаться");
            Assertions.assertTrue(loginPageAfterLogout.isForgotPasswordLinkVisible(),
                    "Кнопка 'Восстановить пароль' должна отображаться");

        } finally {
            deleteTestUser();
        }
    }
}