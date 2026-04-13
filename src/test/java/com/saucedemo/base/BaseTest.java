package com.saucedemo.base;

import com.saucedemo.utils.ConfigReader;
import com.saucedemo.utils.DriverManager;
import com.saucedemo.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

/**
 * Base test class containing common setup and teardown methods for all tests.
 * Handles WebDriver initialization, browser configuration, and test cleanup.
 * All test classes should extend this class.
 */
public class BaseTest {

    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    /**
     * Setup before all test methods in the class.
     * Initializes ExtentReports and logging.
     */
    @BeforeClass
    public void beforeClass() {
        logger.info("========================================");
        logger.info("Starting test execution");
        logger.info("Browser: " + ConfigReader.getBrowser());
        logger.info("Base URL: " + ConfigReader.getBaseUrl());
        logger.info("========================================");
    }

    /**
     * Setup before each test method.
     * Initializes WebDriver, navigates to base URL, and maximizes window.
     */
    @BeforeMethod
    public void beforeMethod() {
        String testName = "Test Method";
        try {
            testName = this.getClass().getSimpleName();
        } catch (Exception e) {
            logger.debug("Could not get test class name");
        }
        logger.info("Starting test: " + testName);

        driver = DriverManager.initDriver();
        driver.navigate().to(ConfigReader.getBaseUrl());
        logger.info("Navigated to URL: " + ConfigReader.getBaseUrl());
    }

    /**
     * Cleanup after each test method.
     * Quits the WebDriver and captures screenshot on failure.
     * The failure is handled by the TestListener, but we quit the driver here.
     */
    @AfterMethod
    public void afterMethod() {
        try {
            if (driver != null) {
                DriverManager.quitDriver();
                logger.info("WebDriver quit successfully");
            }
        } catch (Exception e) {
            logger.error("Error during test cleanup: " + e.getMessage(), e);
        }
        logger.info("Test execution completed");
    }

    /**
     * Cleanup after all test methods in the class.
     */
    @AfterClass
    public void afterClass() {
        logger.info("Test class execution completed");
    }

    /**
     * Gets the current WebDriver instance.
     *
     * @return the WebDriver instance
     */
    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    /**
     * Takes a screenshot for the current test.
     * Useful for manual screenshot capture during tests.
     *
     * @param screenshotName the name for the screenshot file
     * @return the file path of the screenshot
     */
    protected String takeScreenshot(String screenshotName) {
        logger.debug("Taking screenshot: " + screenshotName);
        return ScreenshotUtils.takeScreenshot(driver, screenshotName);
    }
}
