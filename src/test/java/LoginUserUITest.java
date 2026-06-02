import data.DataHelper;
import data.UserData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.RegistrationPage;
import request.LoginUserRequestAPI;
import request.UserRequestAPI;
import steps.UserStepsAPI;

import java.time.Duration;

import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.CoreMatchers.equalTo;

public class LoginUserUITest extends BaseUITest{
    private String lastTestEmail;
    private String lastTestPassword;
    private String accessToken;

    @Before
    public void registerWithValidData() {
        UserData user = DataHelper.generateValidUser();

        lastTestEmail = user.getEmail();
        lastTestPassword = user.getPassword();

         UserRequestAPI registerRequest = new UserRequestAPI(user.getEmail(), user.getPassword(), user.getName());
        Response registerResponse = UserStepsAPI.createUserAPI(registerRequest);
        registerResponse.then().statusCode(SC_OK).body("success", equalTo(true));
        LoginUserRequestAPI loginRequest = new LoginUserRequestAPI(user.getEmail(),user.getPassword() );
        Response loginResponse = UserStepsAPI.loginUser(loginRequest);

        accessToken = loginResponse.jsonPath().getString("accessToken");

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
        if (lastTestEmail == null || lastTestPassword == null) {
            return;
        }

        String tokenToUse = this.accessToken;

        if (tokenToUse == null || tokenToUse.isEmpty()) {
            try {
                tokenToUse = UserStepsAPI.loginUser(
                        new LoginUserRequestAPI(lastTestEmail, lastTestPassword)
                ).jsonPath().getString("accessToken");
            } catch (Exception e) {
                System.err.println("[Teardown] Не удалось получить токен для удаления пользователя: " + e.getMessage());
                return;
            }
        }
        if (tokenToUse != null && !tokenToUse.isEmpty()) {
            try {
                String authHeader = tokenToUse.startsWith("Bearer ") ? tokenToUse : "Bearer " + tokenToUse;

                Response deleteResponse = UserStepsAPI.deleteUser(authHeader);

                UserStepsAPI.verifyDeleteUserSuccess(deleteResponse);

            } catch (Exception e) {
                System.err.println("[Teardown] Ошибка при удалении пользователя через API: " + e.getMessage());
            }
        }
    }

}
