package com.flipkart.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/FlipkartHome.feature",


        glue = "com.flipkart.stepdefinitions",

        tags = "@smoke",
        plugin = {
                "pretty",                                         // readable console output
                "html:target/reports/cucumber-report.html",       // HTML report you can open
                "json:target/reports/cucumber-report.json"        // for CI tools
        },

        monochrome = true
)

public class FlipkartTestRunner extends AbstractTestNGCucumberTests {

        @DataProvider(parallel = false)
        @Override
        public Object[][] scenarios() {
                return super.scenarios();
        }


}
