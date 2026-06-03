package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;


    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private static By tabBuns = By.xpath("//div[./span[normalize-space()='Булки']]");
    public static By tabSBunsActive = By.xpath(
            "//div[contains(@class, 'tab_tab__1SPyG') and contains(@class, " +
                    "'tab_tab_type_current__2BEPc')]/span[text()='Булки']");
    private static By tabSauces = By.xpath("//div[./span[normalize-space()='Соусы']]");
    public static By tabSaucesActive = By.xpath(
            "//div[contains(@class, 'tab_tab__1SPyG') and contains(@class, " +
                    "'tab_tab_type_current__2BEPc')]/span[text()='Соусы']");

    private static By tabFillings = By.xpath("//div[./span[normalize-space()='Начинки']]");
    public static By tabFillingsActive = By.xpath(
            "//div[contains(@class, 'tab_tab__1SPyG') and contains(@class, " +
                    "'tab_tab_type_current__2BEPc')]/span[text()='Начинки']");

    @Step("Открыть страницу конструктора")
    public void open() {
        driver.get("https://stellarburgers.education-services.ru/");
    }

    @Step("Кликнуть по вкладке")
    public void clickTab(By tabLocator) {
        wait.until(ExpectedConditions.elementToBeClickable(tabLocator)).click();
    }

    @Step("Проверить, что вкладка активна")
    public void verifyTabActive(By activeTabLocator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(activeTabLocator));
    }
    @Step("Переключиться на вкладку «Булки»")
    public void switchToBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(tabBuns)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tabSBunsActive));
    }

    @Step("Переключиться на вкладку «Соусы»")
    public void switchToSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(tabSauces)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tabSaucesActive));
    }

    @Step("Переключиться на вкладку «Начинки»")
    public void switchToFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(tabFillings)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tabFillingsActive));

    }
    @Step("Проверить, что вкладка «Соусы» активна")
    public boolean tabSaucesActive() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(tabSaucesActive)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что вкладка «Булки» активна")
    public boolean tabBunsActive() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(tabSBunsActive)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    @Step("Проверить, что вкладка «Начинки» активна")
    public boolean tabFillingsActive() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(tabFillingsActive)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


}

