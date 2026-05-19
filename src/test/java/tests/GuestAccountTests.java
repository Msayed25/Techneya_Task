package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
//import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;
import pages.YourListPage;


public class GuestAccountTests  extends BaseTest {
    @Test
    public void verifyGuestCannotAccessOrdersAndAddressesButCanAccessLists() {

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        YourListPage yourListPage = new YourListPage(driver);

        // for opening AccountAndLists menu dropdown
        homePage.hoverOverAccountAndLists();

        // Open Your Orders as guest user
        homePage.clickYourOrders();

        // Assertion: User should not see orders page and should be redirected to log in
        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Guest user should be redirected to login page when opening Your Orders"
        );

        // Return to Amazon home page
        driver.get("https://www.amazon.eg/-/en/");


        // for opening AccountAndLists menu dropdown again
        homePage.hoverOverAccountAndLists();

        // Open Your Addresses as guest user
        homePage.clickYourAddresses();

        // Assertion: User should not see addresses page and should be redirected to log in
        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Guest user should be redirected to login page when opening Your Addresses"
        );

        // Return to Amazon home page
        driver.get("https://www.amazon.eg/-/en/");

        // for opening AccountAndLists menu dropdown again
        homePage.hoverOverAccountAndLists();

        // Open Your Lists as guest user
        homePage.clickYourLists();

        // Assertion: User should be able to see Your Lists intro screen without being redirected to log in
        Assert.assertTrue(
                driver.getCurrentUrl().contains("https://www.amazon.eg/hz/wishlist/intro"),
                "Your Lists intro page URL is not correct"
        );

        // Assertion: User should be able to see Your Lists intro screen without being redirected to log in
        Assert.assertTrue(
                yourListPage.iscreatelistbuttonVisible(),
                "Guest user should be able to see Your Lists intro screen without being redirected to login"
        );

    }
}

