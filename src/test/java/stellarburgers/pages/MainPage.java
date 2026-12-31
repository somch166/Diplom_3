package stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    public static final String URL = "https://qa-stellarburgers.education-services.ru/";

    private final By loginAccountButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountLink = By.xpath("//p[text()='Личный Кабинет']");
    private final By bunsTab = By.xpath("//span[text()='Булки']");
    private final By saucesTab = By.xpath("//span[text()='Соусы']");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']");
    private final By activeTab = By.xpath("//div[contains(@class,'tab_tab_type_current')]");
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(URL);
    }

    @Step("Нажать кнопку «Войти в аккаунт»")
    public void clickLoginAccountButton() {
        click(loginAccountButton);
    }

    @Step("Нажать «Личный Кабинет»")
    public void clickPersonalAccountLink() {
        click(personalAccountLink);
    }

    @Step("Перейти к разделу «Булки»")
    public void clickBunsTab() {
        click(bunsTab);
    }

    @Step("Перейти к разделу «Соусы»")
    public void clickSaucesTab() {
        click(saucesTab);
    }

    @Step("Перейти к разделу «Начинки»")
    public void clickFillingsTab() {
        click(fillingsTab);
    }

    @Step("Проверить видимость кнопки «Оформить заказ»")
    public boolean isOrderButtonVisible() {
        return isVisible(orderButton);
    }

    @Step("Дождаться активной вкладки: {text}")
    public void waitActiveTabText(String text) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, text));
    }

    @Step("Проверить, что активная вкладка содержит текст: {text}")
    public boolean isActiveTabText(String text) {
        try {
            waitActiveTabText(text);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}