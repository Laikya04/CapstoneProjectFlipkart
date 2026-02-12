package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.SearchPage;

public class SearchSteps {

    SearchPage searchPage;

    // Search using valid keyword
    @When("user searches for a valid product {string}")
    public void user_searches_for_valid_product(String product) {
        searchPage = new SearchPage(DriverFactory.driver);
        searchPage.searchProduct(product);
    }

    // Search using invalid keyword
    @When("user searches for an invalid product {string}")
    public void user_searches_for_invalid_product(String product) {
        searchPage = new SearchPage(DriverFactory.driver);
        searchPage.searchProduct(product);
    }

    // Search using special characters
    @When("user searches using special characters {string}")
    public void user_searches_using_special_characters(String characters) {
        searchPage = new SearchPage(DriverFactory.driver);
        searchPage.searchProduct(characters);
    }

    // Verify search results page
    @Then("search results page should be displayed")
    public void search_results_page_should_be_displayed() {
        Assert.assertTrue(
                searchPage.isSearchResultsPageDisplayed(),
                "Search results page is not displayed"
        );
    }

    // Verify products related to keyword
    @Then("products related to {string} should be listed")
    public void products_related_to_keyword_should_be_listed(String keyword) {

        Assert.assertTrue(
                searchPage.areProductsDisplayed(),
                "No products are displayed for the search"
        );

        Assert.assertTrue(
                searchPage.areProductsRelatedToKeyword(keyword),
                "Products are not related to searched keyword: " + keyword
        );
    }
}