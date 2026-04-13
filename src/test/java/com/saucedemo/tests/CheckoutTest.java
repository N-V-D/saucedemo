package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.constants.AppConstants;
import com.saucedemo.dataproviders.TestDataProvider;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutStepOnePage;
import com.saucedemo.pages.CheckoutStepTwoPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.RandomUtils;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;

/**
 * Test class for SauceDemo checkout functionality.
 * Contains tests for checkout flow, validation, pricing calculations, and error handling.
 */
public class CheckoutTest extends BaseTest {

    protected InventoryPage inventoryPage;
    protected CartPage cartPage;
    protected CheckoutStepOnePage checkoutStepOne;
    protected CheckoutStepTwoPage checkoutStepTwo;

    @BeforeMethod
    @Override
    public void beforeMethod() {
        super.beforeMethod();
        // Login and navigate to inventory page
        LoginPage loginPage = new LoginPage(driver);
        inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();
    }

    /**
     * Test Case: Complete checkout with valid data
     * Expected: Order should be successfully placed
     */
    @Test(groups = {"smoke", "regression"}, priority = 1,
            description = "Verify complete checkout with valid data")
    public void testVerifyCheckoutWithValidData() {
        logger.info("Test: verifyCheckoutWithValidData");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();

        checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345");
        checkoutStepTwo = checkoutStepOne.clickContinue();

        assertTrue(driver.getCurrentUrl().contains("checkout-step-two"),
                "Should be on checkout step 2");

        CheckoutCompletePage completePage = checkoutStepTwo.clickFinish();

        assertTrue(completePage.isOrderSuccessful(),
                "Order should be successfully placed");
    }

    /**
     * Test Case: Empty first name shows error
     * Expected: Error message should be displayed
     */
    @Test(groups = {"regression"}, priority = 2,
            description = "Verify empty first name shows error")
    public void testVerifyEmptyFirstNameError() {
        logger.info("Test: verifyEmptyFirstNameError");

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();

        checkoutStepOne.enterLastName("Doe");
        checkoutStepOne.enterPostalCode("12345");
        checkoutStepOne.clickContinue();

        assertTrue(checkoutStepOne.isErrorMessageDisplayed(),
                "Error message should be displayed for empty first name");
    }

    /**
     * Test Case: Empty last name shows error
     * Expected: Error message should be displayed
     */
    @Test(groups = {"regression"}, priority = 3,
            description = "Verify empty last name shows error")
    public void testVerifyEmptyLastNameError() {
        logger.info("Test: verifyEmptyLastNameError");

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();

        checkoutStepOne.enterFirstName("John");
        checkoutStepOne.enterPostalCode("12345");
        checkoutStepOne.clickContinue();

        assertTrue(checkoutStepOne.isErrorMessageDisplayed(),
                "Error message should be displayed for empty last name");
    }

    /**
     * Test Case: Empty postal code shows error
     * Expected: Error message should be displayed
     */
    @Test(groups = {"regression"}, priority = 4,
            description = "Verify empty postal code shows error")
    public void testVerifyEmptyPostalCodeError() {
        logger.info("Test: verifyEmptyPostalCodeError");

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();

        checkoutStepOne.enterFirstName("John");
        checkoutStepOne.enterLastName("Doe");
        checkoutStepOne.clickContinue();

        assertTrue(checkoutStepOne.isErrorMessageDisplayed(),
                "Error message should be displayed for empty postal code");
    }

