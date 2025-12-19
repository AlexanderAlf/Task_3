package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {

    private By constructorLink = By.cssSelector("#root > div > header > nav > ul > li:nth-child(1) > a");
    private By orderHistoryLink = By.cssSelector("#root > div > main > div > nav > ul > li:nth-child(2) > a");
    private By logoutButton = By.cssSelector("#root > div > main > div > nav > ul > li:nth-child(3) > button");
    private By profileTitle = By.xpath("//a[contains(@class, 'Account_link_active')]");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать ссылку 'Конструктор'")
    public void clickConstructorLink() {
        click(constructorLink);
    }

    @Step("Нажать кнопку 'История заказов'")
    public void clickOrderHistoryLink() {
        click(orderHistoryLink);
    }

    @Step("Нажать кнопку 'Выход'")
    public void clickLogoutButton() {
        click(logoutButton);
    }

    @Step("Проверить активность вкладки 'Профиль'")
    public boolean isProfileTabActive() {
        return isElementVisible(profileTitle);
    }

    @Step("Проверить доступность кнопки 'История заказов'")
    public boolean isOrderHistoryLinkEnabled() {
        return waitForElementClickable(orderHistoryLink).isEnabled();
    }
}