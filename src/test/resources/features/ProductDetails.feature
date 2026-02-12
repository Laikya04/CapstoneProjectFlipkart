Feature: Flipkart Product Details Page Module

  Scenario: Navigate to product details page
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user clicks on a product
    Then product details page should be displayed

  Scenario: Verify product title is displayed
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user clicks on a product
    Then product title should be visible

  Scenario: Verify product price is displayed
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user clicks on a product
    Then product price should be visible

  Scenario: Verify product images are displayed
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user clicks on a product
    Then product images should be visible

  Scenario: Verify product description section is visible
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user clicks on a product
    Then product description should be visible