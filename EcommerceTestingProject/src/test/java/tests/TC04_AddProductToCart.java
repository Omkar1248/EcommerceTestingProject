package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import utils.BaseTest;

/**
 * TC04 - Verify a product can be added to the cart and reflects correctly.
 */
public class TC04_AddProductToCart extends BaseTest {

    @Test
    public void verifyAddProductToCart() {
        HomePage homePage = new HomePage(driver);
        homePage.goToProducts();
        homePage.addFirstProductToCart();
        homePage.goToCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.getCartItemCount() > 0,
                "Product was not added to the cart");
    }
}
