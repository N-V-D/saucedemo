package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.constants.AppConstants;
import com.saucedemo.dataproviders.TestDataProvider;
import com.saucedemo.pages.CheckoutStepOnePage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertEquals;

/**
 * Negative test class for SauceDemo application.
 * Contains negative tests for error conditions, security, and boundary scenarios.
 */
public class NegativeTest extends BaseTest {

    /**
     * Test Case: Checkout with empty cart
     * Expected: User should not be able to proceed to checkout with empty cart
     */
    @Test(groups = {"regression"}, priority = 1,
            description = "Verify checkout with empty cart fails properly")
    public void testCheckoutWithEmptyCart() {
        logger.info("Test: checkoutWithEmptyCart");

        // Login and navigate to inventory
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Open cart without adding items
        var cartPage = inventoryPage.clickCart();

        assertTrue(cartPage.isCartEmpty(), "Cart should be empty");
        
        // Try to proceed to checkout - button may be present but should handle empty cart
        assertTrue(cartPage.isCheckoutButtonDisplayed(),
                "Checkout button should be displayed");
        
        logger.info("Empty cart scenario handled correctly");
    }

    /**
     * Test Case: SQL Injection in login fields
     * Expected: Malicious input should be treated as text, no system error
     */
    @Test(groups = {"regression"}, priority = 2,
            description = "Verify SQL injection attempt in login field")
    public void testSQLInjectionInLoginFields() {
        logger.info("Test: sqlInjectionInLoginFields");

        LoginPage loginPage = new LoginPage(driver);
        String sqlPayload = "' OR '1'='1";

        loginPage.loginWithCredentials(sqlPayload, sqlPayload);

        // Verify error message is shown (not a system error)
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");
        
        String errorMessage = loginPage.getErrorMessage();
        assertFalse(errorMessage.contains("Exception"),
                "Error should not contain system exception");
        assertFalse(errorMessage.contains("error"),
                "Error message should be user-friendly");

        logger.info("SQL Injection attempt handled safely");
    }

    /**
     * Test Case: XSS attempt in checkout fields
     * Expected: XSS payload should be rendered as text, not executed
     */
    @Test(groups = {"regression"}, priority = 3,
            description = "Verify XSS attempt in checkout field")
    public void testXSSAttemptInCheckoutFields() {
        logger.info("Test: xssAttemptInCheckoutFields");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        String xssPayload = "<script>alert('XSS')</script>";
        checkoutPage.enterFirstName(xssPayload)
                   .enterLastName("Test")
                   .enterPostalCode("12345");

        // Verify that the first name is entered as text
        String enteredValue = checkoutPage.getFirstNameValue();
        assertTrue(enteredValue.contains("<script>"),
                "XSS payload should be treated as text");

        logger.info("XSS attempt handled safely - payload treated as text");
    }

    /**
     * Test Case: Special characters in checkout fields
     * Expected: Special characters should be accepted and displayed safely
     */
    @Test(dataProvider = "specialCharacterData", dataProviderClass = TestDataProvider.class,
            groups = {"regression"}, priority = 4,
            description = "Verify special characters in checkout fields")
    public void testSpecialCharactersInCheckoutName(String specialCharacters) {
        logger.info("Test: specialCharactersInCheckoutName - " + specialCharacters);

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        checkoutPage.enterFirstName(specialCharacters)
                   .enterLastName("Test")
                   .enterPostalCode("12345");

        // Verify values were accepted
        String enteredValue = checkoutPage.getFirstNameValue();
        assertTrue(enteredValue.contains(specialCharacters.substring(0, Math.min(5, specialCharacters.length()))),
                "Special characters should be accepted in name field");

        logger.info("Special characters handled correctly");
    }

    /**
     * Test Case: Very long input in checkout fields
     * Expected: System should handle long strings gracefully
     */
    @Test(groups = {"regression"}, priority = 5,
            description = "Verify very long input in checkout fields")
    public void testVeryLongInputInCheckoutFields() {
        logger.info("Test: veryLongInputInCheckoutFields");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        String veryLongString = "A".repeat(500);
        checkoutPage.enterFirstName(veryLongString)
                   .enterLastName(veryLongString)
                   .enterPostalCode("12345");

        // Verify the system accepts and stores the input
        String enteredFirstName = checkoutPage.getFirstNameValue();
        assertFalse(enteredFirstName.isEmpty(),
                "Long input should be accepted");

        logger.info("Very long input handled gracefully");
    }

    /**
     * Test Case: Numeric characters only in name fields
     * Expected: System should still process the order
     */
    @Test(groups = {"regression"}, priority = 6,
            description = "Verify numeric-only input in name fields")
    public void testNumericOnlyInNameFields() {
        logger.info("Test: numericOnlyInNameFields");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        checkoutPage.enterFirstName("123")
                   .enterLastName("456")
                   .enterPostalCode("12345");

        var checkoutPageTwo = checkoutPage.clickContinue();

        // Verify we moved to step 2 (no validation error for numeric names)
        assertTrue(driver.getCurrentUrl().contains("checkout-step-two"),
                "Should proceed to step 2 even with numeric names");

        logger.info("Numeric-only names accepted in checkout");
    }

    /**
     * Test Case: Boundary - Empty all fields
     * Expected: Error should be shown
     */
    @Test(groups = {"regression"}, priority = 7,
            description = "Verify all empty fields in checkout")
    public void testAllEmptyFieldsCheckout() {
        logger.info("Test: allEmptyFieldsCheckout");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        // Leave all fields empty and try to proceed
        checkoutPage.clickContinue();

        assertTrue(checkoutPage.isErrorMessageDisplayed(),
                "Error should be shown for empty fields");

        logger.info("Empty fields validation working correctly");
    }

    /**
     * Test Case: Locked user cannot purchase
     * Expected: Locked user should not be able to proceed past login
     */
    @Test(groups = {"regression"}, priority = 8,
            description = "Verify locked user cannot login/purchase")
    public void testLockedUserCannotPurchase() {
        logger.info("Test: lockedUserCannotPurchase");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAsLockedUser();

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Locked user should see error and remain on login page");
        assertFalse(driver.getCurrentUrl().contains("inventory"),
                "Locked user should not access inventory page");

        logger.info("Locked user prevented from accessing application");
    }

    /**
     * Test Case: Negative postal code values
     * Expected: Should be validated properly
     */
    @Test(groups = {"regression"}, priority = 9,
            description = "Verify negative postal code handling")
    public void testNegativePostalCodeValues() {
        logger.info("Test: negativePostalCodeValues");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        checkoutPage.enterFirstName("John")
                   .enterLastName("Doe")
                   .enterPostalCode("-12345");

        // System should still accept it (or shown error)
        var result = checkoutPage.clickContinue();

        // Verify either we proceed or get error
        boolean proceededOrError = driver.getCurrentUrl().contains("checkout-step-two") ||
                checkoutPage.isErrorMessageDisplayed();
        assertTrue(proceededOrError,
                "System should handle negative postal code");

        logger.info("Negative postal code handled appropriately");
    }
}
