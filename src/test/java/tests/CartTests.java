package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.ConfigReader;
import utils.PriceUtils;

public class CartTests extends BaseTest {

    @Test
    public void verifyItemsAreAddedToCartCorrectly() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        TodaysDealsPage todaysDealsPage = new TodaysDealsPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);



        homePage.clickSignIn();

        // Log in step
        loginPage.enterEmail(ConfigReader.getProperty("amazon.email"));
        loginPage.clickContinue();
        loginPage.enterPassword(ConfigReader.getProperty("amazon.password"));
        loginPage.clickSigninbutton();

        // Add product in cart
        homePage.clicktodaysdealsesection();
        todaysDealsPage.clickoncategorysection();
        todaysDealsPage.clickonproduct();

        // Save selected product data before adding to cart
        String expectedProductName = productPage.getProducttitle();
        String expectedProductPrice = productPage.getProductPrice();



        // Add it to cart with Qty = 2 if the quantity dropdown exists
        productPage.selectQuantity2IfAvailable();
        productPage.clickAddToCart();


        // Click No thanks button if exists
        productPage.clickNoThanksButtonIfDisplayed();



        // Go to cart
        productPage.goToCart();

        // Get actual cart data
        String actualProductName = cartPage.getCartProductName();
        String actualProductPrice = cartPage.getCartProductPrice();
        String actualQuantity = cartPage.getCartQuantity();
        String actualSubtotal = cartPage.getCartSubtotal();


        // Assertions for product name, price, quantity, and subtotal
       String firstWordOfProductName = expectedProductName.split(" ")[0].toLowerCase();
        Assert.assertTrue(actualProductName.toLowerCase().contains(firstWordOfProductName),
        "Product name in cart is not correct"
);


        double unitPrice = PriceUtils.extractPriceValue(actualProductPrice);
        int quantity = Integer.parseInt(actualQuantity);
        double subtotal = PriceUtils.extractPriceValue(actualSubtotal);

        double expectedSubtotal = unitPrice * quantity;

        Assert.assertEquals(
                subtotal,
                expectedSubtotal,
                0.01,
                "Cart subtotal is not equal to unit price multiplied by quantity"
        );

        // to empty the cart after the test
        cartPage.deletecart();

    }
    }
