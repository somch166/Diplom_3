package stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import stellarburgers.pages.ForgotPasswordPage;
import stellarburgers.pages.LoginPage;
import stellarburgers.pages.MainPage;
import stellarburgers.pages.RegisterPage;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers UI")
@Feature("Вход")
public class LoginTest extends BaseUiTest {

    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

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

    @After
    public void deleteCreatedUser() {
        deleteUserViaApi(email, password);
    }

    private void deleteUserViaApi(String email, String password) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            String loginBody = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\"}",
                    email, password
            );
            HttpRequest loginRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/auth/login"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(loginBody))
                    .build();
            HttpResponse<String> loginResponse = client.send(loginRequest, HttpResponse.BodyHandlers.ofString());

            Matcher matcher = Pattern.compile("\"accessToken\"\\s*:\\s*\"([^\"]+)\"")
                    .matcher(loginResponse.body());
            if (!matcher.find()) {
                return;
            }
            String accessToken = matcher.group(1);

            HttpRequest deleteRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/auth/user"))
                    .header("Authorization", accessToken)
                    .DELETE()
                    .build();
            client.send(deleteRequest, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException("Не удалось удалить созданного пользователя через API", e);
        }
    }

    @Test
    @Story("Вход по кнопке «Войти в аккаунт» на главной")
    @DisplayName("Вход через кнопку «Войти в аккаунт»")
    @Description("Пользователь входит через кнопку на главной странице")
    public void loginViaMainLoginButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginAccountButton();
        new LoginPage(driver).login(email, password);
        assertTrue(mainPage.isOrderButtonVisible());
    }

    @Test
    @Story("Вход через кнопку «Личный кабинет»")
    @DisplayName("Вход через «Личный кабинет»")
    @Description("Пользователь входит через кнопку «Личный кабинет»")
    public void loginViaPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickPersonalAccountLink();
        new LoginPage(driver).login(email, password);
        assertTrue(mainPage.isOrderButtonVisible());
    }

    @Test
    @Story("Вход через кнопку в форме регистрации")
    @DisplayName("Вход через форму регистрации")
    @Description("Пользователь входит через ссылку «Войти» в форме регистрации")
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
    @DisplayName("Вход через форму восстановления пароля")
    @Description("Пользователь входит через ссылку «Войти» на странице восстановления пароля")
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