package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.time.Duration;
import static config.TestConfig.DEFAULT_TIMEOUT;

public class DriverFactory {

    public static WebDriver createDriver(String browser, boolean headless) {
        WebDriver driver;

        // можно закомментить следующую строку, если нужно тестировать в headless (вариант для CI/CD)
        headless = false;

        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("--headless");
                }
                driver = new FirefoxDriver(firefoxOptions);
                break;
            case "yandex":
                System.setProperty("webdriver.chrome.driver", "C:\\Users\\A\\AppData\\Local\\Yandex\\yandexdriver.exe");
                ChromeOptions yandexOptions = new ChromeOptions();
                yandexOptions.setBinary("C:\\Users\\A\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
                if (headless) {
                    yandexOptions.addArguments("--headless");
                }
                yandexOptions.addArguments("--no-sandbox");
                yandexOptions.addArguments("--disable-dev-shm-usage");
                yandexOptions.addArguments("--start-maximized");
                driver = new ChromeDriver(yandexOptions);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless");
                }
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                chromeOptions.addArguments("--start-maximized");
                driver = new ChromeDriver(chromeOptions);
                break;
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(DEFAULT_TIMEOUT));
        if (!headless) {
            driver.manage().window().maximize();
        }

        return driver;
    }

    // Перегрузка метода для обратной совместимости
    public static WebDriver createDriver(String browser) {
        return createDriver(browser, false); // По умолчанию видимый браузер
    }
}