    /**
     * Test Case: Order summary items match cart
     * Expected: Items on checkout step 2 should match cart
     */
    @Test(groups = {"regression"}, priority = 5,
            description = "Verify order summary items match cart items")
    public void testVerifyOrderSummaryItemsMatchCart() {
        logger.info("Test: verifyOrderSummaryItemsMatchCart");
        List<String> productNames = inventoryPage.getProductNames();

        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));

        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();
        checkoutStepTwo = checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345").clickContinue();

        List<String> orderedItems = checkoutStepTwo.getOrderedItemNames();

        assertEquals(orderedItems.size(), 2, "Order should have 2 items");
        assertTrue(orderedItems.contains(productNames.get(0)),
                "First product should be in order");
        assertTrue(orderedItems.contains(productNames.get(1)),
                "Second product should be in order");
    }

    /**
     * Test Case: Tax calculation matches subtotal * tax rate
     * Expected: Tax should be 8% of subtotal
     */
    @Test(groups = {"regression"}, priority = 6,
            description = "Verify tax calculation is correct")
    public void testVerifyTaxCalculation() {
        logger.info("Test: verifyTaxCalculation");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();
        checkoutStepTwo = checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345").clickContinue();

        double subtotal = checkoutStepTwo.getSubtotalAsDouble();
        double tax = checkoutStepTwo.getTaxAsDouble();
        double expectedTax = subtotal * AppConstants.TAX_RATE;

        // Allow small rounding difference
        assertTrue(Math.abs(tax - expectedTax) < 0.01,
                "Tax should be 8% of subtotal");
    }

    /**
     * Test Case: Total equals subtotal plus tax
     * Expected: Total = Subtotal + Tax
     */
    @Test(groups = {"regression"}, priority = 7,
            description = "Verify total equals subtotal plus tax")
    public void testVerifyTotalEqualsSubtotalPlusTax() {
        logger.info("Test: verifyTotalEqualsSubtotalPlusTax");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();
        checkoutStepTwo = checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345").clickContinue();

        assertTrue(checkoutStepTwo.verifyTotalCalculation(),
                "Total should equal subtotal plus tax");
    }

    /**
     * Test Case: Cancel checkout returns to cart
     * Expected: Should return to cart page
     */
    @Test(groups = {"regression"}, priority = 8,
            description = "Verify cancel on step one returns to cart")
    public void testVerifyCancelCheckoutReturnsToCart() {
        logger.info("Test: verifyCancelCheckoutReturnsToCart");

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();

        cartPage = checkoutStepOne.clickCancel();

        assertTrue(driver.getCurrentUrl().contains("cart"),
                "Should return to cart page");
    }

    /**
     * Test Case: Checkout with multiple items
     * Expected: Order should be successfully placed with all items
     */
    @Test(dataProvider = "checkoutData", dataProviderClass = TestDataProvider.class,
            groups = {"regression"}, priority = 9,
            description = "Parameterized checkout test with various user data")
    public void testCheckoutWithCheckoutData(String firstName, String lastName, String postalCode) {
        logger.info("Test: checkoutWithCheckoutData - " + firstName + " " + lastName);

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();

        checkoutStepTwo = checkoutStepOne.fillCheckoutInfo(firstName, lastName, postalCode).clickContinue();

        assertTrue(checkoutStepTwo.verifyTotalCalculation(),
                "Total calculation should be correct");
    }

    /**
     * Test Case: Verify all step 1 elements displayed
     * Expected: All required elements should be visible
     */
    @Test(groups = {"regression"}, priority = 10,
            description = "Verify all checkout step 1 elements are displayed")
    public void testVerifyCheckoutStep1ElementsDisplayed() {
        logger.info("Test: verifyCheckoutStep1ElementsDisplayed");

        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(checkoutStepOne.isContinueButtonDisplayed(),
                "Continue button should be displayed");
        softAssert.assertTrue(checkoutStepOne.isCancelButtonDisplayed(),
                "Cancel button should be displayed");
        softAssert.assertAll();
    }

    /**
     * Test Case: Verify all step 2 elements displayed
     * Expected: All pricing elements should be visible
     */
    @Test(groups = {"regression"}, priority = 11,
            description = "Verify all checkout step 2 elements are displayed")
    public void testVerifyCheckoutStep2ElementsDisplayed() {
        logger.info("Test: verifyCheckoutStep2ElementsDisplayed");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();
        checkoutStepTwo = checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345").clickContinue();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(checkoutStepTwo.isSubtotalDisplayed(),
                "Subtotal should be displayed");
        softAssert.assertTrue(checkoutStepTwo.isTaxDisplayed(),
                "Tax should be displayed");
        softAssert.assertTrue(checkoutStepTwo.isTotalDisplayed(),
                "Total should be displayed");
        softAssert.assertTrue(checkoutStepTwo.isFinishButtonDisplayed(),
                "Finish button should be displayed");
        softAssert.assertAll();
    }

    /**
     * Test Case: Verify pricing values are positive
     * Expected: All prices should be greater than 0
     */
    @Test(groups = {"regression"}, priority = 12,
            description = "Verify all pricing values are positive")
    public void testVerifyPricingValuesPositive() {
        logger.info("Test: verifyPricingValuesPositive");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        cartPage = inventoryPage.clickCart();
        checkoutStepOne = cartPage.clickCheckout();
        checkoutStepTwo = checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345").clickContinue();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(checkoutStepTwo.getSubtotalAsDouble() > 0,
                "Subtotal should be positive");
        softAssert.assertTrue(checkoutStepTwo.getTaxAsDouble() >= 0,
                "Tax should be non-negative");
        softAssert.assertTrue(checkoutStepTwo.getTotalAsDouble() > 0,
                "Total should be positive");
        softAssert.assertAll();
    }

    /**
     * Test Case: Complete checkout flow with multiple items
     * Expected: Order should succeed with all verification
     */
    @Test(groups = {"regression"}, priority = 13,
            description = "Verify complete checkout with multiple items")
    public void testCompleteCheckoutWithMultipleItems() {
        logger.info("Test: completeCheckoutWithMultipleItems");
        List<String> productNames = inventoryPage.getProductNames();

        // Add 3 products
        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));
        inventoryPage.addProductToCart(productNames.get(2));

        cartPage = inventoryPage.clickCart();
        assertEquals(cartPage.getCartItemCount(), 3, "Should have 3 items in cart");

        checkoutStepOne = cartPage.clickCheckout();
        checkoutStepTwo = checkoutStepOne.fillCheckoutInfo("Jane", "Smith", "98765").clickContinue();

        assertEquals(checkoutStepTwo.getItemCount(), 3, "Order should have 3 items");
        assertTrue(checkoutStepTwo.verifyTotalCalculation(),
                "Total calculation should be correct");

        CheckoutCompletePage completePage = checkoutStepTwo.clickFinish();
        assertTrue(completePage.verifyOrderCompletion(),
                "Order completion should be verified");
    }
}
