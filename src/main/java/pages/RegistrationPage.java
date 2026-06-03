package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String BASE_URL = "https://stellarburgers.education-services.ru";
    public static final String REGISTRATION_PAGE_URL = BASE_URL + "/register";

    public static final String ERROR_PASSWORD = "123"; // оставил public, чтобы тест мог использовать константу

    private static  By inputName = By.name("name");
    private static  By inputEmail = By.xpath("//label[text()='Email']/following-sibling::input");
    private static  By inputPassword = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private static  By buttonRegistration = By.xpath("//button[text()='Зарегистрироваться']");
    private static  By errorPassword = By.xpath("//p[text()='Некорректный пароль']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открыть страницу регистрации")
    public void open() {
        driver.get(REGISTRATION_PAGE_URL);
    }

    @Step("Ввести имя: {0}")
    public void setInputName(String name) {
        driver.findElement(inputName).sendKeys(name);
    }

    @Step("Ввести email: {0}")
    public void setInputEmail(String email) {
        driver.findElement(inputEmail).sendKeys(email);
    }

    @Step("Ввести пароль: {0}")
    public void setInputPassword(String password) {
        driver.findElement(inputPassword).sendKeys(password);
    }

    @Step("Нажать кнопку 'Зарегистрироваться'")
    public void clickButtonRegistration() {
        driver.findElement(buttonRegistration).click();
    }

    @Step("Проверить ошибку валидации пароля")
    public boolean isPasswordErrorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorPassword)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Дождаться редиректа на страницу входа")
    public void verifyRedirectToLogin() {
        wait.until(ExpectedConditions.urlContains("/login"));
    }
}