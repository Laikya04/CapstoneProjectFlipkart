package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class SortingPage extends BasePage {

    public SortingPage(WebDriver driver) {
        super(driver);
    }

    private By sortOptions = By.xpath("//div[contains(@class,'_10UF8M')]//div");
    private By productCards = By.xpath("//div[@data-id]");

    // Click sorting option by visible text
    public void applySort(String sortType) {
        List<WebElement> options = driver.findElements(sortOptions);

        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(sortType)) {
                option.click();
                break;
            }
        }
    }

    // Verify products displayed
    public boolean areProductsDisplayed() {
        return driver.findElements(productCards).size() > 0;
    }

    // Get product count
    public int getProductCount() {
        return driver.findElements(productCards).size();
    }
}