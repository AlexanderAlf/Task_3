package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    // Локаторы
    private By loginButton = By.cssSelector("#root > div > main > section.BurgerConstructor_basket__29Cd7.mt-25 > div > button");
    private By profileButton = By.cssSelector("#root > div > header > nav > a");
    private By orderButton = By.cssSelector("#root > div > main > section.BurgerConstructor_basket__29Cd7.mt-25 > div > button");
    private By constructorHeader = By.cssSelector("#root > div > main > section.BurgerIngredients_ingredients__1N8v2 > h1");

    // Табы конструктора
    private By bunsTab = By.cssSelector("#root > div > main > section.BurgerIngredients_ingredients__1N8v2 > div:nth-child(2) > div:nth-child(1)");
    private By saucesTab = By.cssSelector("#root > div > main > section.BurgerIngredients_ingredients__1N8v2 > div:nth-child(2) > div:nth-child(2)");
    private By fillingsTab = By.cssSelector("#root > div > main > section.BurgerIngredients_ingredients__1N8v2 > div:nth-child(2) > div:nth-child(3)");

    private By activeTab = By.cssSelector("#root > div > main > section.BurgerIngredients_ingredients__1N8v2 > div:nth-child(2) > div.tab_tab__1SPyG.tab_tab_type_current__2BEPc.pt-4.pr-10.pb-4.pl-10.noselect");
    private By ingredientsContainer = By.cssSelector("#root > div > main > section.BurgerIngredients_ingredients__1N8v2 > div.BurgerIngredients_ingredients__menuContainer__Xu3Mo");

    // Элементы для скролла
    private By bunsSection = By.xpath("//h2[text()='Булки']");
    private By saucesSection = By.xpath("//h2[text()='Соусы']");
    private By fillingsSection = By.xpath("//h2[text()='Начинки']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get("https://stellarburgers.education-services.ru/");
        waitForElementVisible(constructorHeader);
    }

    @Step("Нажать кнопку 'Войти в аккаунт'")
    public void clickLoginButton() {
        click(loginButton);
    }

    @Step("Нажать кнопку 'Личный кабинет'")
    public void clickProfileButton() {
        click(profileButton);
    }

    @Step("Проверить видимость кнопки 'Оформить заказ'")
    public boolean isOrderButtonVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить текст кнопки 'Оформить заказ'")
    public String getOrderButtonText() {
        WebElement button = waitForElementVisible(orderButton);
        return button.getText();
    }

    @Step("Нажать таб 'Булки'")
    public void clickBunsTab() {
        click(bunsTab);
        waitForTabToBeActive("Булки");
    }

    @Step("Нажать таб 'Соусы'")
    public void clickSaucesTab() {
        click(saucesTab);
        waitForTabToBeActive("Соусы");
    }

    @Step("Нажать таб 'Начинки'")
    public void clickFillingsTab() {
        click(fillingsTab);
        waitForTabToBeActive("Начинки");
    }

    @Step("Ожидание активации таба {tabName}")
    private void waitForTabToBeActive(String tabName) {
        wait.until(driver -> {
            WebElement active = driver.findElement(activeTab);
            return active.getText().contains(tabName);
        });
    }

    @Step("Проверить, активен ли таб 'Соусы'")
    public boolean isSaucesTabActive() {
        try {
            WebElement active = driver.findElement(activeTab);
            return active.getText().contains("Соусы");
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, активен ли таб 'Булки'")
    public boolean isBunsTabActive() {
        try {
            WebElement active = driver.findElement(activeTab);
            return active.getText().contains("Булки");
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, активен ли таб 'Начинки'")
    public boolean isFillingsTabActive() {
        try {
            WebElement active = driver.findElement(activeTab);
            return active.getText().contains("Начинки");
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Получить класс активного таба")
    public String getActiveTabClass() {
        return waitForElementVisible(activeTab).getAttribute("class");
    }

    @Step("Получить вертикальную позицию скроллера")
    public double getScrollPosition() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement container = driver.findElement(ingredientsContainer);
            Object result = js.executeScript("return arguments[0].scrollTop;", container);

            // Обрабатываем разные типы возвращаемых значений
            if (result instanceof Long) {
                return ((Long) result).doubleValue();
            } else if (result instanceof Integer) {
                return ((Integer) result).doubleValue();
            } else if (result instanceof Double) {
                return (Double) result;
            } else if (result instanceof String) {
                return Double.parseDouble((String) result);
            } else {
                return 0.0;
            }
        } catch (Exception e) {
            System.err.println("Ошибка при получении позиции скроллера: " + e.getMessage());
            return 0.0;
        }
    }

    @Step("Получить вертикальную позицию секции 'Булки'")
    public double getBunsSectionPosition() {
        return getElementPosition(bunsSection);
    }

    @Step("Получить вертикальную позицию секции 'Соусы'")
    public double getSaucesSectionPosition() {
        return getElementPosition(saucesSection);
    }

    @Step("Получить вертикальную позицию секции 'Начинки'")
    public double getFillingsSectionPosition() {
        return getElementPosition(fillingsSection);
    }

    @Step("Получить позицию элемента")
    private double getElementPosition(By locator) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(locator);
            Object result = js.executeScript(
                    "return arguments[0].getBoundingClientRect().top + window.pageYOffset;",
                    element
            );

            if (result instanceof Long) {
                return ((Long) result).doubleValue();
            } else if (result instanceof Integer) {
                return ((Integer) result).doubleValue();
            } else if (result instanceof Double) {
                return (Double) result;
            } else if (result instanceof String) {
                return Double.parseDouble((String) result);
            } else {
                return 0.0;
            }
        } catch (Exception e) {
            System.err.println("Ошибка при получении позиции элемента: " + e.getMessage());
            return 0.0;
        }
    }

    @Step("Прокрутить к секции 'Соусы'")
    public void scrollToSaucesSection() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement sauces = driver.findElement(saucesSection);
        js.executeScript("arguments[0].scrollIntoView(true);", sauces);
    }

    @Step("Прокрутить к секции 'Начинки'")
    public void scrollToFillingsSection() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement fillings = driver.findElement(fillingsSection);
        js.executeScript("arguments[0].scrollIntoView(true);", fillings);
    }

    @Step("Прокрутить к секции 'Булки'")
    public void scrollToBunsSection() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement buns = driver.findElement(bunsSection);
        js.executeScript("arguments[0].scrollIntoView(true);", buns);
    }

    @Step("Проверить, что секция 'Соусы' находится в видимой области")
    public boolean isSaucesSectionInView() {
        return isElementInView(saucesSection);
    }

    @Step("Проверить, что секция 'Начинки' находится в видимой области")
    public boolean isFillingsSectionInView() {
        return isElementInView(fillingsSection);
    }

    @Step("Проверить, что секция 'Булки' находится в видимой области")
    public boolean isBunsSectionInView() {
        return isElementInView(bunsSection);
    }

    @Step("Проверить, находится ли элемент в видимой области")
    private boolean isElementInView(By locator) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(locator);

            return (Boolean) js.executeScript(
                    "var rect = arguments[0].getBoundingClientRect();" +
                            "return (" +
                            "  rect.top >= 0 && " +
                            "  rect.left >= 0 && " +
                            "  rect.bottom <= (window.innerHeight || document.documentElement.clientHeight) && " +
                            "  rect.right <= (window.innerWidth || document.documentElement.clientWidth)" +
                            ");",
                    element
            );
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Подождать, пока не появится элемент с текстом 'Соберите бургер'")
    public void waitForConstructorHeader() {
        waitForElementVisible(constructorHeader);
    }

    @Step("Проверить, отображается ли заголовок конструктора")
    public boolean isConstructorHeaderVisible() {
        return isElementVisible(constructorHeader);
    }

    @Step("Получить текст заголовка конструктора")
    public String getConstructorHeaderText() {
        return getText(constructorHeader);
    }

    @Step("Нажать на кнопку 'Оформить заказ'")
    public void clickOrderButton() {
        click(orderButton);
    }

    @Step("Проверить, доступна ли кнопка 'Оформить заказ' для нажатия")
    public boolean isOrderButtonEnabled() {
        return driver.findElement(orderButton).isEnabled();
    }

    @Step("Проверить, видна ли кнопка 'Личный кабинет'")
    public boolean isProfileButtonVisible() {
        return isElementVisible(profileButton);
    }

    @Step("Проверить, видна ли кнопка 'Войти в аккаунт'")
    public boolean isLoginButtonVisible() {
        return isElementVisible(loginButton);
    }

    @Step("Получить URL текущей страницы")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Обновить страницу")
    public void refresh() {
        driver.navigate().refresh();
        waitForConstructorHeader();
    }

    @Step("Перейти на главную страницу")
    public void goToHomePage() {
        driver.get("https://stellarburgers.education-services.ru/");
        waitForConstructorHeader();
    }

    @Step("Проверить, что таб стал активным (визуально)")
    public boolean isTabVisuallyActive(By tabLocator) {
        try {
            WebElement tab = driver.findElement(tabLocator);
            String classes = tab.getAttribute("class");
            return classes != null && classes.contains("tab_tab_type_current__2BEPc");
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что таб 'Соусы' стал активным")
    public boolean isSaucesTabVisuallyActive() {
        return isTabVisuallyActive(saucesTab);
    }

    @Step("Проверить, что таб 'Булки' стал активным")
    public boolean isBunsTabVisuallyActive() {
        return isTabVisuallyActive(bunsTab);
    }

    @Step("Проверить, что таб 'Начинки' стал активным")
    public boolean isFillingsTabVisuallyActive() {
        return isTabVisuallyActive(fillingsTab);
    }
}