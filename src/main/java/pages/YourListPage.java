package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class YourListPage {


    private WebDriver driver;

    public YourListPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    public static final By signInButtonbutton =By.id("a-autoid-0-announce");


    // Actions
    public boolean iscreatelistbuttonVisible() {
        return WaitUtils.waitForElementVisible(driver, signInButtonbutton).isDisplayed();
    }
}
