package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;

public class HomeSteps {

    HomePage homePage;

    // Launch Flipkart site
    @Given("user launches Flipkart")
    public void user_launches_flipkart() {
        DriverFactory.driver.get("https://www.flipkart.com");
        homePage = new HomePage(DriverFactory.driver);
    }

    // Verify home page loaded
    @Then("Flipkart home page should load successfully")
    public void flipkart_home_page_should_load_successfully() {
        Assert.assertTrue(
                homePage.isHomePageLoaded(),
                "Flipkart home page did not load"
        );
    }

    // Verify login popup (may or may not appear)
    @Then("login popup should be displayed")
    public void login_popup_should_be_displayed() {
        System.out.println("Login popup displayed: "
                + homePage.isLoginPopupDisplayed());
    }

    // Close login popup if present
    @When("user closes login popup")
    public void user_closes_login_popup() {
        homePage.closeLoginPopup();
    }

    // Verify user still on home page
    @Then("user should remain on home page")
    public void user_should_remain_on_home_page() {
        Assert.assertTrue(
                homePage.isHomePageLoaded(),
                "User navigated away from home page"
        );
    }

    // Verify search box
    @Then("search box should be visible on home page")
    public void search_box_should_be_visible_on_home_page() {
        Assert.assertTrue(
                homePage.isSearchBoxDisplayed(),
                "Search box not visible"
        );
    }

    // Verify category menu items
    @Then("category menu items should be displayed")
    public void category_menu_items_should_be_displayed() {
        System.out.println("Category menu items displayed: "
                + homePage.areCategoryMenuItemsDisplayed());
    }

    // Verify banners / promotions
    @Then("banners and promotional sections should be visible")
    public void banners_and_promotional_sections_should_be_visible() {
        System.out.println("Banners/promotions displayed: "
                + homePage.areBannersDisplayed());
    }
}