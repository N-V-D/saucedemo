package com.saucedemo.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.TimeoutException;

/**
 * Utility class for implementing explicit waits in Selenium WebDriver.
 * Replaces implicit waits for better control over element waiting conditions.
 */
public class WaitUtils {

    private static final Logger logger = LogManager.getLogger(WaitUtils.class);

    /**
     * Waits for an element to be visible (displayed and in DOM).
     *
     * @param driver the WebDriver instance
     * @param locator the By locator of the element
     * @param timeoutSeconds timeout in seconds
     * @return the visible WebElement
     */
    public static WebElement waitForVisibility(WebDriver driver, By locator, int timeoutSeconds) {
        logger.debug("Waiting for element visibility: " + locator + " (timeout: " + timeoutSeconds + "s)");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            logger.debug("Element found and is visible: " + locator);
            return element;
        } catch (TimeoutException e) {
            logger.error("Timeout waiting for element visibility: " + locator);
            throw new TimeoutException("Element not visible within " + timeoutSeconds + " seconds: " + locator);
        }
    }

    /**
     * Waits for an element to be clickable (visible and enabled).
     *
     * @param driver the WebDriver instance
     * @param locator the By locator of the element
     * @param timeoutSeconds timeout in seconds
     * @return the clickable WebElement
     */
    public static WebElement waitForClickability(WebDriver driver, By locator, int timeoutSeconds) {
        logger.debug("Waiting for element clickability: " + locator + " (timeout: " + timeoutSeconds + "s)");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            logger.debug("Element is clickable: " + locator);
            return element;
        } catch (TimeoutException e) {
            logger.error("Timeout waiting for element clickability: " + locator);
            throw new TimeoutException("Element not clickable within " + timeoutSeconds + " seconds: " + locator);
        }
    }

    /**
     * Waits for text to be present in an element.
     *
     * @param driver the WebDriver instance
     * @param element the WebElement to check
     * @param text the text to wait for
     * @param timeoutSeconds timeout in seconds
     * @return true if text is present within timeout
     */
    public static boolean waitForTextToBePresentInElement(WebDriver driver, WebElement element, String text, int timeoutSeconds) {
        logger.debug("Waiting for text in element: '" + text + "' (timeout: " + timeoutSeconds + "s)");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            boolean result = wait.until(ExpectedConditions.textToBePresentInElement(element, text));
            logger.debug("Text found in element: '" + text + "'");
            return result;
        } catch (TimeoutException e) {
            logger.warn("Timeout waiting for text in element: '" + text + "'");
            return false;
        }
    }

    /**
     * Waits for the URL to contain a specific string.
     *
     * @param driver the WebDriver instance
     * @param partialUrl the partial URL string to wait for
     * @param timeoutSeconds timeout in seconds
     * @return true if URL contains the partial string
     */
    public static boolean waitForUrlToContain(WebDriver driver, String partialUrl, int timeoutSeconds) {
        logger.debug("Waiting for URL to contain: '" + partialUrl + "' (timeout: " + timeoutSeconds + "s)");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            boolean result = wait.until(ExpectedConditions.urlContains(partialUrl));
            logger.debug("URL now contains: '" + partialUrl + "'");
            return result;
        } catch (TimeoutException e) {
            logger.warn("Timeout waiting for URL to contain: '" + partialUrl + "'");
            return false;
        }
    }

    /**
     * Waits for an element to become invisible (not displayed in DOM).
     *
     * @param driver the WebDriver instance
     * @param locator the By locator of the element
     * @param timeoutSeconds timeout in seconds
     * @return true if element becomes invisible
     */
    public static boolean waitForInvisibility(WebDriver driver, By locator, int timeoutSeconds) {
        logger.debug("Waiting for element invisibility: " + locator + " (timeout: " + timeoutSeconds + "s)");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            boolean result = wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            logger.debug("Element is now invisible: " + locator);
            return result;
        } catch (TimeoutException e) {
            logger.warn("Timeout waiting for element invisibility: " + locator);
            return false;
        }
    }

    /**
     * Fluent wait implementation with custom polling interval.
     *
     * @param driver the WebDriver instance
     * @param locator the By locator of the element
     * @param timeoutSec overall timeout in seconds
     * @param pollingSec polling interval in seconds
     * @return the WebElement if found
     */
    public static WebElement fluentWait(WebDriver driver, By locator, int timeoutSec, int pollingSec) {
        logger.debug("Fluent wait for element: " + locator + " (timeout: " + timeoutSec + "s, polling: " + pollingSec + "s)");
        try {
            FluentWait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutSec))
                    .pollingEvery(Duration.ofSeconds(pollingSec))
                    .ignoring(NoSuchElementException.class);

            WebElement element = wait.until(driver1 -> driver1.findElement(locator));
            logger.debug("Element found using fluent wait: " + locator);
            return element;
        } catch (TimeoutException e) {
            logger.error("Fluent wait timeout for element: " + locator);
            throw new TimeoutException("Element not found using fluent wait within " + timeoutSec + " seconds: " + locator);
        }
    }

    /**
     * Waits for element presence in DOM (without checking visibility).
     *
     * @param driver the WebDriver instance
     * @param locator the By locator of the element
     * @param timeoutSeconds timeout in seconds
     * @return the WebElement
     */
    public static WebElement waitForPresence(WebDriver driver, By locator, int timeoutSeconds) {
        logger.debug("Waiting for element presence in DOM: " + locator + " (timeout: " + timeoutSeconds + "s)");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            logger.debug("Element present in DOM: " + locator);
            return element;
        } catch (TimeoutException e) {
            logger.error("Timeout waiting for element presence: " + locator);
            throw new TimeoutException("Element not present in DOM within " + timeoutSeconds + " seconds: " + locator);
        }
    }
}
