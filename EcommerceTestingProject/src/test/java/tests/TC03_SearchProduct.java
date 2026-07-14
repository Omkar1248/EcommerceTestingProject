package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.BaseTest;

/**
 * TC03 - Verify searching for a product returns relevant results.
 */
public class TC03_SearchProduct extends BaseTest {

    @Test
    public void verifyProductSearch() {
        HomePage homePage = new HomePage(driver);
        homePage.goToProducts();
        homePage.searchProduct("Dress");

        boolean resultsHeaderDisplayed = driver.findElements(
                By.xpath("//h2[contains(text(),'Searched Products')]")).size() > 0;

        Assert.assertTrue(resultsHeaderDisplayed, "Search results page did not load as expected");
    }
}
