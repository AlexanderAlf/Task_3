package tests;

import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;
import utils.UserAPI;
import utils.UserData;

public abstract class BaseTest {
    protected WebDriver driver;
    protected UserData testUser;
    protected String browser;

    @BeforeEach
    @Step("Инициализация теста")
    public void setUp() {
        browser = System.getProperty("browser", "chrome");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        driver = DriverFactory.createDriver(browser, headless);
    }

    @Step("Создание тестового пользователя через API")
    protected UserData createTestUser() {
        String email = UserData.generateUniqueEmail();
        String password = "password123";
        String name = "Test User";

        testUser = UserAPI.createUser(email, password, name);
        if (testUser == null) {
            testUser = new UserData(email, password, name);
            System.out.println("Создан локальный пользователь для UI тестов: " + email);
        }
        return testUser;
    }

    @Step("Удаление тестового пользователя через API")
    protected void deleteTestUser() {
        if (testUser != null && testUser.getAccessToken() != null && !testUser.getAccessToken().isEmpty()) {
            try {
                boolean deleted = UserAPI.deleteUser(testUser.getAccessToken());
                if (deleted) {
                    System.out.println("Пользователь удален через API");
                }
            } catch (Exception e) {
                System.err.println("Ошибка при удалении пользователя: " + e.getMessage());
            }
        }
    }

    @AfterEach
    @Step("Завершение теста")
    public void tearDown() {
        if (testUser != null) {
            deleteTestUser();
        }

        if (driver != null) {
            driver.quit();
        }
    }
}