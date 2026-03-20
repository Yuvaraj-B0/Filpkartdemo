Feature: Flipkart homepage
  As a user
  I want to open the Flipkart website
  So that I can browse products
  Background:
    Given I launch the browser

  # @smoke is a tag — lets you run just this test with: mvn test -Dtags="@smoke"
  @smoke
  Scenario: Homepage title is correct
    When I navigate to Flipkart
    Then the page title should contain "Online Shopping"

  @smoke
  Scenario: Search bar is visible
    When I navigate to Flipkart
    Then the search bar should be visible

  @regression
  Scenario: Search for a product
    When I navigate to Flipkart
    And I search for "laptop"
    Then the search results page should appear