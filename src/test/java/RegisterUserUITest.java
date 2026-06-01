import data.DataHelper;
import data.UserData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.RegistrationPage;
import request.LoginUserRequestAPI;
import steps.UserStepsAPI;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class RegisterUserUITest  extends BaseUITest {
    private String lastTestEmail;
    private String lastTestPassword;

    @Test
    @DisplayName(" UI: Успешная регистрация нового пользователя")
    @Description("Заполнение валидной формы на /register и автоматический редирект на /Login")
    public void registerWithValidDataShouldRedirectToLogin() {
        UserData user = DataHelper.generateValidUser();

        lastTestEmail = user.getEmail();
        lastTestPassword = user.getPassword();

        RegistrationPage page = new RegistrationPage(driver);
        page.open();
        page.setInputName(user.getName());
        page.setInputEmail(user.getEmail());
        page.setInputPassword(user.getPassword());
        page.clickButtonRegistration();


        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/login"));

    }

    @Test
    @DisplayName("UI: Регистрация с некорректным паролем")
    @Description("Пароль '123' не соответствует требованиям → должна появиться ошибка валидации")
    public void registerWithInvalidPasswordShouldShowValidationError() {
        UserData user = DataHelper.generateValidUser();
        RegistrationPage page = new RegistrationPage(driver);

        page.open();
        page.setInputName(user.getName());
        page.setInputEmail(user.getEmail());
        page.setInputPassword(RegistrationPage.ERROR_PASSWORD);
        page.clickButtonRegistration();

        assertTrue("Ожидали ошибку 'Некорректный пароль', но она не отобразилась",
                page.isPasswordErrorVisible());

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
