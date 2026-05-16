package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

public class ProductPage {

    private WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    public static final By productName = By.id("productTitle");
    public static final By productPrice = By.cssSelector(".a-price .a-offscreen");

    public static final By secondItem = By.xpath("(//li[contains(@class,'swatchAvailable')])[2]");
    public static final By quantityDropdown = By.id("quantity");

    public static final By addToCartButton = By.id("add-to-cart-button");
    public static final By goToCartButton = By.id("nav-cart");




    // Actions
    public void selectSecondItem() {
        WaitUtils.waitForElementClickable(driver, secondItem).click();
    }

    public String getProductName() {
        return WaitUtils.waitForElementVisible(driver, productName).getText().trim();
    }

    public String getProductPrice() {
        return WaitUtils.waitForElementVisible(driver, productPrice).getText().trim();
    }

    public void selectQuantity(String quantity) {
        Select select = new Select(
                WaitUtils.waitForElementVisible(driver, quantityDropdown)
        );
        select.selectByVisibleText(quantity);
    }

    public void clickAddToCart() {
        WaitUtils.waitForElementClickable(driver, addToCartButton).click();
    }

    public void goToCart() {
        WaitUtils.waitForElementClickable(driver, goToCartButton).click();
    }
}
