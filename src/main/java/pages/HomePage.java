package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;
import java.util.List;

public class HomePage extends BasePage {

    WaitUtils wait;

    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
        wait = new WaitUtils(driver);
    }

    // Locators
    private By loginPopupCloseBtn = By.cssSelector("button._2KpZ6l._2doB4z");
    private By searchBox = By.name("q");
    private By categoryMenuItems = By.xpath("//div[@class='_37M3Pb']/div/a");
    private By banners = By.xpath("//div[contains(@class,'_2GaeWJ')]//img");

    // Home page loaded
    public boolean isHomePageLoaded() {
        return driver.getCurrentUrl().contains("flipkart");
    }

    // Login popup
    public boolean isLoginPopupDisplayed() {
        return driver.findElements(loginPopupCloseBtn).size() > 0;
    }

    public void closeLoginPopup() {
        if (isLoginPopupDisplayed()) {
            wait.waitForVisibility(loginPopupCloseBtn);
            driver.findElement(loginPopupCloseBtn).click();
        }
    }

    // Search box
    public boolean isSearchBoxDisplayed() {
        wait.waitForVisibility(searchBox);
        return driver.findElement(searchBox).isDisplayed();
    }

    // Category menu
    public boolean areCategoryMenuItemsDisplayed() {
        List<?> categories = driver.findElements(categoryMenuItems);
        return categories.size() > 0;
    }

    // Banners
    public boolean areBannersDisplayed() {
        List<?> bannerList = driver.findElements(banners);
        return bannerList.size() > 0;
    }
}