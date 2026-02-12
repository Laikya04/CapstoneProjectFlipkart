package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

import java.util.List;

public class SearchPage extends BasePage {

    WaitUtils wait;

    // Constructor
    public SearchPage(WebDriver driver) {
        super(driver);
        wait = new WaitUtils(driver);
    }

    // Locators
    private By searchBox = By.xpath("//input[contains(@title,'Search')]");
    private By productCards = By.xpath("//div[@data-id]");

    // searchproduct
    public void searchProduct(String product) {
        wait.waitForVisibility(searchBox);
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }

    // Verify search results page
    public boolean isSearchResultsPageDisplayed() {
        return driver.getCurrentUrl().contains("search");
    }

    // Verify products are displayed
    public boolean areProductsDisplayed() {
        List<?> products = driver.findElements(productCards);
        return products.size() > 0;
    }

    // Verify products match keyword
    public boolean areProductsRelatedToKeyword(String keyword) {

        List<?> products = driver.findElements(productCards);

        for (Object product : products) {
            String text = ((org.openqa.selenium.WebElement) product).getText().toLowerCase();

            if (text.contains(keyword.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
    
    // Click first product and switch to new tab
    public void clickFirstProduct() {

        String parentWindow = driver.getWindowHandle();

        driver.findElements(By.xpath("//div[@data-id]")).get(0).click();

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

}