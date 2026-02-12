package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.ProductDetailsPage;
import pages.SearchPage;

public class ProductDetailsSteps {

    ProductDetailsPage detailsPage;
    SearchPage searchPage;

    // Click on first product
    @When("user clicks on a product")
    public void user_clicks_on_a_product() {
        searchPage = new SearchPage(DriverFactory.driver);
        searchPage.clickFirstProduct();

        try {
            Thread.sleep(1500); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Verify navigation to product details page
    @Then("product details page should be displayed")
    public void product_details_page_should_be_displayed() {
        Assert.assertTrue(
                DriverFactory.driver.getCurrentUrl().contains("p/"),
                "Product details page is not displayed"
        );
    }

    // Verify product title
    @Then("product title should be visible")
    public void product_title_should_be_visible() {
        detailsPage = new ProductDetailsPage(DriverFactory.driver);
        Assert.assertTrue(
                detailsPage.isProductTitleDisplayed(),
                "Product title is not displayed"
        );
    }

    // Verify product price
    @Then("product price should be visible")
    public void product_price_should_be_visible() {
        detailsPage = new ProductDetailsPage(DriverFactory.driver);
        Assert.assertTrue(
                detailsPage.isProductPriceDisplayed(),
                "Product price is not displayed"
        );
    }

    // Verify product images
    @Then("product images should be visible")
    public void product_images_should_be_visible() {
        detailsPage = new ProductDetailsPage(DriverFactory.driver);
        Assert.assertTrue(
                detailsPage.areProductImagesDisplayed(),
                "Product images are not displayed"
        );
    }

    // Verify product description
    @Then("product description should be visible")
    public void product_description_should_be_visible() {
        detailsPage = new ProductDetailsPage(DriverFactory.driver);
        Assert.assertTrue(
                detailsPage.isProductDescriptionDisplayed(),
                "Product description is not displayed"
        );
    }
}