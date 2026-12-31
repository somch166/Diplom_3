package stellarburgers.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.Before;
import org.junit.Test;
import stellarburgers.pages.ForgotPasswordPage;
import stellarburgers.pages.LoginPage;
import stellarburgers.pages.MainPage;
import stellarburgers.pages.RegisterPage;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers UI")
@Feature("Вход")
public class LoginTest extends BaseUiTest {

    private String email;
    private String password;

    @Before
    public void createUser() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        String unique = UUID.randomUUID().toString();
        email = "login_" + unique + "@yandex.ru";
        password = "123456";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register("Login_" + unique, email, password);
    }

    @Test
    @Story("Вход по кнопке «Войти в аккаунт» на главной")
    public void loginViaMainLoginButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginAccountButton();

        new LoginPage(driver).login(email, password);
        assertTrue(mainPage.isOrderButtonVisible());
    }

    @Test
    @Story("Вход через кнопку «Личный кабинет»")
    public void loginViaPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickPersonalAccountLink();

        new LoginPage(driver).login(email, password);
        assertTrue(mainPage.isOrderButtonVisible());
    }

    @Test
    @Story("Вход через кнопку в форме регистрации")
    public void loginViaRegisterForm() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();
        new RegisterPage(driver).clickLoginLink();

        new LoginPage(driver).login(email, password);
        assertTrue(mainPage.isOrderButtonVisible());
    }

    @Test
    @Story("Вход через кнопку в форме восстановления пароля")
    public void loginViaForgotPasswordForm() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickForgotPasswordLink();
        new ForgotPasswordPage(driver).clickLoginLink();

        new LoginPage(driver).login(email, password);
        assertTrue(mainPage.isOrderButtonVisible());
    }
}