package stellarburgers.pages;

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

    public void open() {
        driver.get(URL);
    }

    public void clickLoginAccountButton() {
        click(loginAccountButton);
    }

    public void clickPersonalAccountLink() {
        click(personalAccountLink);
    }

    public void clickBunsTab() {
        click(bunsTab);
    }

    public void clickSaucesTab() {
        click(saucesTab);
    }

    public void clickFillingsTab() {
        click(fillingsTab);
    }

    public boolean isOrderButtonVisible() {
        return isVisible(orderButton);
    }

    public String getActiveTabText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab)).getText().trim();
    }

    public void waitActiveTabText(String text) {
        wait.until(ExpectedConditions.and(
                ExpectedConditions.visibilityOfElementLocated(activeTab),
                ExpectedConditions.textToBePresentInElementLocated(activeTab, text)
        ));
    }

    public boolean isActiveTabText(String text) {
        try {
            return wait.until(driver -> {
                try {
                    String current = driver.findElement(activeTab).getText().trim();
                    return driver.findElement(activeTab).isDisplayed() && current.contains(text);
                } catch (Exception e) {
                    return false;
                }
            });
        } catch (Exception e) {
            return false;
        }
    }
}