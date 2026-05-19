package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

import static utils.DriverFactory.driver;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    public static final By cartProductName = By.cssSelector("a.sc-product-title span.a-truncate-cut");
    public static final By cartProductPrice = By.cssSelector(".sc-apex-cart-price span.a-price span[aria-hidden='true']");
    public static final By cartQuantity = By.cssSelector("fieldset[name='sc-quantity'] span[data-a-selector='inner-value']");
    public static final By cartSubtotal =  By.cssSelector("#sc-subtotal-amount-activecart span.sc-price");
    public static final By deleteButton = By.id("delete-active");

    // Functions
    public String getCartProductName() {
        return WaitUtils.waitForElementVisible(driver, cartProductName).getText();
    }

    public String getCartProductPrice() {
        return WaitUtils.waitForElementVisible(driver, cartProductPrice).getText();
    }

    public String getCartQuantity() {
        return WaitUtils.waitForElementVisible(driver, cartQuantity).getText();
    }

    public String getCartSubtotal() {
        return WaitUtils.waitForElementVisible(driver, cartSubtotal).getText();
    }

    public void clickDeleteButton() {
        WaitUtils.waitForElementClickable(driver, deleteButton).click();
    }
    public void deletecart() {
        WaitUtils.waitForElementClickable(driver, deleteButton).click();
    }
}


