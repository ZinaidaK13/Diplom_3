import data.DataHelper;
import data.UserData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.RegistrationPage;
import request.LoginUserRequestAPI;
import steps.UserStepsAPI;

import java.time.Duration;

public class LoginUserUITest extends BaseUITest{
    private String lastTestEmail;
    private String lastTestPassword;

    @Before
    public void registerWithValidData() {
        UserData user = DataHelper.generateValidUser();

        lastTestEmail = user.getEmail();
        lastTestPassword = user.getPassword();

        RegistrationPage page = new RegistrationPage(driver);
        page.open();
        page.setInputName(user.getName());
        page.setInputEmail(user.getEmail());
        page.setInputPassword(user.getPassword());
        page.clickButtonRegistration();

    }

    @Test
    @DisplayName("UI: Успешный вход зарегистрированного пользователяна главной странице")
    @Description("Ввод валидного email и пароля на странице входа → редирект в профиль")
    public void clickLoginButtonShould() {
        LoginPage page = new LoginPage(driver);

        page.openMainPage();
        page.loginToAccount();
        page.verifyLoginPageOpened();
        page.login(lastTestEmail, lastTestPassword);
        page.verifyLoginSuccess();

    }

    @Test
    @DisplayName("UI: Успешный вход зарегистрированного пользователя через личный кабинет")
    @Description("Ввод валидного email и пароля на странице входа → редирект в профиль")
    public void clickPersonalAccountButtonShould(){
        LoginPage page = new LoginPage(driver);

        page.openMainPage();
        page.clickPersonalAccount();
        page.login(lastTestEmail, lastTestPassword);
        page.verifyLoginSuccess();
    }

    @Test
    @DisplayName("UI: Переход на страницу входа по кнопке «Войти» в форме регистрации")
    @Description("Клик по ссылке «Войти» на странице /register → редирект на /login")
        public void clickLoginLinkOnRegistrationShouldRedirectToLoginPage() {
        RegistrationPage regPage = new RegistrationPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        regPage.open();
        loginPage.clickLinkToLogin();
        loginPage.verifyLoginPageOpened();
    }

    @Test
    @DisplayName("UI: Переход на страницу входа по кнопке «Войти» в форме восстановления пароля")
    @Description("Клик по ссылке «Войти» на странице /forgot-password → редирект на /login")
    public void clickLoginLinkOnForgotPasswordShouldRedirectToLoginPage() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openForgotPassword();
        loginPage.clickForgotPasswordLoginLink();
        loginPage.verifyLoginPageOpened();

    }

    @After
    public void cleanUpUser() {
        if (lastTestEmail == null || lastTestPassword == null) return;

        try {
            String token = UserStepsAPI.loginUser(
                    new LoginUserRequestAPI(lastTestEmail, lastTestPassword)
            ).jsonPath().getString("accessToken");


            if (token != null && !token.isEmpty()) {
                String authHeader = token.startsWith("Bearer ") ? token : "Bearer " + token;
                UserStepsAPI.deleteUser(authHeader);
            }
        } catch (Exception ignored) {
        }
    }

}
