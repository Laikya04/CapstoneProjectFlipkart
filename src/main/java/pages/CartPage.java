package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private By addToCartBtn = By.xpath("//button[contains(text(),'Add to cart')]");
//  private By cartIcon = By.xpath("//a[contains(@href,'viewcart')]");
    private By cartItems = By.xpath("//div[contains(@class,'cart')]//a");
    private By increaseQtyBtn = By.xpath("//button[text()='+']");
    private By decreaseQtyBtn = By.xpath("//button[text()='−']");
    private By removeBtn = By.xpath("//div[text()='Remove']");
    private By confirmRemoveBtn = By.xpath("//div[text()='Remove']/following::div[text()='Remove'][1]");
    private By emptyCartMsg = By.xpath("//*[contains(text(),'Your cart is empty')]");

    // Add product
    public void addProductToCart() {
        if (driver.findElements(addToCartBtn).size() > 0) {
            driver.findElement(addToCartBtn).click();
        }
    }

    // Open cart page
    public void openCart() {
        driver.get("https://www.flipkart.com/viewcart");
    }

    // Product present
    public boolean isProductAdded() {
        return driver.findElements(cartItems).size() > 0;
    }

    // Increase quantity
    public void increaseQuantity() {
        if (driver.findElements(increaseQtyBtn).size() > 0) {
            driver.findElement(increaseQtyBtn).click();
        }
    }

    // Decrease quantity
    public void decreaseQuantity() {
        if (driver.findElements(decreaseQtyBtn).size() > 0) {
            driver.findElement(decreaseQtyBtn).click();
        }
    }

    // Remove product
    public void removeProduct() {
        if (driver.findElements(removeBtn).size() > 0) {
            driver.findElement(removeBtn).click();
            if (driver.findElements(confirmRemoveBtn).size() > 0) {
                driver.findElement(confirmRemoveBtn).click();
            }
        }
    }

    // Empty cart check
    public boolean isCartEmpty() {
        return driver.findElements(emptyCartMsg).size() > 0;
    }
    
    // cart page
    public boolean isCartPageLoaded() {
        return driver.getCurrentUrl().contains("viewcart");
    }

}