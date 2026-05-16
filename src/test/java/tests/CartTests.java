package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;

public class CartTests extends BaseTest {

    @Test
    public void verifyItemsAreAddedToCartCorrectly() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
//        TodayDealsPage todayDealsPage = new TodayDealsPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.clickSignIn();

        loginPage.enterEmail("mohamedsayedkotb25@gmail.com");
        loginPage.clickContinue();
        loginPage.enterPassword("nbe@NBE1852000");
        loginPage.clickSigninbutton();




        // Step 1: Go to Today's Deals
//        homePage.clickTodaysDeals();
//
//        // Step 2: Click on 2nd category
//        todayDealsPage.clickSecondCategory();
//
//        // Step 3: Click on 1st product in this category
//        todayDealsPage.clickFirstProduct();

        // Step 4: Click on 2nd item in this product
        productPage.selectSecondItem();

        // Step 5: Save selected product data before adding to cart
        String expectedProductName = productPage.getProductName();
        String expectedProductPrice = productPage.getProductPrice();

        // Step 6: Add it to cart with Qty = 2
        productPage.selectQuantity("2");
        productPage.clickAddToCart();

        // Step 7: Go to cart
        productPage.goToCart();

        // Step 8: Get actual cart data
        String actualProductName = cartPage.getCartProductName();
        String actualProductPrice = cartPage.getCartProductPrice();
        String actualQuantity = cartPage.getCartQuantity();
        String actualSubtotal = cartPage.getCartSubtotal();

        // Step 9: Assertions
        Assert.assertTrue(
                actualProductName.contains(expectedProductName),
                "Product name in cart is not correct"
        );

        Assert.assertTrue(
                actualProductPrice.contains(expectedProductPrice),
                "Product price in cart is not correct"
        );

        Assert.assertEquals(
                actualQuantity,
                "2",
                "Product quantity in cart is not correct"
        );

        Assert.assertTrue(
                actualSubtotal.length() > 0,
                "Subtotal should be displayed in cart"
        );
    }
    }

