package com.saucedemo.dataproviders;

import com.saucedemo.utils.ConfigReader;
import com.saucedemo.utils.RandomUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

/**
 * TestNG data providers for data-driven testing.
 * Contains test data for various test scenarios including login, checkout, etc.
 */
public class TestDataProvider {

    private static final Logger logger = LogManager.getLogger(TestDataProvider.class);

    /**
     * Provides valid credentials for login tests.
     * Returns different user types with the standard password.
     *
     * @return Object[][] containing valid username/password combinations
     */
    @DataProvider(name = "validCredentials")
    public Object[][] validCredentialsProvider() {
        logger.debug("Providing valid credentials data");
        return new Object[][] {
                {ConfigReader.getStandardUser(), ConfigReader.getPassword()},
                {ConfigReader.getProblemUser(), ConfigReader.getPassword()},
                {ConfigReader.getPerformanceUser(), ConfigReader.getPassword()}
        };
    }

    /**
     * Provides invalid credentials for negative login tests.
     * Includes invalid usernames, passwords, and expected error messages.
     *
     * @return Object[][] containing invalid credentials and expected errors
     */
    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentialsProvider() {
        logger.debug("Providing invalid credentials data");
        return new Object[][] {
                {"invalid_user", "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
                {"standard_user", "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
                {"invalid_username", ConfigReader.getPassword(), "Epic sadface: Username and password do not match any user in this service"}
        };
    }

    /**
     * Provides checkout information for purchase flow tests.
     * Returns various combinations of first name, last name, and postal code.
     *
     * @return Object[][] containing checkout data
     */
    @DataProvider(name = "checkoutData")
    public Object[][] checkoutDataProvider() {
        logger.debug("Providing checkout data");
        return new Object[][] {
                {"John", "Doe", "12345"},
                {"Jane", "Smith", "98765"},
                {"Robert", "Johnson", "55555"},
                {"Emily", "Williams", "11111"},
                {"Michael", "Brown", "99999"}
        };
    }

    /**
     * Provides sort options available in the inventory page.
     *
     * @return Object[][] containing sort option names
     */
    @DataProvider(name = "sortOptions")
    public Object[][] sortOptionsProvider() {
        logger.debug("Providing sort options data");
        return new Object[][] {
                {"Name (A to Z)"},
                {"Name (Z to A)"},
                {"Price (low to high)"},
                {"Price (high to low)"}
        };
    }

    /**
     * Provides combinations of user types for multi-user testing.
     *
     * @return Object[][] containing different user types
     */
    @DataProvider(name = "userTypes")
    public Object[][] userTypesProvider() {
        logger.debug("Providing user types data");
        return new Object[][] {
                {ConfigReader.getStandardUser()},
                {ConfigReader.getProblemUser()},
                {ConfigReader.getPerformanceUser()}
        };
    }

    /**
     * Provides boundary test data for string fields.
     * Includes empty strings, single character, and very long strings.
     *
     * @return Object[][] containing boundary test values
     */
    @DataProvider(name = "boundaryStringData")
    public Object[][] boundaryStringDataProvider() {
        logger.debug("Providing boundary string data");
        return new Object[][] {
                {""},                                          // Empty string
                {"A"},                                         // Single character
                {RandomUtils.generateRandomAlpha(1)},         // Random single char
                {"A".repeat(255)},                           // Very long string
                {RandomUtils.generateRandomAlpha(100)}       // Random 100 chars
        };
    }

    /**
     * Provides boundary test data for numeric fields.
     * Includes empty, single digit, and boundary values.
     *
     * @return Object[][] containing boundary numeric values
     */
    @DataProvider(name = "boundaryNumericData")
    public Object[][] boundaryNumericDataProvider() {
        logger.debug("Providing boundary numeric data");
        return new Object[][] {
                {""},                                   // Empty
                {"0"},                                  // Zero
                {"1"},                                  // Single digit
                {"9"},                                  // Single digit max
                {"12345"},                              // 5 digits (typical postal code)
                {"999999999"},                          // Very large number
                {RandomUtils.generateRandomNumbers(1)},// Random single digit
                {RandomUtils.generateRandomNumbers(10)} // Random 10 digits
        };
    }

    /**
     * Provides special character test data for XSS and injection testing.
     *
     * @return Object[][] containing special characters and malicious payloads
     */
    @DataProvider(name = "specialCharacterData")
    public Object[][] specialCharacterDataProvider() {
        logger.debug("Providing special character data");
        return new Object[][] {
                {"test@example.com"},                    // Email-like format
                {"test#name"},                           // Hash
                {"test$value"},                          // Dollar sign
                {"test%percent"},                        // Percent
                {"test&ampersand"},                      // Ampersand
                {"test*asterisk"},                       // Asterisk
                {"test(paren)"},                         // Parentheses
                {"test[bracket]"},                       // Brackets
                {"test{brace}"},                         // Braces
                {"test;semicolon"},                      // Semicolon
                {"test'quote"},                          // Single quote
                {"test\"doublequote"},                   // Double quote
                {"test\\backslash"},                     // Backslash
                {"test/forward"}                         // Forward slash
        };
    }

    /**
     * Provides product names for testing product-related operations.
     *
     * @return Object[][] containing product names
     */
    @DataProvider(name = "productNames")
    public Object[][] productNamesProvider() {
        logger.debug("Providing product names data");
        return new Object[][] {
                {"Sauce Labs Backpack"},
                {"Sauce Labs Bike Light"},
                {"Sauce Labs Bolt T-Shirt"},
                {"Sauce Labs Fleece Jacket"},
                {"Sauce Labs Onesie"},
                {"Test.allTheThings() T-Shirt (Red)"}
        };
    }

    /**
     * Provides combinations for E2E testing with different user and product combinations.
     *
     * @return Object[][] containing user/product combinations for E2E
     */
    @DataProvider(name = "endToEndScenarios")
    public Object[][] endToEndScenariosProvider() {
        logger.debug("Providing end-to-end scenarios data");
        return new Object[][] {
                {ConfigReader.getStandardUser(), ConfigReader.getPassword(), "Sauce Labs Backpack"},
                {ConfigReader.getStandardUser(), ConfigReader.getPassword(), "Sauce Labs Bike Light"},
                {ConfigReader.getProblemUser(), ConfigReader.getPassword(), "Sauce Labs Bolt T-Shirt"}
        };
    }

    /**
     * Provides incorrect field combinations for negative checkout tests.
     * Tests combinations of empty fields.
     *
     * @return Object[][] containing incomplete checkout data
     */
    @DataProvider(name = "incompleteCheckoutData")
    public Object[][] incompleteCheckoutDataProvider() {
        logger.debug("Providing incomplete checkout data");
        return new Object[][] {
                {"", "Doe", "12345"},                    // Missing first name
                {"John", "", "12345"},                   // Missing last name
                {"John", "Doe", ""},                     // Missing postal code
                {"", "", "12345"},                       // Missing first and last name
                {"", "Doe", ""},                         // Missing first name and postal code
                {"John", "", ""},                        // Missing last name and postal code
                {"", "", ""}                             // All fields empty
        };
    }
}
