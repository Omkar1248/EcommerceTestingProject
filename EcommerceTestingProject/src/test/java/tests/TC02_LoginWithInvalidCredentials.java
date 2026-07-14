package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;
import utils.BaseTest;

/**
 * TC02 - Negative test: login should be rejected for invalid credentials.
 * This demonstrates negative testing, an important manual + automation concept.
 */
public class TC02_LoginWithInvalidCredentials extends BaseTest {

    @Test
    public void verifyInvalidLoginIsRejected() {
        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        SignupLoginPage signupLoginPage = new SignupLoginPage(driver);
        signupLoginPage.login("wronguser@yopmail.com", "WrongPass123");

        Assert.assertTrue(signupLoginPage.isLoginErrorDisplayed(),
                "Expected error message was not displayed for invalid login");
    }
}
