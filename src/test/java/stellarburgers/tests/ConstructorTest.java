package stellarburgers.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.Test;
import stellarburgers.pages.MainPage;

import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers UI")
@Feature("Конструктор")
public class ConstructorTest extends BaseUiTest {

    @Test
    @Story("Переход к разделу «Булки»")
    public void switchToBuns() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickSaucesTab();
        mainPage.waitActiveTabText("Соусы");
        mainPage.clickBunsTab();
        mainPage.waitActiveTabText("Булки");
        assertTrue(mainPage.isActiveTabText("Булки"));
    }

    @Test
    @Story("Переход к разделу «Соусы»")
    public void switchToSauces() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickSaucesTab();
        mainPage.waitActiveTabText("Соусы");
        assertTrue(mainPage.isActiveTabText("Соусы"));
    }

    @Test
    @Story("Переход к разделу «Начинки»")
    public void switchToFillings() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickFillingsTab();
        mainPage.waitActiveTabText("Начинки");
        assertTrue(mainPage.isActiveTabText("Начинки"));
    }
}