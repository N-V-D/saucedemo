package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Login page object for SauceDemo application.
 * Handles all interactions on the login page.
 */
public class LoginPage extends BasePage {

    // WebElement locators
    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//button[@class='error-button']")
    private WebElement errorCloseButton;

    /**
     * Constructor for LoginPage.
     *
     * @param driver the WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        super(driver);
        logger.info("LoginPage initialized");
    }

    /**
     * Enters username in the username field.
     *
     * @param username the username to enter
     * @return this LoginPage for method chaining
     */
    public LoginPage enterUsername(String username) {
        logger.info("Entering username: " + username);
        type(usernameField, username);
        return this;
    }

    /**
     * Enters password in the password field.
     *
     * @param password the password to enter
     * @return this LoginPage for method chaining
     */
    public LoginPage enterPassword(String password) {
        logger.info("Entering password");
        type(passwordField, password);
        return this;
    }

    /**
     * Clicks the login button.
     *
     * @return InventoryPage after successful login
     */
    public InventoryPage clickLogin() {
        logger.info("Clicking login button");
        click(loginButton);
        return new InventoryPage(driver);
    }

    /**
     * Gets the error message text.
     *
     * @return the error message displayed on page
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
     * @return true if error message is visible
     */
    public boolean isErrorMessageDisplayed() {
        logger.info("Checking if error message is displayed");
        return isDisplayed(errorMessage);
    }

    /**
     * Dismisses the error message by clicking the close button.
     *
     * @return this LoginPage for method chaining
     */
    public LoginPage dismissError() {
        logger.info("Dismissing error message");
        if (isDisplayed(errorCloseButton)) {
            click(errorCloseButton);
        }
        return this;
    }

    /**
     * Logs in with the provided username and password.
     *
     * @param username the username
     * @param password the password
     * @return InventoryPage after login
     */
    public InventoryPage loginWithCredentials(String username, String password) {
        logger.info("Logging in with credentials");
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }

    /**
     * Logs in as the standard user.
     *
     * @return InventoryPage after login
     */
    public InventoryPage loginAsStandardUser() {
        logger.info("Logging in as standard user");
        return loginWithCredentials(
                ConfigReader.getStandardUser(),
                ConfigReader.getPassword()
        );
    }

    /**
     * Logs in as the locked user.
     *
     * @return LoginPage (user will remain on login page due to error)
     */
    public LoginPage loginAsLockedUser() {
        logger.info("Attempting login as locked user");
        enterUsername(ConfigReader.getLockedUser());
        enterPassword(ConfigReader.getPassword());
        clickLogin();
        return this;
    }

    /**
     * Logs in as the problem user.
     *
     * @return InventoryPage after login
     */
    public InventoryPage loginAsProblemUser() {
        logger.info("Logging in as problem user");
        return loginWithCredentials(
                ConfigReader.getProblemUser(),
                ConfigReader.getPassword()
        );
    }

    /**
     * Logs in as the performance user.
     *
     * @return InventoryPage after login
     */
    public InventoryPage loginAsPerformanceUser() {
        logger.info("Logging in as performance user");
        return loginWithCredentials(
                ConfigReader.getPerformanceUser(),
                ConfigReader.getPassword()
        );
    }

    /**
     * Checks if the login button is displayed.
     *
     * @return true if login button is visible
     */
    public boolean isLoginButtonDisplayed() {
        logger.info("Checking if login button is displayed");
        return isDisplayed(loginButton);
    }

    /**
     * Clears the username field.
     *
     * @return this LoginPage for method chaining
     */
    public LoginPage clearUsernameField() {
        logger.info("Clearing username field");
        usernameField.clear();
        return this;
    }

    /**
     * Clears the password field.
     *
     * @return this LoginPage for method chaining
     */
    public LoginPage clearPasswordField() {
        logger.info("Clearing password field");
        passwordField.clear();
        return this;
    }

    /**
     * Gets the username field value.
     *
     * @return the value in the username field
     */
    public String getUsernameFieldValue() {
        logger.info("Getting username field value");
        return getAttribute(usernameField, "value");
    }

    /**
     * Gets the password field value.
     *
     * @return the value in the password field
     */
    public String getPasswordFieldValue() {
        logger.info("Getting password field value");
        return getAttribute(passwordField, "value");
    }
}
