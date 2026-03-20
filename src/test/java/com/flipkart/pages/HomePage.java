package com.flipkart.pages;

import com.aventstack.extentreports.Status;
import com.flipkart.utils.ExtentManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {

    // Every class gets its own logger — the class name appears in every log line
    private static final Logger log = LogManager.getLogger(HomePage.class);
    private WebDriver driver;

    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    private By loginPopupClose = By.xpath(
            "//button[contains(@class,'_2KpZ6l')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        log.debug("HomePage initialised with PageFactory.");
        // DEBUG level — useful during development, filtered out in CI
    }

    public void navigateTo() {
        log.info("Navigating to https://www.flipkart.com");
        driver.get("https://www.flipkart.com");
        log.info("Page loaded. Title: {}", driver.getTitle());

        // Log the step into ExtentReports too
        ExtentManager.getTest().log(Status.INFO,
                "Navigated to Flipkart. Title: " + driver.getTitle());
    }

    public String getPageTitle() {
        String title = driver.getTitle();
        log.debug("getPageTitle() returned: {}", title);
        return title;
    }

    public boolean isSearchBarVisible() {
        boolean visible = !driver.findElements(By.name("q")).isEmpty();
        log.info("Search bar visible: {}", visible);
        return visible;
    }

    public void closeLoginPopupIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement btn = wait.until(
                    ExpectedConditions.elementToBeClickable(loginPopupClose));
            btn.click();
            log.info("Login popup detected and closed.");
            ExtentManager.getTest().info("Login popup closed.");
        } catch (Exception e) {
            log.debug("No login popup found — continuing.");
        }
    }

    public void searchFor(String product) {
        log.info("Searching for product: '{}'", product);
        closeLoginPopupIfPresent();
        searchBox.clear();
        searchBox.sendKeys(product);
        searchButton.click();
        log.info("Search submitted for: '{}'", product);
        ExtentManager.getTest().log(Status.INFO, "Searched for: " + product);
    }

    public boolean isOnSearchResultsPage() {
        String url = driver.getCurrentUrl();
        boolean onResults = url.contains("search");
        log.info("On search results page: {} (URL: {})", onResults, url);
        return onResults;
    }
}