package com.saucedemo.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration reader for loading and accessing application properties.
 * Uses singleton pattern to load config.properties file once.
 */
public class ConfigReader {

    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";

    static {
        loadProperties();
    }

    /**
     * Loads properties from config.properties file.
     * Called once during class initialization.
     */
    private static void loadProperties() {
        properties = new Properties();
        try {
            File configFile = new File(CONFIG_FILE_PATH);
            FileInputStream fis = new FileInputStream(configFile);
            properties.load(fis);
            fis.close();
            logger.info("Configuration loaded successfully from: " + CONFIG_FILE_PATH);
        } catch (IOException e) {
            logger.error("Error loading configuration file: " + e.getMessage(), e);
            throw new RuntimeException("Failed to load config.properties: " + e.getMessage());
        }
    }

    /**
     * Gets a property value by key.
     *
     * @param key the property key
     * @return the property value, or null if not found
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property not found: " + key);
        }
        return value;
    }

    /**
     * Gets the browser type from config.
     *
     * @return the browser name (chrome, firefox, edge)
     */
    public static String getBrowser() {
        return getProperty("browser");
    }

    /**
     * Gets the base URL of the application.
     *
     * @return the base URL
     */
    public static String getBaseUrl() {
        return getProperty("baseUrl");
    }

    /**
     * Gets the implicit wait timeout in seconds.
     *
     * @return implicit wait time
     */
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicitWait"));
    }

    /**
     * Gets the explicit wait timeout in seconds.
     *
     * @return explicit wait time
     */
    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicitWait"));
    }

    /**
     * Gets the standard user username.
     *
     * @return standard user username
     */
    public static String getStandardUser() {
        return getProperty("standardUser");
    }

    /**
     * Gets the locked user username.
     *
     * @return locked user username
     */
    public static String getLockedUser() {
        return getProperty("lockedUser");
    }

    /**
     * Gets the problem user username.
     *
     * @return problem user username
     */
    public static String getProblemUser() {
        return getProperty("problemUser");
    }

    /**
     * Gets the performance user username.
     *
     * @return performance user username
     */
    public static String getPerformanceUser() {
        return getProperty("performanceUser");
    }

    /**
     * Gets the password for all test users.
     *
     * @return the password
     */
    public static String getPassword() {
        return getProperty("password");
    }

    /**
     * Gets the report path for ExtentReports.
     *
     * @return the report file path
     */
    public static String getReportPath() {
        return getProperty("reportPath");
    }

    /**
     * Gets the screenshot directory path.
     *
     * @return the screenshot directory path
     */
    public static String getScreenshotPath() {
        return getProperty("screenshotPath");
    }

    /**
     * Checks if headless mode is enabled.
     *
     * @return true if headless is enabled, false otherwise
     */
    public static boolean isHeadless() {
        String headless = getProperty("headless");
        return headless != null && headless.equalsIgnoreCase("true");
    }
}
