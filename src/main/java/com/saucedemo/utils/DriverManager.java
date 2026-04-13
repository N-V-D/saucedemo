package com.saucedemo.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * WebDriver lifecycle manager for handling driver initialization and cleanup.
 * Uses ThreadLocal to support parallel test execution.
 * Supports Chrome, Firefox, and Edge browsers via WebDriverManager.
 */
public class DriverManager {

    private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    /**
     * Initializes WebDriver for the specified browser.
     * Browser selection is read from config.properties.
     * 
     * @return initialized WebDriver instance
     */
    public static WebDriver initDriver() {
        String browser = ConfigReader.getBrowser().toLowerCase();
        logger.info("Initializing WebDriver for browser: " + browser);

        WebDriver webDriver;
        boolean headless = ConfigReader.isHeadless();

        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless");
                }
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                chromeOptions.addArguments("--use-fake-ui-for-media-stream");
                webDriver = new ChromeDriver(chromeOptions);
                logger.info("Chrome WebDriver initialized");
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("--headless");
                }
                firefoxOptions.addArguments("--no-sandbox");
                webDriver = new FirefoxDriver(firefoxOptions);
                logger.info("Firefox WebDriver initialized");
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) {
                    edgeOptions.addArguments("--headless");
                }
                edgeOptions.addArguments("--no-sandbox");
                edgeOptions.addArguments("--disable-dev-shm-usage");
                webDriver = new EdgeDriver(edgeOptions);
                logger.info("Edge WebDriver initialized");
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        webDriver.manage().window().maximize();
        driver.set(webDriver);
        logger.info("WebDriver window maximized");
        return webDriver;
    }

    /**
     * Returns the current WebDriver instance from ThreadLocal.
     *
     * @return the WebDriver instance
     * @throws IllegalStateException if driver is not initialized
     */
    public static WebDriver getDriver() {
        WebDriver webDriver = driver.get();
        if (webDriver == null) {
            throw new IllegalStateException("WebDriver is not initialized. Call initDriver() first.");
        }
        return webDriver;
    }

    /**
     * Quits the WebDriver and removes it from ThreadLocal.
     * Should be called in test teardown (@AfterMethod).
     */
    public static void quitDriver() {
        WebDriver webDriver = driver.get();
        if (webDriver != null) {
            webDriver.quit();
            logger.info("WebDriver quit successfully");
            driver.remove();
        }
    }

    /**
     * Clears the ThreadLocal value (without quitting the driver).
     * Used for cleanup in parallel testing scenarios.
     */
    public static void clearDriver() {
        driver.remove();
        logger.debug("ThreadLocal WebDriver cleared");
    }
}
