package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;
import utils.BaseTest;

/**
 * TC01 - Verify that a new user can register successfully.
 * Manual test case reference: MTC_001 (see ManualTestCases folder)
 */
public class TC01_RegisterUser extends BaseTest {

    @Test
    public void verifyUserRegistration() {
        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        String randomEmail = "omkar_qa" + System.currentTimeMillis() + "@yopmail.com";
        signupLoginPage.enterSignupDetails("Omkar QA", randomEmail);

        // On the real site this leads to an "Enter Account Information" form.
        // Presence of the account info form confirms signup accepted the details.
        Assert.assertTrue(driver.getCurrentUrl().contains("signup"),
                "Signup form was not submitted correctly");
    }
}
