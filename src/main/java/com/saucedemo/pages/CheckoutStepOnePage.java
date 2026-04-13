package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.constants.AppConstants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Checkout Step One page object for SauceDemo application.
 * Handles user information collection (First Name, Last Name, Postal Code).
 */
public class CheckoutStepOnePage extends BasePage {

    // WebElement locators
    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    /**
     * Constructor for CheckoutStepOnePage.
     *
     * @param driver the WebDriver instance
     */
    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
        logger.info("CheckoutStepOnePage initialized");
    }

    /**
     * Enters the first name.
     *
     * @param firstName the first name to enter
     * @return this CheckoutStepOnePage for method chaining
     */
    public CheckoutStepOnePage enterFirstName(String firstName) {
        logger.info("Entering first name: " + firstName);
        type(firstNameField, firstName);
        return this;
    }

    /**
     * Enters the last name.
     *
     * @param lastName the last name to enter
     * @return this CheckoutStepOnePage for method chaining
     */
    public CheckoutStepOnePage enterLastName(String lastName) {
        logger.info("Entering last name: " + lastName);
        type(lastNameField, lastName);
        return this;
    }

    /**
     * Enters the postal code.
     *
     * @param postalCode the postal code to enter
     * @return this CheckoutStepOnePage for method chaining
     */
    public CheckoutStepOnePage enterPostalCode(String postalCode) {
        logger.info("Entering postal code: " + postalCode);
        type(postalCodeField, postalCode);
        return this;
    }

    /**
     * Fills in all checkout information.
     *
     * @param firstName the first name
     * @param lastName the last name
     * @param postalCode the postal code
     * @return this CheckoutStepOnePage for method chaining
     */
    public CheckoutStepOnePage fillCheckoutInfo(String firstName, String lastName, String postalCode) {
        logger.info("Filling checkout information");
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        return this;
    }

    /**
     * Clicks the continue button.
     *
     * @return CheckoutStepTwoPage after clicking continue
     */
    public CheckoutStepTwoPage clickContinue() {
        logger.info("Clicking continue button");
        click(continueButton);
        return new CheckoutStepTwoPage(driver);
    }

    /**
     * Clicks the cancel button.
     *
     * @return CartPage after clicking cancel
     */
    public CartPage clickCancel() {
        logger.info("Clicking cancel button");
        click(cancelButton);
        return new CartPage(driver);
    }

    /**
     * Gets the error message text.
     *
     * @return the error message
     */
    public String getErrorMessage() {
        logger.info("Getting error message");
        if (isDisplayed(errorMessage)) {
            return getText(errorMessage);
        }
        return "";
    }

    /**
     * Checks if error message is displayed.
     *
     * @return true if error is visible
     */
    public boolean isErrorMessageDisplayed() {
        logger.info("Checking if error message is displayed");
        try {
            return isDisplayed(errorMessage);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the page title.
     *
     * @return the page title
     */
    public String getPageTitle() {
        logger.info("Getting checkout page title");
        return getText(pageTitle);
    }

    /**
     * Gets the first name field value.
     *
     * @return the value in the first name field
     */
    public String getFirstNameValue() {
        logger.info("Getting first name field value");
        return getAttribute(firstNameField, "value");
    }

    /**
     * Gets the last name field value.
     *
     * @return the value in the last name field
     */
    public String getLastNameValue() {
        logger.info("Getting last name field value");
        return getAttribute(lastNameField, "value");
    }

    /**
     * Gets the postal code field value.
     *
     * @return the value in the postal code field
     */
    public String getPostalCodeValue() {
        logger.info("Getting postal code field value");
        return getAttribute(postalCodeField, "value");
    }

    /**
     * Clears the first name field.
     *
     * @return this CheckoutStepOnePage for method chaining
     */
    public CheckoutStepOnePage clearFirstNameField() {
        logger.info("Clearing first name field");
        firstNameField.clear();
        return this;
    }

    /**
     * Clears the last name field.
     *
     * @return this CheckoutStepOnePage for method chaining
     */
    public CheckoutStepOnePage clearLastNameField() {
        logger.info("Clearing last name field");
        lastNameField.clear();
        return this;
    }

    /**
     * Clears the postal code field.
     *
     * @return this CheckoutStepOnePage for method chaining
     */
    public CheckoutStepOnePage clearPostalCodeField() {
        logger.info("Clearing postal code field");
        postalCodeField.clear();
        return this;
    }

    /**
     * Checks if the continue button is displayed.
     *
     * @return true if continue button is visible
     */
    public boolean isContinueButtonDisplayed() {
        logger.info("Checking if continue button is displayed");
        return isDisplayed(continueButton);
    }

    /**
     * Checks if the cancel button is displayed.
     *
     * @return true if cancel button is visible
     */
    public boolean isCancelButtonDisplayed() {
        logger.info("Checking if cancel button is displayed");
        return isDisplayed(cancelButton);
    }
}
