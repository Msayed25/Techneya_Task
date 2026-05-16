package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyUserCannotLoginWithUnregisteredEmail() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickSignIn();

        loginPage.enterEmail("notregistered@gmail.com");
        loginPage.clickContinue();


        Assert.assertEquals(
                loginPage.getNewToAmazonMessage(),
                "Looks like you're new to Amazon",
                "Message text is not correct"
        );
    }


    }

