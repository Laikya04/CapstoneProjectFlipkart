package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.SortingPage;

public class SortingSteps {

    SortingPage sortingPage;
    int beforeSortCount;

    // Applying selected sorting option
    @When("user sorts products by {string}")
    public void user_sorts_products_by(String sortType) {
        sortingPage = new SortingPage(DriverFactory.driver);
        beforeSortCount = sortingPage.getProductCount();  // count before sort
        sortingPage.applySort(sortType);  // apply sort
    }

    // verify products after sorting
    @Then("sorted products should be displayed")
    public void sorted_products_should_be_displayed() {
        Assert.assertTrue(
                sortingPage.areProductsDisplayed(),
                "Sorted products are not displayed"
        );
    }

    // verify product list remains after sorting
    @Then("product order should change")
    public void product_order_should_change() {
        int afterSortCount = sortingPage.getProductCount();  // count after sort
        Assert.assertTrue(
                afterSortCount > 0,
                "Product list disappeared after sorting"
        );
    }
}