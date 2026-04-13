package test.java.com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.constants.AppConstants;
import com.saucedemo.dataproviders.TestDataProvider;
import com.saucedemo.pages.CheckoutStepOnePage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.RandomUtils;
import org.testng.annotations.Test;
import java.util.List;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertEquals;

/**
 * Boundary test class for SauceDemo application.
 * Contains tests for boundary conditions and edge cases.
 */
public class BoundaryTest extends BaseTest {

    /**
     * Test Case: Maximum length username field
     * Expected: System should handle maximum input length
     */
    @Test(groups = {"regression"}, priority = 1,
            description = "Verify maximum length username field handling")
    public void testMaxLengthUsernameField() {
        logger.info("Test: maxLengthUsernameField");

        LoginPage loginPage = new LoginPage(driver);
        String maxLengthUsername = "a".repeat(255);

        loginPage.loginWithCredentials(maxLengthUsername, "saucedemo");

        // System should reject with auth error (not input error)
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error should be displayed");
        String errorMessage = loginPage.getErrorMessage();
        logger.info("Error message for max length username: " + errorMessage);

        logger.info("Maximum length username handled correctly");
    }

    /**
     * Test Case: Minimum length postal code (1 character)
     * Expected: System should handle single character postal code
     */
    @Test(groups = {"regression"}, priority = 2,
            description = "Verify minimum length postal code")
    public void testMinimumLengthPostalCode() {
        logger.info("Test: minimumLengthPostalCode");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        checkoutPage.enterFirstName("John")
                   .enterLastName("Doe")
                   .enterPostalCode("1");

        // Try to proceed with 1 character postal code
        var checkoutPageTwo = checkoutPage.clickContinue();

        // System should either accept or show validation error
        boolean isValid = driver.getCurrentUrl().contains("checkout-step-two");
        logger.info("Single character postal code: " + (isValid ? "Accepted" : "Rejected"));

        assertTrue(isValid || checkoutPage.isErrorMessageDisplayed(),
                "System should handle single character postal code");

        logger.info("Minimum postal code length handled");
    }

    /**
     * Test Case: Maximum length postal code
     * Expected: System should handle very long postal code
     */
    @Test(groups = {"regression"}, priority = 3,
            description = "Verify maximum length postal code")
    public void testMaximumLengthPostalCode() {
        logger.info("Test: maximumLengthPostalCode");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        String maxPostalCode = "1".repeat(255);
        checkoutPage.enterFirstName("John")
                   .enterLastName("Doe")
                   .enterPostalCode(maxPostalCode);

        var result = checkoutPage.clickContinue();

        // Verify entered value
        String enteredPostal = checkoutPage.getPostalCodeValue();
        assertTrue(enteredPostal.contains("1"),
                "Long postal code should be stored");

        logger.info("Maximum postal code length handled");
    }

    /**
     * Test Case: Single character first name
     * Expected: System should accept single character names
     */
    @Test(groups = {"regression"}, priority = 4,
            description = "Verify single character first name")
    public void testSingleCharacterFirstName() {
        logger.info("Test: singleCharacterFirstName");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        var cartPage = inventoryPage.clickCart();
        CheckoutStepOnePage checkoutPage = cartPage.clickCheckout();

        checkoutPage.enterFirstName("J")
                   .enterLastName("D")
                   .enterPostalCode("12345");

        var checkoutPageTwo = checkoutPage.clickContinue();

        assertTrue(driver.getCurrentUrl().contains("checkout-step-two"),
                "Single character names should proceed to step 2");

        logger.info("Single character name accepted in checkout");
    }

    /**
     * Test Case: Price precision - verify exactly 2 decimals
     * Expected: All prices should have exactly 2 decimal places
     */
    @Test(groups = {"regression"}, priority = 5,
            description = "Verify price precision and format")
    public void testVerifyPricePrecision() {
        logger.info("Test: verifyPricePrecision");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Get all product prices
        List<String> prices = inventoryPage.getProductPrices();

        for (String price : prices) {
            logger.info("Checking price format: " + price);

            // Price should match format $XX.XX or $X.XX
            assertTrue(price.matches("\\$\\d+\\.\\d{2}"),
                    "Price should have exactly 2 decimal places: " + price);
        }

        logger.info("All prices have correct precision");
    }

