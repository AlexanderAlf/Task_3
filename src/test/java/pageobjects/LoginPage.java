package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By emailField = By.xpath(".//input[@type='text']");
    private By passwordField = By.xpath(".//input[@type='password']");
    private By loginButton = By.xpath(".//button[text()='Войти']");
    private By registerLink = By.xpath(".//a[text()='Зарегистрироваться']");
    private By forgotPasswordLink = By.xpath(".//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить поле Email")
    public void setEmail(String email) {
        sendKeys(emailField, email);
    }

    @Step("Заполнить поле Пароль")
    public void setPassword(String password) {
        sendKeys(passwordField, password);
    }

    @Step("Нажать кнопку 'Войти'")
    public void clickLoginButton() {
        click(loginButton);
    }

    @Step("Нажать ссылку 'Зарегистрироваться'")
    public void clickRegisterLink() {
        click(registerLink);
    }

    @Step("Нажать ссылку 'Восстановить пароль'")
    public void clickForgotPasswordLink() {
        click(forgotPasswordLink);
    }

    @Step("Выполнить вход")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    @Step("Проверить видимость кнопки 'Зарегистрироваться'")
    public boolean isRegisterLinkVisible() {
        return isElementVisible(registerLink);
    }

    @Step("Проверить видимость кнопки 'Восстановить пароль'")
    public boolean isForgotPasswordLinkVisible() {
        return isElementVisible(forgotPasswordLink);
    }

    @Step("Проверить доступность кнопки 'Войти'")
    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }
}