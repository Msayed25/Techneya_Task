package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;
import org.openqa.selenium.StaleElementReferenceException;

public class ProductPage {

    private WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    public static final By producttitle = By.id("productTitle");
    public static final By productprice = By.cssSelector("span.apex-pricetopay-value span.a-price-symbol");
    public static final By quantitydropdown = By.cssSelector("span.a-dropdown-container");
    public static final By quantity_2 = By.id("quantity_1");
    public static final By addtocartbutton = By.id("add-to-cart-button");
    public static final By noThanksButton = By.id("attachSiNoCoverage");
    public static final By cartIcon  = By.id("nav-cart");



    // Actions
    public String getProducttitle() {
        return WaitUtils.waitForElementVisible(driver, producttitle).getText();
    }

    public String getProductPrice() {
        return WaitUtils.waitForElementVisible(driver, productprice).getText();
    }

    public void selectQuantity2() {
        WaitUtils.waitForElementClickable(driver, quantitydropdown).click();
        WaitUtils.waitForElementClickable(driver, quantity_2).click();
    }

    public void selectQuantity2IfAvailable() {
        try {
            WaitUtils.waitForElementClickable(driver, quantitydropdown).click();
            WaitUtils.waitForElementClickable(driver, quantity_2).click();
        } catch (Exception e) {
            // If Quantity dropdown did not appear, continue with default quantity
        }
    }

    public void clickAddToCart() {
        WaitUtils.waitForElementClickable(driver, addtocartbutton).click();
    }

    public void clickNoThanksButtonIfDisplayed() {
        try {
            WaitUtils.waitForElementClickable(driver, noThanksButton).click();
        } catch (Exception e) {
            // If Button did not appear, then the test continues
        }
    }


    public void goToCart() {
        try {
            WaitUtils.waitForElementClickable(driver, cartIcon).click();
        } catch (StaleElementReferenceException e) {
            WaitUtils.waitForElementClickable(driver, cartIcon).click();
        }
    }
}
