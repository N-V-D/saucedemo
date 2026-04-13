package com.saucedemo.listeners;

import com.saucedemo.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Test listener for capturing test execution events.
 * Logs test status, captures screenshots on failure, and provides execution summary.
 */
public class TestListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    /**
     * Invoked when test execution starts.
     * Logs the test method name and description.
     *
     * @param result the test result object
     */
    @Override
    public void onTestStart(ITestResult result) {
        logger.info("========================================");
        logger.info("TEST STARTED: " + result.getMethod().getMethodName());
        String description = result.getMethod().getDescription();
        if (description != null && !description.isEmpty()) {
            logger.info("Description: " + description);
        }
        logger.info("========================================");
    }

    /**
     * Invoked when test execution succeeds.
     * Logs the test pass status.
     *
     * @param result the test result object
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("✓ TEST PASSED: " + result.getMethod().getMethodName());
        logger.info("Execution time: " + (result.getEndMillis() - result.getStartMillis()) + "ms");
    }

    /**
     * Invoked when test execution fails.
     * Logs the failure, captures screenshot, and logs the exception.
     *
     * @param result the test result object
     */
    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("✗ TEST FAILED: " + result.getMethod().getMethodName());
        logger.error("Error: " + result.getThrowable());

        // Capture screenshot on failure
        try {
            Object driver = result.getTestInstance();
            if (driver != null && driver instanceof com.saucedemo.base.BaseTest) {
                WebDriver webDriver = ((com.saucedemo.base.BaseTest) driver).getDriver();
                if (webDriver != null) {
                    String screenshotPath = ScreenshotUtils.takeScreenshot(
                            webDriver,
                            result.getMethod().getMethodName() + "_FAILED"
                    );
                    logger.info("Screenshot captured: " + screenshotPath);
                }
            }
        } catch (Exception e) {
            logger.error("Error capturing screenshot: " + e.getMessage());
        }

        if (result.getThrowable() != null) {
            logger.error("Exception details:", result.getThrowable());
        }
    }

    /**
     * Invoked when test execution is skipped.
     * Logs the skip status and reason if available.
     *
     * @param result the test result object
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("⊝ TEST SKIPPED: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            logger.warn("Reason: " + result.getThrowable().getMessage());
        }
    }

    /**
     * Invoked when test fails but within a success percentage.
     * Logs the failure but indicates it's acceptable.
     *
     * @param result the test result object
     */
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        logger.warn("Test failed but within success percentage: " + result.getMethod().getMethodName());
    }

    /**
     * Invoked when all test methods are completed.
     * Provides a summary of test execution results.
     *
     * @param context the test context containing all test results
     */
    @Override
    public void onFinish(org.testng.ITestContext context) {
        int passedCount = context.getPassedTests().size();
        int failedCount = context.getFailedTests().size();
        int skippedCount = context.getSkippedTests().size();
        int totalCount = passedCount + failedCount + skippedCount;

        logger.info("========================================");
        logger.info("TEST EXECUTION SUMMARY");
        logger.info("========================================");
        logger.info("Total Tests: " + totalCount);
        logger.info("Passed: " + passedCount);
        logger.info("Failed: " + failedCount);
        logger.info("Skipped: " + skippedCount);

        if (failedCount == 0) {
            logger.info("✓ ALL TESTS PASSED!");
        } else {
            logger.error("✗ " + failedCount + " TEST(S) FAILED");
        }

        logger.info("Total Execution Time: " + (context.getEndDate().getTime() - context.getStartDate().getTime()) + "ms");
        logger.info("========================================");
    }
}
