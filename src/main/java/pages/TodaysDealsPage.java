package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class TodaysDealsPage {
    private WebDriver driver;

    public TodaysDealsPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    public static final By startedTodayFilter = By.cssSelector("button[data-testid='filter-bubble-discounts-collection-deals-started-today']");
    public static final By seocondproduct = By.cssSelector("div[data-test-index='1'] a[data-testid='product-card-link']");


    // Actions / Functions
    public void clickoncategorysection() {
        WaitUtils.waitForElementClickable(driver, startedTodayFilter).click();
    }

    public void clickonproduct() {
        WaitUtils.waitForElementClickable(driver, seocondproduct).click();
    }

}
