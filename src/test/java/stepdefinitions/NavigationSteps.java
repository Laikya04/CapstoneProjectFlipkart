package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.NavigationPage;

public class NavigationSteps {

    NavigationPage navigation;

    @When("user clicks on {string} category")
    public void user_clicks_on_category(String category) {
        navigation = new NavigationPage(DriverFactory.driver);
        navigation.navigateToMobilesCategory();
    }

    @Given("user navigates to {string} category")
    public void user_navigates_to_category(String category) {
        navigation = new NavigationPage(DriverFactory.driver);
        navigation.navigateToMobilesCategory();
    }

    @Then("category page should be displayed")
    public void category_page_should_be_displayed() {
        Assert.assertTrue(
                navigation.isCategoryPageDisplayed(),
                "Category page not displayed"
        );
    }

    @Given("user is on category page")
    public void user_is_on_category_page() {
        navigation = new NavigationPage(DriverFactory.driver);
        navigation.navigateToMobilesCategory();
    }

    @When("user clicks on Flipkart logo")
    public void user_clicks_on_flipkart_logo() {
        navigation.clickFlipkartLogo();
    }

    @Then("home page should be displayed")
    public void home_page_should_be_displayed() {
        Assert.assertTrue(
                DriverFactory.driver.getCurrentUrl().equals("https://www.flipkart.com/"),
                "Home page not displayed"
        );
    }
}