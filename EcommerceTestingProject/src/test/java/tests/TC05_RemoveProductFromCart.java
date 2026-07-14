package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import utils.BaseTest;

/**
 * TC05 - Verify a product can be removed from the cart.
 */
public class TC05_RemoveProductFromCart extends BaseTest {

    @Test
    public void verifyRemoveProductFromCart() {
        HomePage homePage = new HomePage(driver);
        homePage.goToProducts();
        homePage.addFirstProductToCart();
        homePage.goToCart();

        CartPage cartPage = new CartPage(driver);
        int countBeforeRemove = cartPage.getCartItemCount();
        cartPage.removeFirstProduct();

        int countAfterRemove = cartPage.getCartItemCount();
        Assert.assertTrue(countAfterRemove < countBeforeRemove,
                "Product was not removed from the cart");
    }
}
