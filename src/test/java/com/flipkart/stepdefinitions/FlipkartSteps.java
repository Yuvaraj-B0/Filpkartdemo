package com.flipkart.stepdefinitions;

import com.aventstack.extentreports.Status;
import com.flipkart.pages.HomePage;
import com.flipkart.utils.DriverManager;
import com.flipkart.utils.ExtentManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class FlipkartSteps {

    private static final Logger log = LogManager.getLogger(FlipkartSteps.class);
    private WebDriver driver;
    private HomePage homePage;

    @Given("I launch the browser")
    public void iLaunchTheBrowser() {
        log.info("Step: I launch the browser");
        DriverManager.initDriver();
        driver   = DriverManager.getDriver();
        homePage = new HomePage(driver);
        ExtentManager.getTest().pass("Browser launched successfully.");
    }

    @When("I navigate to Flipkart")
    public void iNavigateToFlipkart() {
        log.info("Step: I navigate to Flipkart");
        homePage.navigateTo();
        ExtentManager.getTest().pass("Navigated to Flipkart.");
    }

    @When("I search for {string}")
    public void iSearchFor(String product) {
        log.info("Step: I search for '{}'", product);
        homePage.searchFor(product);
        ExtentManager.getTest().pass("Searched for: " + product);
    }

    @Then("the page title should contain {string}")
    public void pageTitleShouldContain(String expected) {
        log.info("Step: verifying title contains '{}'", expected);
        String actual = homePage.getPageTitle();
        try {
            Assert.assertTrue(actual.contains(expected),
                    "Expected title to contain '" + expected +
                            "' but was: '" + actual + "'");
            log.info("Title assertion passed. Actual: '{}'", actual);
            ExtentManager.getTest().pass("Title contains: " + expected);
        } catch (AssertionError e) {
            log.error("Title assertion FAILED. Expected: '{}', Actual: '{}'",
                    expected, actual);
            ExtentManager.getTest().fail(e.getMessage());
            throw e;   // re-throw so TestNG marks the step as failed
        }
    }

    @Then("the search bar should be visible")
    public void searchBarShouldBeVisible() {
        log.info("Step: verifying search bar is visible");
        try {
            Assert.assertTrue(homePage.isSearchBarVisible(),
                    "Search bar is not visible!");
            ExtentManager.getTest().pass("Search bar is visible.");
        } catch (AssertionError e) {
            log.error("Search bar not visible!");
            ExtentManager.getTest().fail("Search bar not visible.");
            throw e;
        }
    }

    @Then("the search results page should appear")
    public void searchResultsShouldAppear() {
        log.info("Step: verifying search results page loaded");
        try {
            Assert.assertTrue(homePage.isOnSearchResultsPage(),
                    "Not on search results page. URL: " + driver.getCurrentUrl());
            ExtentManager.getTest().pass("Search results page loaded.");
        } catch (AssertionError e) {
            log.error("Search results page not loaded. URL: {}",
                    driver.getCurrentUrl());
            ExtentManager.getTest().fail(e.getMessage());
            throw e;
        }
    }
}