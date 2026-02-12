Feature: Flipkart Navigation Module

  Scenario: Navigate to a category from home page
    Given user launches Flipkart
    When user clicks on "Mobiles" category
    Then category page should be displayed

  Scenario: Verify category page is displayed
    Given user navigates to "Mobiles" category
    Then category page should be displayed

  Scenario: Navigate back to home page using logo
    Given user is on category page
    When user clicks on Flipkart logo
    Then home page should be displayed

  Scenario: Verify navigation between pages works correctly
    Given user launches Flipkart
    When user clicks on "Mobiles" category
    And user clicks on Flipkart logo
    Then home page should be displayed