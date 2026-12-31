package stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.Test;
import stellarburgers.pages.LoginPage;
import stellarburgers.pages.MainPage;
import stellarburgers.pages.RegisterPage;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers UI")
@Feature("Регистрация")
public class RegistrationTest extends BaseUiTest {

    @Test
    @Story("Успешная регистрация")
    @DisplayName("Успешная регистрация пользователя")
    @Description("Регистрация уникального пользователя с паролем 6+ символов и последующий вход")
    public void registerSuccess() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        String unique = UUID.randomUUID().toString();
        String email = "reg_" + unique + "@yandex.ru";
        String password = "123456";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register("Name_" + unique, email, password);

        mainPage.open();
        mainPage.clickLoginAccountButton();
        loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        assertTrue(mainPage.isOrderButtonVisible());
    }

    @Test
    @Story("Ошибка для некорректного пароля")
    @DisplayName("Ошибка при пароле короче 6 символов")
    @Description("Пароль менее 6 символов — отображается сообщение «Некорректный пароль»")
    public void registerWithShortPasswordFail() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        String unique = UUID.randomUUID().toString();
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register("Name_" + unique, "short_" + unique + "@yandex.ru", "12345");

        String error = registerPage.getErrorMessage();
        assertTrue(error.contains("Некорректный пароль"));
    }
}