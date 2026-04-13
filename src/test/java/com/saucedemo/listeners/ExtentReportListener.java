package com.saucedemo.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.saucedemo.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.util.HashMap;
import java.util.Map;

/**
 * ExtentReport listener for HTML report generation.
 * Generates comprehensive HTML test execution reports with screenshots and logs.
 */
public class ExtentReportListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(ExtentReportListener.class);
    private static ExtentReports extentReports;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    /**
     * Initialize ExtentReports when test suite starts.
     * Sets up the HTML report file and configuration.
     *
     * @param context the test context
     */
    @Override
    public void onStart(ITestContext context) {
        synchronized (this) {
            if (extentReports == null) {
                initializeExtentReports();
            }
        }
        logger.info("ExtentReports initialized");
    }

    /**
     * Initialize ExtentReports configuration.
     */
    private static void initializeExtentReports() {
        String reportPath = ConfigReader.getReportPath();
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

        // Configure HTML report
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setReportName("SauceDemo Automation Test Report");
        sparkReporter.config().setDocumentTitle("Test Execution Report");
        sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);

        // Set system information
        extentReports.setSystemInfo("Operating System", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("Browser", ConfigReader.getBrowser());
        extentReports.setSystemInfo("Base URL", ConfigReader.getBaseUrl());
        extentReports.setSystemInfo("Tester Name", System.getProperty("user.name"));

        logger.info("ExtentReports configured with report path: " + reportPath);
    }

    /**
     * Called when a test starts.
     * Creates a new ExtentTest instance for the test.
     *
     * @param result the test result
     */
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription() != null ?
                result.getMethod().getDescription() : "No description available";

        ExtentTest test = extentReports.createTest(testName, description);
        extentTest.set(test);
        logger.debug("ExtentTest created for: " + testName);
    }

    /**
     * Called when a test passes.
     * Logs test as passed in the report.
     *
     * @param result the test result
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.pass("Test Passed");
            logger.debug("Test marked as PASSED in ExtentReport");
        }
    }

    /**
     * Called when a test fails.
     * Logs test as failed and attaches screenshot and exception details.
     *
     * @param result the test result
     */
    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.fail("Test Failed");

            // Add exception details to report
            if (result.getThrowable() != null) {
                test.fail("Exception: " + result.getThrowable().getMessage());
                test.fail(result.getThrowable());
            }

            // Try to attach screenshot
            try {
                Object testInstance = result.getInstance();
                if (testInstance instanceof com.saucedemo.base.BaseTest) {
                    com.saucedemo.base.BaseTest baseTest = (com.saucedemo.base.BaseTest) testInstance;
                    String screenshotPath = baseTest.takeScreenshot(result.getMethod().getMethodName() + "_FAILED");
                    if (screenshotPath != null) {
                        test.addScreenCaptureFromPath(screenshotPath);
                        logger.debug("Screenshot attached to ExtentReport");
                    }
                }
            } catch (Exception e) {
                logger.error("Error attaching screenshot to report: " + e.getMessage());
            }

            logger.debug("Test marked as FAILED in ExtentReport");
        }
    }

    /**
     * Called when a test is skipped.
     * Logs test as skipped in the report.
     *
     * @param result the test result
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.skip("Test Skipped");
            if (result.getThrowable() != null) {
                test.skip("Reason: " + result.getThrowable().getMessage());
            }
            logger.debug("Test marked as SKIPPED in ExtentReport");
        }
    }

    /**
     * Called when all tests in the suite are completed.
     * Flushes and finalizes the ExtentReports.
     *
     * @param context the test context
     */
    @Override
    public void onFinish(ITestContext context) {
        if (extentReports != null) {
            extentReports.flush();
            logger.info("ExtentReport flushed. Report generated at: " + ConfigReader.getReportPath());
        }
        extentTest.remove();
    }
}
