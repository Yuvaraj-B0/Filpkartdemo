package com.flipkart.stepdefinitions;

import com.aventstack.extentreports.Status;
import com.flipkart.utils.DriverManager;
import com.flipkart.utils.ExtentManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {

    // This is how you get a logger in any class.
    // The class name is passed so Log4j knows which class the message came from.
    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before
    public void beforeScenario(Scenario scenario) {
        log.info("======================================================");
        log.info("STARTING scenario: {}", scenario.getName());
        // {} is a placeholder — Log4j substitutes the value efficiently.
        // Why not string concatenation? Because "STARTING: " + name
        // builds a string even if INFO logging is disabled. {} is lazy.
        log.info("Tags: {}", scenario.getSourceTagNames());
        log.info("======================================================");

        // Create a test node in ExtentReports for this scenario.
        // The scenario name becomes the test title in the report.
        ExtentManager.startTest(
                scenario.getName(),
                "Tags: " + scenario.getSourceTagNames()
        );
    }

    @After
    public void afterScenario(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();

        if (scenario.isFailed()) {
            log.error("SCENARIO FAILED: {}", scenario.getName());

            // Log failure to ExtentReports with red status
            ExtentManager.getTest().fail("Scenario failed: " + scenario.getName());

            // Capture screenshot and attach to BOTH the Cucumber report
            // and the ExtentReports HTML report
            if (driver != null) {
                try {
                    byte[] screenshot = ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BYTES);

                    // Attach to Cucumber's own report
                    scenario.attach(screenshot, "image/png", "Failure Screenshot");

                    // Attach to ExtentReports as a Base64 image
                    String base64 = ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BASE64);
                    ExtentManager.getTest()
                            .addScreenCaptureFromBase64String(base64, "Failure Screenshot");

                    log.info("Screenshot captured and attached to report.");
                } catch (Exception e) {
                    log.warn("Could not capture screenshot: {}", e.getMessage());
                }
            }
        } else {
            log.info("SCENARIO PASSED: {}", scenario.getName());
            ExtentManager.getTest().pass("Scenario passed.");
        }

        // Always close the browser after every scenario
        DriverManager.quitDriver();
        log.info("Browser closed after scenario: {}", scenario.getName());
    }

    // @AfterAll runs ONCE after every scenario in the entire suite has finished.
    // This is the right place to flush (write) the ExtentReports HTML file.
    // Why not in @After? Because @After runs per scenario — if you flushed there,
    // later scenarios would overwrite the file each time.
    @AfterAll
    public static void afterAllScenarios() {
        ExtentManager.flushReports();
        log.info("ExtentReports flushed — report written to target/reports/ExtentReport.html");
    }
}