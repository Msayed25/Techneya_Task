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
        homePage.clickmegasalesection();
        todaysDealsPage.clickoncategorysection();
        todaysDealsPage.clickonproduct();
//        String originalTab = driver.getWindowHandle();
//        megaSalePage.clickonproduct();
//
//        for (String windowHandle : driver.getWindowHandles()) {
//            if (!windowHandle.equals(originalTab)) {
//                driver.switchTo().window(windowHandle);
//                break;
//            }
//        }

        // Step 5: Save selected product data before adding to cart
        String expectedProductName = productPage.getProducttitle();
        String expectedProductPrice = productPage.getProductPrice();



        // Add it to cart with Qty = 2
//        productPage.selectQuantity2();
        productPage.selectQuantity2IfAvailable();
        productPage.clickAddToCart();


        // Click No thanks button
        productPage.clickNoThanksButtonIfDisplayed();



        // Go to cart
        productPage.goToCart();

        // Get actual cart data
        String actualProductName = cartPage.getCartProductName();
        String actualProductPrice = cartPage.getCartProductPrice();
        String actualQuantity = cartPage.getCartQuantity();
        String actualSubtotal = cartPage.getCartSubtotal();


        // Step 9: Assertions
//        Assert.assertTrue(
//                actualProductName.contains(expectedProductName),
//                "Product name in cart is not correct"
//        );

        String normalizedExpectedProductName = expectedProductName.trim();
        String normalizedActualProductName = actualProductName
                .replace("…", "")
                .trim();

        Assert.assertTrue(
                normalizedExpectedProductName.contains(normalizedActualProductName),
                "Product name in cart is not correct"
        );

        Assert.assertTrue(
                actualProductPrice.contains(expectedProductPrice),
                "Product price in cart is not correct"
        );

        Assert.assertTrue(
                actualQuantity.equals("1") || actualQuantity.equals("2"),
                "Product quantity in cart should be 1 or 2"
        );

//        Assert.assertTrue(
//                actualSubtotal.length() > 0,
//                "Subtotal should be displayed in cart"
//        );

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

        // to empty the cart
//        cartPage.deletecart();


    }
    }
