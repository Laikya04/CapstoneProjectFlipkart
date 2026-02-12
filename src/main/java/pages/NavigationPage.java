package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationPage extends BasePage {

    public NavigationPage(WebDriver driver) {
        super(driver);
    }

    // Locators

 // private By categorySection = By.xpath("//div[contains(@class,'_37M3Pb')]");

    // Mobiles category
 // private By mobilesCategoryTile = By.xpath("//img[@alt='Mobiles']");

    // Category page heading
    private By categoryPageHeader = By.xpath("//h1 | //span[contains(text(),'Mobiles')]");

    // Flipkart logo
    private By flipkartLogo = By.xpath("//img[@alt='Flipkart']");


    // Navigate to Mobiles category 
    public void navigateToMobilesCategory() {
        driver.get("https://www.flipkart.com/mobiles");
    }

    // Validate category page 
    public boolean isCategoryPageDisplayed() {
        return driver.getCurrentUrl().contains("mobiles")
                || driver.findElements(categoryPageHeader).size() > 0;
    }

    // Click Flipkart logo to go home
    public void clickFlipkartLogo() {
        try {
            Thread.sleep(1000); // allow header to stabilize
            driver.findElement(flipkartLogo).click();
        } catch (Exception e) {
            // re-locate element if stale
            driver.findElement(flipkartLogo).click();
        }
    }
}