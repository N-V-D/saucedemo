package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.constants.AppConstants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Checkout Complete page object for SauceDemo application.
 * Handles the order confirmation screen after successful checkout.
 */
public class CheckoutCompletePage extends BasePage {

    // WebElement locators
    @FindBy(xpath = "//h2[@class='complete-header']")
    private WebElement confirmationHeader;

    @FindBy(xpath = "//div[@class='complete-text']")
    private WebElement confirmationText;

    @FindBy(id = "back-to-products")
    private WebElement backHomeButton;

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    @FindBy(xpath = "//img[@class='pony_express']")
    private WebElement ponyImage;

    /**
     * Constructor for CheckoutCompletePage.
     *
     * @param driver the WebDriver instance
     */
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
        logger.info("CheckoutCompletePage initialized");
    }

    /**
     * Gets the confirmation header text.
     *
     * @return the confirmation header
     */
    public String getConfirmationHeader() {
        logger.info("Getting confirmation header");
        return getText(confirmationHeader);
    }

    /**
     * Gets the confirmation message text.
     *
     * @return the confirmation message
     */
    public String getConfirmationText() {
        logger.info("Getting confirmation text");
        return getText(confirmationText);
    }

    /**
     * Checks if the order was successful by verifying the header text.
     *
     * @return true if confirmation header matches expected message
     */
    public boolean isOrderSuccessful() {
        logger.info("Checking if order is successful");
        String header = getConfirmationHeader();
        boolean isSuccessful = header.equalsIgnoreCase(AppConstants.CHECKOUT_COMPLETE_HEADER);
        if (isSuccessful) {
            logger.info("Order successful - Confirmation header verified");
        } else {
            logger.warn("Order completion not verified - Header text does not match");
        }
        return isSuccessful;
    }

    /**
     * Clicks the back home button to return to inventory.
     *
     * @return InventoryPage after clicking back home
     */
    public InventoryPage clickBackHome() {
        logger.info("Clicking back home button");
        click(backHomeButton);
        return new InventoryPage(driver);
    }

    /**
     * Gets the page title.
     *
     * @return the page title
     */
    public String getPageTitle() {
        logger.info("Getting order complete page title");
        return getText(pageTitle);
    }

    /**
     * Checks if the confirmation header is displayed.
     *
     * @return true if header is visible
     */
    public boolean isConfirmationHeaderDisplayed() {
        logger.info("Checking if confirmation header is displayed");
        return isDisplayed(confirmationHeader);
    }

    /**
     * Checks if the confirmation text is displayed.
     *
     * @return true if text is visible
     */
    public boolean isConfirmationTextDisplayed() {
        logger.info("Checking if confirmation text is displayed");
        return isDisplayed(confirmationText);
    }

    /**
     * Checks if the back home button is displayed.
     *
     * @return true if button is visible
     */
    public boolean isBackHomeButtonDisplayed() {
        logger.info("Checking if back home button is displayed");
        return isDisplayed(backHomeButton);
    }

    /**
     * Checks if the pony express image is displayed.
     *
     * @return true if image is visible
     */
    public boolean isPonyImageDisplayed() {
        logger.info("Checking if pony express image is displayed");
        try {
            return isDisplayed(ponyImage);
        } catch (Exception e) {
            logger.warn("Pony image not found");
            return false;
        }
    }

    /**
     * Verifies all elements on the order complete page are displayed.
     *
     * @return true if all expected elements are present
     */
    public boolean verifyAllElementsDisplayed() {
        logger.info("Verifying all order complete page elements");
        return isConfirmationHeaderDisplayed() &&
                isConfirmationTextDisplayed() &&
                isBackHomeButtonDisplayed();
    }

    /**
     * Verifies the complete order flow confirmation.
     *
     * @return true if order completion can be confirmed
     */
    public boolean verifyOrderCompletion() {
        logger.info("Verifying order completion");
        return isOrderSuccessful() && verifyAllElementsDisplayed();
    }
}
