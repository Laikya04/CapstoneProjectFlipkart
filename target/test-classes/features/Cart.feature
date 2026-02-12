Feature: Flipkart Cart Module

  Scenario: Add product to cart from product details page
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user clicks on a product
    And user adds product to cart
    Then cart page should be displayed

  Scenario: Verify product is added to cart successfully
    Given user is on cart page
    Then product should be added to cart successfully

  Scenario: Verify cart item count is updated
    Given user is on cart page
    Then cart item count should be updated

  Scenario: Increase product quantity in cart
    Given user is on cart page
    When user increases product quantity
    Then product quantity should increase

  Scenario: Decrease product quantity in cart
    Given user is on cart page
    When user decreases product quantity
    Then product quantity should decrease

  Scenario: Remove product from cart
    Given user is on cart page
    When user removes product from cart
    Then cart should be empty

  Scenario: Verify empty cart message is displayed
    Given cart is empty
    Then empty cart message should be visible