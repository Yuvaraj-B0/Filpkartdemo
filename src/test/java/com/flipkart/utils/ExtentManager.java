package com.flipkart.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    private ExtentManager() {}

    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(
                    "target/reports/ExtentReport.html");
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("Flipkart Test Report");
            spark.config().setReportName("Flipkart BDD Automation Results");
            spark.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");
            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Application", "Flipkart");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser",
                    System.getProperty("browser", "Chrome"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version",
                    System.getProperty("java.version"));
        }
        return extent;
    }
    public static void startTest(String testName, String description) {
        ExtentTest test = getInstance().createTest(testName, description);
        testThread.set(test);   // store for this thread/scenario
    }
    public static ExtentTest getTest() {
        return testThread.get();
    }
    public static void flushReports() {
        if (extent != null) {
            extent.flush();
        }
    }


}
