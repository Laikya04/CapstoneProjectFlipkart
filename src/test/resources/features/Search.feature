Feature: Flipkart Search Page Module

  Scenario: Search for a product using valid keyword
    Given user launches Flipkart
    When user searches for a valid product "laptop"
    Then search results page should be displayed

  Scenario: Search for a product using invalid keyword
    Given user launches Flipkart
    When user searches for an invalid product "abcdefxyz"
    Then search results page should be displayed

  Scenario: Search for a product using special characters
    Given user launches Flipkart
    When user searches using special characters "@@@###"
    Then search results page should be displayed

  Scenario: Verify search results page is displayed
    Given user launches Flipkart
    When user searches for a valid product "mobile"
    Then search results page should be displayed

  Scenario: Verify products are listed based on search keyword
    Given user launches Flipkart
    When user searches for a valid product "mobile"
    Then products related to "mobile" should be listed