package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;

public class CartPage {

    private WebDriver driver;

    private By cartRows = By.xpath("//tbody/tr");
    private By productQuantity = By.xpath("//td[@class='cart_quantity']/button");
    private By deleteButtons = By.xpath("//a[@class='cart_quantity_delete']");
    private By proceedToCheckoutBtn = By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getCartItemCount() {
        return driver.findElements(cartRows).size();
    }

    public void removeFirstProduct() {
        driver.findElements(deleteButtons).get(0).click();
    }

    public void proceedToCheckout() {
        driver.findElement(proceedToCheckoutBtn).click();
    }
}
