package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import static utils.DriverFactory.driver;

import static utils.DriverFactory.driver;

public class ScreenshotTest extends base.BaseTest {
    @Test
    public void verifyScreenshotaddediftestfails() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickSignIn();

        loginPage.enterEmail("notregistered@gmail.com");
        loginPage.clickContinue();


        Assert.assertEquals(
                loginPage.getNewToAmazonMessage(),
                "Looks like you're new t Amazon",
                "Message text is not correct"
        );
    }
}
