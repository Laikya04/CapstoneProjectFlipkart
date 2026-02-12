Feature: Flipkart Sorting Page Module

  Scenario: Sort products by Price Low to High
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user sorts products by "Price -- Low to High"
    Then sorted products should be displayed

  Scenario: Sort products by Price High to Low
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user sorts products by "Price -- High to Low"
    Then sorted products should be displayed

  Scenario: Sort products by Popularity
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user sorts products by "Popularity"
    Then sorted products should be displayed

  Scenario: Verify sorting reflects correctly in product list
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    And user sorts products by "Price -- Low to High"
    Then product order should change