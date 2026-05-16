package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    public static final By cartProductName = By.cssSelector(".sc-product-title");
    public static final By cartProductPrice = By.cssSelector(".sc-product-price");
    public static final By cartQuantity = By.cssSelector("span[data-a-selector='value']");
    public static final By cartSubtotal = By.id("sc-subtotal-amount-activecart");

    // Functions
    public String getCartProductName() {
        return WaitUtils.waitForElementVisible(driver, cartProductName).getText().trim();
    }

    public String getCartProductPrice() {
        return WaitUtils.waitForElementVisible(driver, cartProductPrice).getText().trim();
    }

    public String getCartQuantity() {
        return WaitUtils.waitForElementVisible(driver, cartQuantity).getText().trim();
    }

    public String getCartSubtotal() {
        return WaitUtils.waitForElementVisible(driver, cartSubtotal).getText().trim();
    }
}