    /**
     * Test Case: Zero price handling
     * Expected: System should handle zero price products if they exist
     */
    @Test(groups = {"regression"}, priority = 6,
            description = "Verify zero price handling")
    public void testZeroPriceHandling() {
        logger.info("Test: zeroPriceHandling");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Get all product prices and check if any are zero
        List<String> prices = inventoryPage.getProductPrices();
        boolean hasZeroPrice = prices.stream()
                .anyMatch(p -> p.equals("$0.00"));

        logger.info("Zero price product exists: " + hasZeroPrice);

        // Verify price parsing works for all
        for (String price : prices) {
            double priceValue = Double.parseDouble(price.replace("$", ""));
            assertTrue(priceValue >= 0,
                    "Price should be non-negative: " + price);
        }

        logger.info("Price range validation complete");
    }

    /**
     * Test Case: Boundary - exactly tax rate calculation
     * Expected: Tax should be exactly 8% of subtotal with 2 decimal precision
     */
    @Test(groups = {"regression"}, priority = 7,
            description = "Verify tax calculation precision")
    public void testTaxCalculationPrecision() {
        logger.info("Test: taxCalculationPrecision");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Add products with known prices
        inventoryPage.addProductToCart("Sauce Labs Backpack");

        var cartPage = inventoryPage.clickCart();
        var checkoutStepOne = cartPage.clickCheckout();
        checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345");
        var checkoutStepTwo = checkoutStepOne.clickContinue();

        double subtotal = checkoutStepTwo.getSubtotalAsDouble();
        double tax = checkoutStepTwo.getTaxAsDouble();
        double expectedTax = Math.round(subtotal * 0.08 * 100.0) / 100.0;

        logger.info("Subtotal: " + subtotal + ", Tax: " + tax + ", Expected: " + expectedTax);

        assertEquals(tax, expectedTax, 0.01,
                "Tax should be exactly 8% of subtotal");

        logger.info("Tax precision verified");
    }

    /**
     * Test Case: Total calculation boundary - no rounding errors
     * Expected: Total = Subtotal + Tax (no rounding errors)
     */
    @Test(groups = {"regression"}, priority = 8,
            description = "Verify total calculation without rounding errors")
    public void testTotalCalculationNoPrecisionErrors() {
        logger.info("Test: totalCalculationNoPrecisionErrors");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Add multiple products to test calculation
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.addProductToCart("Sauce Labs Bike Light");

        var cartPage = inventoryPage.clickCart();
        var checkoutStepOne = cartPage.clickCheckout();
        checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345");
        var checkoutStepTwo = checkoutStepOne.clickContinue();

        double subtotal = checkoutStepTwo.getSubtotalAsDouble();
        double tax = checkoutStepTwo.getTaxAsDouble();
        double total = checkoutStepTwo.getTotalAsDouble();
        double calculatedTotal = Math.round((subtotal + tax) * 100.0) / 100.0;

        logger.info("Subtotal: " + subtotal + ", Tax: " + tax + ", Total: " + total + 
                    ", Calculated: " + calculatedTotal);

        assertEquals(total, calculatedTotal, 0.01,
                "Total should equal subtotal + tax");

        logger.info("Total calculation verified with precision");
    }

    /**
     * Test Case: Maximum cart count
     * Expected: All products can be added to cart
     */
    @Test(groups = {"regression"}, priority = 9,
            description = "Verify maximum cart capacity")
    public void testMaximumCartCapacity() {
        logger.info("Test: maximumCartCapacity");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        int initialCount = inventoryPage.getProductCount();
        inventoryPage.addAllProductsToCart();

        int cartCount = inventoryPage.getCartBadgeCount();

        assertEquals(cartCount, initialCount,
                "All products should be in cart");

        var cartPage = inventoryPage.clickCart();
        int itemsInCart = cartPage.getCartItemCount();

        assertEquals(itemsInCart, initialCount,
                "Cart should display all items");

        logger.info("Maximum cart capacity verified");
    }
}
