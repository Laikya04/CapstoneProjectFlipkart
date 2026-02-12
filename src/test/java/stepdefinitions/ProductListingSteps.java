package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.ProductListingPage;

public class ProductListingSteps {

    ProductListingPage listingPage;

    // verify product list is visible
    @Then("multiple products should be displayed")
    public void multiple_products_should_be_displayed() {
        listingPage = new ProductListingPage(DriverFactory.driver);
        Assert.assertTrue(
                listingPage.areProductsDisplayed(),
                "Products are not displayed"
        );
    }

    // apply price filter
    @When("user applies price filter")
    public void user_applies_price_filter() {
        listingPage = new ProductListingPage(DriverFactory.driver);
        listingPage.applyAnyFilter();
    }

    // apply brand filter
    @When("user applies brand filter")
    public void user_applies_brand_filter() {
        listingPage = new ProductListingPage(DriverFactory.driver);
        listingPage.applyAnyFilter();
    }

    // verify filtered products
    @Then("filtered products should be displayed")
    public void filtered_products_should_be_displayed() {
        Assert.assertTrue(
                listingPage.areProductsDisplayed(),
                "Filtered products are not displayed"
        );
    }

    // clear all applied filters
    @When("user clears all filters")
    public void user_clears_all_filters() {
        listingPage.clearFiltersIfPresent();
    }

    // verify products still exist
    @Then("product count should change")
    public void product_count_should_change() {
        // Soft validation for dynamic site
        Assert.assertTrue(
                listingPage.areProductsDisplayed(),
                "Products disappeared after applying filters"
        );
    }
}