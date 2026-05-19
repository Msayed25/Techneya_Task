package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utils.WaitUtils;

public class HomePage {
    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }


    //Locators
    public static final By accountAndListsMenu = By.id("nav-link-accountList");
    public static final By yourorders = By.id("nav_prefetch_yourorders");
    public static final By youraddresses = By.id("nav_prefetch_youraddresses");
    public static final By yourlists = By.cssSelector("a[href*='wishlist'][href*='requiresSignIn=1']");
    public static final By todaysdeals = By.xpath("//img[@alt=\"Today's Deals\"]/parent::a");





    // Actions / Functions
    public void clickSignIn() {
        WaitUtils.waitForElementClickable(driver, accountAndListsMenu).click();
    }

        public void hoverOverAccountAndLists() {
            WebElement menu = WaitUtils.waitForElementVisible(driver, accountAndListsMenu);
            Actions actions = new Actions(driver);
            actions.moveToElement(menu).perform();
        }

        public boolean isYourOrdersVisible() {
            return WaitUtils.waitForElementVisible(driver, yourorders).isDisplayed();
        }

        public boolean isYourAddressesVisible() {
            return WaitUtils.waitForElementVisible(driver, youraddresses).isDisplayed();
        }

        public boolean isYourListsVisible() {
            return WaitUtils.waitForElementVisible(driver, yourlists).isDisplayed();
        }

        public void clickYourOrders() {
            WaitUtils.waitForElementClickable(driver, yourorders).click();
        }
        public void clickYourAddresses() {
            WaitUtils.waitForElementClickable(driver, youraddresses).click();
        }
        public void clickYourLists() {
            WaitUtils.waitForElementClickable(driver, yourlists).click();
        }

        public void clickmegasalesection() {
        WaitUtils.waitForElementClickable(driver, todaysdeals).click();
        }
}

