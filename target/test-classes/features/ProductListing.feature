Feature: Flipkart Product Listing Page Module

  Scenario: Verify product listing page displays multiple products
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    Then multiple products should be displayed

  Scenario: Apply price filter and verify filtered results
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user applies price filter
    Then filtered products should be displayed

  Scenario: Apply brand filter and verify filtered results
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user applies brand filter
    Then filtered products should be displayed

  Scenario: Clear applied filters and verify results reset
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user applies brand filter
    And user clears all filters
    Then multiple products should be displayed

  Scenario: Verify product count changes after applying filters
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user applies price filter
    Then product count should change