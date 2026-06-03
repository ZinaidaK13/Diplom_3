import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.RegistrationPage;

public class BaseUITest {
    protected WebDriver driver;
    protected RegistrationPage registrationPage;

    @Before
    public void startBrowser() {
        String browser = System.getProperty("browser", "chrome");
        if (browser.equals("chrome")) {
            startBrowserChrome();
        } else if (browser.equals("yandex")) {
            startBrowserYandex();
        }
    }

    public void startBrowserChrome() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-tools", "--no-extensions");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        registrationPage = new RegistrationPage(driver);


    }

    public void startBrowserYandex() {
        System.setProperty("webdriver.chrome.driver",
                "C:/yandexdriver-26.4.3.894-win64/yandexdriver.exe");
        ChromeOptions options = new ChromeOptions();
                options.setBinary("C:\\Program Files (x86)\\Yandex\\YandexBrowser\\browser.exe");
        options.addArguments("--disable-dev-tools", "--no-extensions");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        registrationPage = new RegistrationPage(driver);


    }

    @After
   public void closeBrowser() {
        driver.quit();
   }
}