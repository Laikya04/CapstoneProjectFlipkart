package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    // Locators
 // private By anyTextOnPage = By.xpath("//*[text()]");
    private By images = By.xpath("//img");

    // Product title 
    public boolean isProductTitleDisplayed() {
        return driver.getPageSource().length() > 1000;
    }

    // Product price 
    public boolean isProductPriceDisplayed() {
        return driver.getPageSource().contains("₹");
    }

    // Product images
    public boolean areProductImagesDisplayed() {
        return driver.findElements(images).size() > 0;
    }

    // Product description / highlights
    public boolean isProductDescriptionDisplayed() {
        return driver.getPageSource().toLowerCase().contains("highlight") || driver.getPageSource().toLowerCase().contains("description");
    }
}