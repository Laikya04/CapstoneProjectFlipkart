package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ProductListingPage extends BasePage {

    public ProductListingPage(WebDriver driver) {
        super(driver);
    }

    private By productCards = By.xpath("//div[@data-id]");
    private By anyFilter = By.xpath("(//label[contains(@class,'_2iDkf8')])[1]");
    private By clearAll = By.xpath("//span[text()='Clear all']");

    // Count products
    public int getProductCount() {
        return driver.findElements(productCards).size();
    }

    // Verify products shown
    public boolean areProductsDisplayed() {
        return getProductCount() > 0;
    }

    // Apply any available filter
    public void applyAnyFilter() {
        List<WebElement> filters = driver.findElements(anyFilter);
        if (!filters.isEmpty()) {
            filters.get(0).click();
        }
    }

    // Clear filters if visible
    public void clearFiltersIfPresent() {
        List<WebElement> clear = driver.findElements(clearAll);
        if (!clear.isEmpty()) {
            clear.get(0).click();
        }
    }
}