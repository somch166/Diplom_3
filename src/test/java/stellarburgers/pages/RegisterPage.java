package stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final By nameInput = By.xpath("(//input[@name='name'])[1]");
    private final By emailInput = By.xpath("(//input[@name='name'])[2]");
    private final By passwordInput = By.xpath("//input[@name='Пароль']");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By errorMessage = By.xpath("//p[contains(@class,'input__error')]");
    private final By loginLink = By.xpath("//a[text()='Войти']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Зарегистрировать пользователя: {email}")
    public void register(String name, String email, String password) {
        type(nameInput, name);
        type(emailInput, email);
        type(passwordInput, password);
        click(registerButton);
    }

    @Step("Получить текст ошибки на форме регистрации")
    public String getErrorMessage() {
        return wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

    @Step("Нажать ссылку «Войти» на форме регистрации")
    public void clickLoginLink() {
        click(loginLink);
    }
}