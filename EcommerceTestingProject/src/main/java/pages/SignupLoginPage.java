package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupLoginPage {

    private WebDriver driver;

    // Login section locators
    private By loginEmail = By.xpath("//input[@data-qa='login-email']");
    private By loginPassword = By.xpath("//input[@data-qa='login-password']");
    private By loginBtn = By.xpath("//button[@data-qa='login-button']");
    private By loginErrorMsg = By.xpath("//p[contains(text(),'incorrect')]");

    // Signup section locators
    private By signupName = By.xpath("//input[@data-qa='signup-name']");
    private By signupEmail = By.xpath("//input[@data-qa='signup-email']");
    private By signupBtn = By.xpath("//button[@data-qa='signup-button']");
    private By emailExistsError = By.xpath("//p[contains(text(),'already exist')]");

    public SignupLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email, String password) {
        driver.findElement(loginEmail).clear();
        driver.findElement(loginEmail).sendKeys(email);
        driver.findElement(loginPassword).clear();
        driver.findElement(loginPassword).sendKeys(password);
        driver.findElement(loginBtn).click();
    }

    public boolean isLoginErrorDisplayed() {
        return driver.findElements(loginErrorMsg).size() > 0;
    }

    public void enterSignupDetails(String name, String email) {
        driver.findElement(signupName).sendKeys(name);
        driver.findElement(signupEmail).sendKeys(email);
        driver.findElement(signupBtn).click();
    }

    public boolean isEmailAlreadyExistsErrorDisplayed() {
        return driver.findElements(emailExistsError).size() > 0;
    }
}
