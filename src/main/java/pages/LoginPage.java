package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    public static final By emailInput = By.id("ap_email_login");
    public static final By continueButton = By.cssSelector("input[type='submit'][aria-labelledby='continue-announce']");
    public static final By newToAmazonMessage = By.cssSelector("h1.a-size-medium-plus.a-spacing-small");
    public static final By passwordInput  =  By.id("ap_password");
    public static final By signinbutton  =  By.id("signInSubmit");



//    public static final By errorMessage = By.cssSelector(".a-alert-content");
//    public static final By signInHeader = By.xpath("//h1[contains(text(),'Sign in')]");



    // Actions
    public void enterEmail(String email) {
        WaitUtils.waitForElementVisible(driver, emailInput).sendKeys(email);
    }

    public void clickContinue() {
        WaitUtils.waitForElementClickable(driver, continueButton).click();

    }

    public void enterPassword(String password) {
        WaitUtils.waitForElementClickable(driver, passwordInput).sendKeys(password);

    }

    public void clickSigninbutton() {
        WaitUtils.waitForElementClickable(driver, signinbutton).click();

    }


    public String getNewToAmazonMessage() {
        return WaitUtils.waitForElementVisible(driver, newToAmazonMessage).getText();

    }

    public boolean isLoginPageDisplayed() {
        return WaitUtils.waitForElementVisible(driver, emailInput).isDisplayed();
    }



}


