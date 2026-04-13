package com.saucedemo.utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class for capturing and saving screenshots during test execution.
 * Screenshots are automatically saved on test failure for debugging purposes.
 */
public class ScreenshotUtils {

    private static final Logger logger = LogManager.getLogger(ScreenshotUtils.class);

    /**
     * Takes a screenshot and saves it to the configured screenshot directory.
     *
     * @param driver the WebDriver instance
     * @param testName the name of the test (used for filename)
     * @return the file path where screenshot was saved
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            String screenshotPath = ConfigReader.getScreenshotPath();
            File screenshotDir = new File(screenshotPath);

            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
                logger.debug("Screenshot directory created: " + screenshotPath);
            }

            String timestamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String fullPath = screenshotPath + fileName;

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(fullPath);
            FileUtils.copyFile(srcFile, destFile);

            logger.info("Screenshot captured: " + fullPath);
            return fullPath;
        } catch (IOException e) {
            logger.error("Error capturing screenshot: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Takes a screenshot with automatic timestamp generation.
     * Simpler version without test name parameter.
     *
     * @param driver the WebDriver instance
     * @return the file path where screenshot was saved
     */
    public static String takeScreenshot(WebDriver driver) {
        return takeScreenshot(driver, "screenshot");
    }

    /**
     * Cleans up old screenshot files to prevent storage bloat.
     * Removes screenshots older than specified days.
     *
     * @param screenshotDir the directory containing screenshots
     * @param ageInDays age threshold in days (files older than this will be deleted)
     */
    public static void cleanupOldScreenshots(String screenshotDir, int ageInDays) {
        try {
            File dir = new File(screenshotDir);
            if (!dir.exists()) {
                return;
            }

            long now = System.currentTimeMillis();
            long ageInMillis = ageInDays * 24 * 60 * 60 * 1000L;

            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.lastModified() < (now - ageInMillis)) {
                        if (file.delete()) {
                            logger.debug("Deleted old screenshot: " + file.getName());
                        }
                    }
                }
            }
            logger.info("Screenshot cleanup completed");
        } catch (Exception e) {
            logger.error("Error cleaning up screenshots: " + e.getMessage(), e);
        }
    }
}
