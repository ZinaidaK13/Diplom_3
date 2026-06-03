package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static pages.RegistrationPage.BASE_URL;
import static pages.RegistrationPage.REGISTRATION_PAGE_URL;


public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String FORGOT_PASSWORD_URL = BASE_URL + "/forgot-password";


    private static  By buttonLoginToAccount =By.xpath("//button[normalize-space()='Войти в аккаунт']");
    private static  By inputEmail = By.xpath("//label[text()='Email']/following-sibling::input");
    private static  By inputPassword = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private static  By buttonLogin = By.xpath("//button[text()='Войти']");
    private static  By  personalAccountLink =By.xpath("//p[contains(text(), 'Личный Кабинет')]");
    private static By linkToLogin = By.xpath("//a[@href='/login']");
    private static By forgotPasswordLoginLink = By.xpath("//a[@href='/login' and normalize-space()='Войти']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открыть главную страницу")
    public void openMainPage() {
        driver.get(BASE_URL);
    }
    @Step("Нажать кнопку 'Войти в аккаунт'")
    public void loginToAccount() {
        driver.findElement(buttonLoginToAccount).click();

    }
    @Step("Проверить, что открыта страница входа")
    public void verifyLoginPageOpened() {
        wait.until(ExpectedConditions.urlContains("/login"));
    }
    @Step("Ввести email: {0}")
    public void setInputEmail(String email) {
        driver.findElement(inputEmail).sendKeys(email);
    }

    @Step("Ввести пароль: {0}")
    public void setInputPassword(String password) {
        driver.findElement(inputPassword).sendKeys(password);
    }
    @Step("Нажать кнопку 'Войти'")
    public void clickLoginButton() {
        driver.findElement(buttonLogin).click();

    }
    @Step("Войти в аккаунт: email={0}, пароль={1}")
    public void login(String email, String password) {
        setInputEmail(email);
        setInputPassword(password);
        clickLoginButton();
    }

    @Step("Проверить успешный вход (отображение профиля)")
    public void verifyLoginSuccess() {
        wait.until(ExpectedConditions.urlContains("/"));
    }

    @Step("Нажать кнопку 'Личный кабинет'")
    public void clickPersonalAccount() {
        driver.findElement(personalAccountLink).click();
    }

    @Step("Нажать кнопку 'Войти' на странице регистрации")
    public void clickLinkToLogin() {
        driver.findElement(linkToLogin).click();
    }

    @Step("Открыть страницу восстановления пароля")
    public void openForgotPassword () {
              driver.get(FORGOT_PASSWORD_URL);
        wait.until(ExpectedConditions.urlContains("/forgot-password"));

    }

    @Step("Нажать кнопку 'Войти в форме для восстановления пароля'")
    public void clickForgotPasswordLoginLink() {
        driver.findElement(forgotPasswordLoginLink).click();


    }
}


