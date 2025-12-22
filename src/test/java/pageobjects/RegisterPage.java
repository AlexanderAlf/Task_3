package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {

    private By nameField = By.xpath(".//label[text()='Имя']/following-sibling::input");
    private By emailField = By.xpath(".//label[text()='Email']/following-sibling::input");
    private By passwordField = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    private By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private By loginLink = By.xpath(".//a[text()='Войти']");
    private By passwordError = By.xpath(".//p[contains(@class, 'input__error') and contains(text(), 'Некорректный пароль')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить поле Имя")
    public void setName(String name) {
        sendKeys(nameField, name);
    }

    @Step("Заполнить поле Email")
    public void setEmail(String email) {
        sendKeys(emailField, email);
    }

    @Step("Заполнить поле Пароль")
    public void setPassword(String password) {
        sendKeys(passwordField, password);
    }

    @Step("Нажать кнопку 'Зарегистрироваться'")
    public void clickRegisterButton() {
        click(registerButton);
    }

    @Step("Нажать ссылку 'Войти'")
    public void clickLoginLink() {
        click(loginLink);
    }

    @Step("Проверить наличие ошибки пароля")
    public boolean isPasswordErrorVisible() {
        return isElementVisible(passwordError);
    }

    @Step("Получить текст ошибки пароля")
    public String getPasswordErrorText() {
        if (isPasswordErrorVisible()) {
            return getText(passwordError);
        }
        return "";
    }

    @Step("Выполнить регистрацию с указанным паролем")
    public void registerWithPassword(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
    }

    @Step("Проверить, активна ли кнопка регистрации")
    public boolean isRegisterButtonEnabled() {
        return driver.findElement(registerButton).isEnabled();
    }

    @Step("Очистить поле пароля")
    public void clearPasswordField() {
        driver.findElement(passwordField).clear();
    }

    @Step("Проверить, что остались на странице регистрации")
    public boolean isRegisterPageDisplayed() {
        return driver.getCurrentUrl().contains("/register") && isElementVisible(registerButton);
    }

    @Step("Ожидание появления ошибки пароля")
    public void waitForPasswordError() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError));
    }
}