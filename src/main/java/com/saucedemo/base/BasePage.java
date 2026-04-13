package com.saucedemo.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.interactions.Actions;
import com.saucedemo.utils.WaitUtils;
import com.saucedemo.constants.AppConstants;

/**
 * Base page class containing common methods for all page objects.
 * Provides reusable functionality for element interactions and navigation.
 * All page classes should extend this class.
 */
public class BasePage {

    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BasePage.class);

    /**
     * Constructor for BasePage.
     * Initializes WebDriver and PageFactory elements.
     *
     * @param driver the WebDriver instance
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        logger.debug("BasePage initialized with WebDriver");
    }

    /**
     * Clicks on the specified element.
     *
     * @param locator the By locator of the element to click
     */
    protected void click(By locator) {
        logger.debug("Clicking on element: " + locator);
        WebElement element = WaitUtils.waitForClickability(driver, locator, AppConstants.MEDIUM_WAIT);
        element.click();
    }

    /**
     * Clicks on a WebElement directly.
     *
     * @param element the WebElement to click
     */
    protected void click(WebElement element) {
        logger.debug("Clicking on WebElement");
        WaitUtils.waitForClickability(driver, By.xpath("//*"), AppConstants.SHORT_WAIT);
        element.click();
    }

    /**
     * Types text into an element.
     *
     * @param locator the By locator of the element
     * @param text the text to type
     */
    protected void type(By locator, String text) {
        logger.debug("Typing into element: " + locator + ", text: " + text);
        WebElement element = WaitUtils.waitForVisibility(driver, locator, AppConstants.MEDIUM_WAIT);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Types text into a WebElement directly.
     *
     * @param element the WebElement to type into
     * @param text the text to type
     */
    protected void type(WebElement element, String text) {
        logger.debug("Typing text into WebElement");
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Gets the text content of an element.
     *
     * @param locator the By locator of the element
     * @return the text content
     */
    protected String getText(By locator) {
        logger.debug("Getting text from element: " + locator);
        WebElement element = WaitUtils.waitForVisibility(driver, locator, AppConstants.MEDIUM_WAIT);
        return element.getText();
    }

    /**
     * Gets the text of a WebElement directly.
     *
     * @param element the WebElement to get text from
     * @return the text content
     */
    protected String getText(WebElement element) {
        logger.debug("Getting text from WebElement");
        return element.getText();
    }

    /**
     * Checks if an element is displayed on the page.
     *
     * @param locator the By locator of the element
     * @return true if element is displayed, false otherwise
     */
    protected boolean isDisplayed(By locator) {
        logger.debug("Checking if element is displayed: " + locator);
        try {
            WebElement element = WaitUtils.waitForVisibility(driver, locator, AppConstants.SHORT_WAIT);
            return element.isDisplayed();
        } catch (Exception e) {
            logger.warn("Element not displayed: " + locator);
            return false;
        }
    }

    /**
     * Checks if a WebElement is displayed.
     *
     * @param element the WebElement to check
     * @return true if element is displayed, false otherwise
     */
    protected boolean isDisplayed(WebElement element) {
        logger.debug("Checking if WebElement is displayed");
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            logger.warn("WebElement not displayed");
            return false;
        }
    }

    /**
     * Checks if an element is enabled.
     *
     * @param locator the By locator of the element
     * @return true if element is enabled, false otherwise
     */
    protected boolean isEnabled(By locator) {
        logger.debug("Checking if element is enabled: " + locator);
        try {
            WebElement element = WaitUtils.waitForVisibility(driver, locator, AppConstants.SHORT_WAIT);
            return element.isEnabled();
        } catch (Exception e) {
            logger.warn("Element not enabled: " + locator);
            return false;
        }
    }

    /**
     * Checks if a WebElement is enabled.
     *
     * @param element the WebElement to check
     * @return true if element is enabled, false otherwise
     */
    protected boolean isEnabled(WebElement element) {
        logger.debug("Checking if WebElement is enabled");
        try {
            return element.isEnabled();
        } catch (Exception e) {
            logger.warn("WebElement not enabled");
            return false;
        }
    }

    /**
     * Gets the attribute value of an element.
     *
     * @param locator the By locator of the element
     * @param attributeName the name of the attribute
     * @return the attribute value
     */
    protected String getAttribute(By locator, String attributeName) {
        logger.debug("Getting attribute '" + attributeName + "' from element: " + locator);
        WebElement element = WaitUtils.waitForVisibility(driver, locator, AppConstants.MEDIUM_WAIT);
        return element.getAttribute(attributeName);
    }

    /**
     * Gets the attribute value from a WebElement.
     *
     * @param element the WebElement
     * @param attributeName the name of the attribute
     * @return the attribute value
     */
    protected String getAttribute(WebElement element, String attributeName) {
        logger.debug("Getting attribute '" + attributeName + "' from WebElement");
        return element.getAttribute(attributeName);
    }

    /**
     * Selects an option from a dropdown by visible text.
     *
     * @param dropdownLocator the By locator of the dropdown
     * @param optionText the visible text of the option to select
     */
    protected void selectDropdownByText(By dropdownLocator, String optionText) {
        logger.debug("Selecting dropdown option: " + optionText);
        click(dropdownLocator);
        By optionLocator = By.xpath("//*[contains(text(), '" + optionText + "')]");
        click(optionLocator);
    }

    /**
     * Hovers over an element.
     *
     * @param locator the By locator of the element
     */
    protected void hoverOver(By locator) {
        logger.debug("Hovering over element: " + locator);
        WebElement element = WaitUtils.waitForVisibility(driver, locator, AppConstants.MEDIUM_WAIT);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    /**
     * Hovers over a WebElement.
     *
     * @param element the WebElement to hover over
     */
    protected void hoverOver(WebElement element) {
        logger.debug("Hovering over WebElement");
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    /**
     * Scrolls to an element and makes it visible.
     *
     * @param locator the By locator of the element
     */
    protected void scrollToElement(By locator) {
        logger.debug("Scrolling to element: " + locator);
        WebElement element = WaitUtils.waitForPresence(driver, locator, AppConstants.MEDIUM_WAIT);
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Scrolls to a WebElement.
     *
     * @param element the WebElement to scroll to
     */
    protected void scrollToElement(WebElement element) {
        logger.debug("Scrolling to WebElement");
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Executes JavaScript code.
     *
     * @param script the JavaScript code to execute
     * @param args arguments for the script
     * @return the result of script execution
     */
    protected Object executeScript(String script, Object... args) {
        logger.debug("Executing JavaScript");
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        return executor.executeScript(script, args);
    }

    /**
     * Gets the current page title.
     *
     * @return the page title
     */
    protected String getPageTitle() {
        String title = driver.getTitle();
        logger.debug("Current page title: " + title);
        return title;
    }

    /**
     * Gets the current page URL.
     *
     * @return the current URL
     */
    protected String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        logger.debug("Current page URL: " + url);
        return url;
    }

    /**
     * Waits for the page title to match the expected value.
     *
     * @param expectedTitle the expected page title
     * @return true if title matches within timeout
     */
    protected boolean waitForPageTitle(String expectedTitle) {
        logger.debug("Waiting for page title: " + expectedTitle);
        WaitUtils.waitForUrlToContain(driver, expectedTitle, AppConstants.MEDIUM_WAIT);
        return getPageTitle().equals(expectedTitle);
    }

    /**
     * Refreshes the current page.
     */
    protected void refreshPage() {
        logger.debug("Refreshing page");
        driver.navigate().refresh();
    }

    /**
     * Goes back to the previous page.
     */
    protected void goBack() {
        logger.debug("Going back to previous page");
        driver.navigate().back();
    }

    /**
     * Goes forward to the next page.
     */
    protected void goForward() {
        logger.debug("Going forward to next page");
        driver.navigate().forward();
    }

    /**
     * Checks if an element exists on the page.
     *
     * @param locator the By locator of the element
     * @return true if element exists, false otherwise
     */
    protected boolean elementExists(By locator) {
        logger.debug("Checking if element exists: " + locator);
        try {
            WaitUtils.waitForPresence(driver, locator, AppConstants.SHORT_WAIT);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Waits for an element to be visible on the page.
     *
     * @param locator the By locator of the element
     * @param timeoutSeconds timeout in seconds
     */
    protected void waitForVisibility(By locator, int timeoutSeconds) {
        logger.debug("Waiting for visibility: " + locator);
        WaitUtils.waitForVisibility(driver, locator, timeoutSeconds);
    }

    /**
     * Waits for an element to be clickable.
     *
     * @param locator the By locator of the element
     * @param timeoutSeconds timeout in seconds
     */
    protected void waitForClickability(By locator, int timeoutSeconds) {
        logger.debug("Waiting for clickability: " + locator);
        WaitUtils.waitForClickability(driver, locator, timeoutSeconds);
    }

    /**
     * Double-clicks an element.
     *
     * @param locator the By locator of the element
     */
    protected void doubleClick(By locator) {
        logger.debug("Double-clicking on element: " + locator);
        WebElement element = WaitUtils.waitForClickability(driver, locator, AppConstants.MEDIUM_WAIT);
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }

    /**
     * Right-clicks an element.
     *
     * @param locator the By locator of the element
     */
    protected void rightClick(By locator) {
        logger.debug("Right-clicking on element: " + locator);
        WebElement element = WaitUtils.waitForClickability(driver, locator, AppConstants.MEDIUM_WAIT);
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }
}
