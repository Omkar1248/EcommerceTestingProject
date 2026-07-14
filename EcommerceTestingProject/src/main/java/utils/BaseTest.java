package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * BaseTest centralizes WebDriver setup and teardown so every test class
 * gets a fresh browser session. This avoids duplicating @BeforeMethod /
 * @AfterMethod logic in every single test class (DRY principle).
 */
public class BaseTest {

    public WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ConfigReader.loadProperties();
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // Run with --headless=new added to args below if executing on CI/CD server
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("implicitWait"))));
        driver.get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
