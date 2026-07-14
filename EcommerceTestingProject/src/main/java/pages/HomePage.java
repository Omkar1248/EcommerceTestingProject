package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * Page Object Model (POM) class for the Home Page.
 * Each method represents a real user action, so test cases stay readable
 * and locators are maintained in exactly one place.
 */
public class HomePage {

    private WebDriver driver;

    private By signupLoginBtn = By.xpath("//a[@href='/login']");
    private By productsBtn = By.xpath("//a[@href='/products']");
    private By cartBtn = By.xpath("//a[@href='/view_cart']");
    private By searchInput = By.id("search_product");
    private By searchBtn = By.id("submit_search");
    private By addToCartButtons = By.xpath("//a[contains(text(),'Add to cart')]");
    private By loggedInAsText = By.xpath("//a[contains(text(),'Logged in as')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSignupLogin() {
        driver.findElement(signupLoginBtn).click();
    }

    public void goToProducts() {
        driver.findElement(productsBtn).click();
    }

    public void goToCart() {
        driver.findElement(cartBtn).click();
    }

    public void searchProduct(String productName) {
        driver.findElement(searchInput).sendKeys(productName);
        driver.findElement(searchBtn).click();
    }

    public void addFirstProductToCart() {
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        buttons.get(0).click();
    }

    public boolean isUserLoggedIn() {
        return driver.findElements(loggedInAsText).size() > 0;
    }
}
