package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import pageobjects.MainPage;

@DisplayName("Тесты конструктора бургеров")
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Таб 'Соусы' - проверка активности и скролла")
    @Description("Нажать на таб 'Соусы'. Проверить, что неактивный таб стал активным и положение скроллера изменилось")
    public void testSaucesTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();

        double initialScrollPosition = mainPage.getScrollPosition();
        System.out.println("Начальная позиция скролла: " + initialScrollPosition);

        mainPage.clickSaucesTab();

        Assertions.assertTrue(mainPage.isSaucesTabVisuallyActive(),
                "Таб 'Соусы' должен стать активным");

        double afterScrollPosition = mainPage.getScrollPosition();
        System.out.println("Позиция скролла после клика: " + afterScrollPosition);

        Assertions.assertNotEquals(initialScrollPosition, afterScrollPosition, 5.0,
                "Положение скроллера должно измениться при клике на таб 'Соусы'");
    }

    @Test
    @DisplayName("Таб 'Начинки' - проверка активности и скролла")
    @Description("Нажать на таб 'Начинки'. Проверить, что неактивный таб стал активным и положение скроллера изменилось")
    public void testFillingsTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();

        double initialScrollPosition = mainPage.getScrollPosition();
        System.out.println("Начальная позиция скролла: " + initialScrollPosition);

        mainPage.clickFillingsTab();

        Assertions.assertTrue(mainPage.isFillingsTabVisuallyActive(),
                "Таб 'Начинки' должен стать активным");

        double afterScrollPosition = mainPage.getScrollPosition();
        System.out.println("Позиция скролла после клика: " + afterScrollPosition);

        Assertions.assertNotEquals(initialScrollPosition, afterScrollPosition, 5.0,
                "Положение скроллера должно измениться при клике на таб 'Начинки'");
    }

    @Test
    @DisplayName("Таб 'Булки' - проверка активности и скролла")
    @Description("Нажать на таб 'Булки'. Проверить, что неактивный таб стал активным и положение скроллера изменилось")
    public void testBunsTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();

        Assertions.assertTrue(mainPage.isBunsTabVisuallyActive(),
                "По умолчанию должен быть активен таб 'Булки'");

        mainPage.clickSaucesTab();

        Assertions.assertTrue(mainPage.isSaucesTabVisuallyActive(),
                "После клика должен быть активен таб 'Соусы'");

        double scrollAfterSauces = mainPage.getScrollPosition();
        System.out.println("Позиция скролла после перехода на соусы: " + scrollAfterSauces);

        mainPage.clickBunsTab();

        Assertions.assertTrue(mainPage.isBunsTabVisuallyActive(),
                "Таб 'Булки' должен стать активным");

        double scrollAfterBuns = mainPage.getScrollPosition();
        System.out.println("Позиция скролла после возврата на булки: " + scrollAfterBuns);

        Assertions.assertNotEquals(scrollAfterSauces, scrollAfterBuns, 5.0,
                "Положение скроллера должно измениться при клике на таб 'Булки'");
    }

    @Test
    @DisplayName("Проверка скролла при клике на табы")
    @Description("Проверка, что при клике на разные табы скролл действительно меняется")
    public void testTabScrolling() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();

        double[] scrollPositions = new double[4];

        scrollPositions[0] = mainPage.getScrollPosition();
        Assertions.assertTrue(mainPage.isBunsTabVisuallyActive(),
                "Начальное состояние: активны булки");

        mainPage.clickSaucesTab();
        scrollPositions[1] = mainPage.getScrollPosition();
        Assertions.assertTrue(mainPage.isSaucesTabVisuallyActive(),
                "После первого клика: активны соусы");

        mainPage.clickFillingsTab();
        scrollPositions[2] = mainPage.getScrollPosition();
        Assertions.assertTrue(mainPage.isFillingsTabVisuallyActive(),
                "После второго клика: активны начинки");

        mainPage.clickBunsTab();
        scrollPositions[3] = mainPage.getScrollPosition();
        Assertions.assertTrue(mainPage.isBunsTabVisuallyActive(),
                "После третьего клика: активны булки");

        double minDifference = 10.0;

        for (int i = 1; i < scrollPositions.length; i++) {
            double difference = Math.abs(scrollPositions[i] - scrollPositions[i-1]);
            System.out.println("Разница в скролле между позицией " + (i-1) + " и " + i + ": " + difference);
            Assertions.assertTrue(difference >= minDifference || difference <= -minDifference,
                    "Скролл должен изменяться при переходе между табами. Разница: " + difference);
        }
    }
}