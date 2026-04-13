package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutStepTwoPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertEquals;

/**
 * End-to-End test class for SauceDemo application.
 * Contains complete user journey tests covering login, shopping, and checkout.
 */
public class EndToEndTest extends BaseTest {

    /**
     * Test Case: Complete purchase flow - Single item
     * Expected: User can successfully login, add item, and complete checkout
     * Flow: Login → Add Product → Cart → Checkout → Order Confirmation
     */
    @Test(groups = {"smoke", "e2e"}, priority = 1,
            description = "Complete purchase flow for single item")
    public void testCompletePurchaseFlow() {
        logger.info("Test: completePurchaseFlow - E2E journey");

        // Step 1: Login
        logger.info("Step 1: Logging in as standard user");
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Verify inventory page loaded
        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "User should be on inventory page after login");
        assertEquals(inventoryPage.getProductCount(), 6,
                "Should display 6 products");

        // Step 2: Add product to cart
        logger.info("Step 2: Adding product to cart");
        String productName = inventoryPage.getFirstProductName();
        inventoryPage.addProductToCart(productName);
        assertEquals(inventoryPage.getCartBadgeCount(), 1,
                "Cart badge should show 1 item");

        // Step 3: View cart
        logger.info("Step 3: Viewing shopping cart");
        var cartPage = inventoryPage.clickCart();
        assertTrue(cartPage.isItemInCart(productName),
                "Product should be in cart");

        // Step 4: Proceed to checkout step 1
        logger.info("Step 4: Starting checkout (step 1)");
        var checkoutStepOne = cartPage.clickCheckout();
        assertTrue(driver.getCurrentUrl().contains("checkout-step-one"),
                "Should be on checkout step 1");

        // Step 5: Fill checkout information
        logger.info("Step 5: Filling checkout information");
        checkoutStepOne.fillCheckoutInfo("John", "Doe", "12345");

        // Step 6: Proceed to checkout step 2
        logger.info("Step 6: Proceeding to checkout step 2");
        CheckoutStepTwoPage checkoutStepTwo = checkoutStepOne.clickContinue();
        assertTrue(checkoutStepTwo.verifyTotalCalculation(),
                "Total calculation should be correct");

        // Step 7: Complete order
        logger.info("Step 7: Completing order");
        CheckoutCompletePage completePage = checkoutStepTwo.clickFinish();
        assertTrue(completePage.isOrderSuccessful(),
                "Order should be successfully placed");
        assertTrue(driver.getCurrentUrl().contains("checkout-complete"),
                "Should be on order complete page");

        logger.info("✓ Complete purchase flow successful!");
    }

    /**
     * Test Case: Multi-item purchase flow
     * Expected: User can add multiple items and complete checkout
     * Flow: Login → Add 3 Items → Cart → Checkout → Order Confirmation
     */
    @Test(groups = {"e2e"}, priority = 2,
            description = "Purchase flow with multiple items")
    public void testMultiItemPurchaseFlow() {
        logger.info("Test: multiItemPurchaseFlow - E2E journey with multiple items");

        // Step 1: Login
        logger.info("Step 1: Logging in");
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Step 2: Get product list and add 3 items
        logger.info("Step 2: Adding 3 products to cart");
        List<String> productNames = inventoryPage.getProductNames();
        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));
        inventoryPage.addProductToCart(productNames.get(2));

        // Verify cart has 3 items
        assertEquals(inventoryPage.getCartBadgeCount(), 3,
                "Cart should have 3 items");

        // Step 3: View cart and verify items
        logger.info("Step 3: Verifying cart contents");
        var cartPage = inventoryPage.clickCart();
        assertEquals(cartPage.getCartItemCount(), 3,
                "Cart should contain 3 items");

        for (String productName : productNames.subList(0, 3)) {
            assertTrue(cartPage.isItemInCart(productName),
                    "Product should be in cart: " + productName);
        }

        // Step 4: Checkout step 1
        logger.info("Step 4: Proceeding to checkout");
        var checkoutStepOne = cartPage.clickCheckout();

        // Step 5: Fill and submit checkout info
        logger.info("Step 5: Submitting checkout information");
        checkoutStepOne.fillCheckoutInfo("Jane", "Smith", "54321");

        // Step 6: Verify order summary
        logger.info("Step 6: Verifying order summary");
        CheckoutStepTwoPage checkoutStepTwo = checkoutStepOne.clickContinue();
        assertEquals(checkoutStepTwo.getItemCount(), 3,
                "Order should have 3 items");
        assertTrue(checkoutStepTwo.verifyTotalCalculation(),
                "Total calculation should be correct");

        // Step 7: Complete order
        logger.info("Step 7: Finalizing order");
        CheckoutCompletePage completePage = checkoutStepTwo.clickFinish();
        assertTrue(completePage.verifyOrderCompletion(),
                "Order should be completed successfully");

        logger.info("✓ Multi-item purchase flow successful!");
    }

    /**
     * Test Case: Problem user purchase attempt
     * Expected: Problem user can login, add items, and complete checkout
     * (Problem user may have visual/rendering glitches but checkout should work)
     * Flow: Login (problem user) → Add Items → Checkout → Order Confirmation
     */
    @Test(groups = {"e2e"}, priority = 3,
            description = "Purchase flow with problem user account")
    public void testProblemUserPurchaseAttempt() {
        logger.info("Test: problemUserPurchaseAttempt - E2E with problem user");

        // Step 1: Login as problem user
        logger.info("Step 1: Logging in as problem user");
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsProblemUser();
        inventoryPage.waitForProductsToLoad();

        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Problem user should be logged in on inventory page");

        // Step 2: Add products to cart
        logger.info("Step 2: Adding products to cart");
        List<String> productNames = inventoryPage.getProductNames();
        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));

        assertEquals(inventoryPage.getCartBadgeCount(), 2,
                "Problem user cart should have 2 items");

        // Step 3: Navigate to cart
        logger.info("Step 3: Viewing cart");
        var cartPage = inventoryPage.clickCart();
        assertEquals(cartPage.getCartItemCount(), 2,
                "Cart should have 2 items for problem user");

        // Step 4: Proceed to checkout
        logger.info("Step 4: Proceeding to checkout");
        var checkoutStepOne = cartPage.clickCheckout();

        // Step 5: Fill checkout information
        logger.info("Step 5: Filling checkout information for problem user");
        checkoutStepOne.fillCheckoutInfo("Robert", "Problem", "99999");

        // Step 6: Verify and complete checkout
        logger.info("Step 6: Completing checkout");
        CheckoutStepTwoPage checkoutStepTwo = checkoutStepOne.clickContinue();
        assertTrue(checkoutStepTwo.verifyTotalCalculation(),
                "Checkout calculation should be correct even for problem user");

        // Step 7: Finish order
        logger.info("Step 7: Finishing order");
        CheckoutCompletePage completePage = checkoutStepTwo.clickFinish();
        assertTrue(completePage.isOrderSuccessful(),
                "Problem user order should complete successfully");

        logger.info("✓ Problem user purchase flow successful!");
    }

    /**
     * Test Case: Product sorting and purchase
     * Expected: User can sort products, select, and complete purchase
     * Flow: Login → Sort Products → Add Item → Checkout
     */
    @Test(groups = {"e2e"}, priority = 4,
            description = "E2E with product sorting")
    public void testSortAndPurchaseFlow() {
        logger.info("Test: sortAndPurchaseFlow - E2E with sorting");

        // Step 1: Login
        logger.info("Step 1: Logging in");
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Step 2: Sort products by price low to high
        logger.info("Step 2: Sorting products by price");
        inventoryPage.sortBy("Price (low to high)");

        // Step 3: Add cheapest product to cart
        logger.info("Step 3: Adding cheapest product to cart");
        String firstProduct = inventoryPage.getFirstProductName();
        inventoryPage.addProductToCart(firstProduct);

        // Step 4: Proceed to checkout
        logger.info("Step 4: Proceeding to checkout");
        var cartPage = inventoryPage.clickCart();
        var checkoutStepOne = cartPage.clickCheckout();
        checkoutStepOne.fillCheckoutInfo("Test", "User", "00000");

        // Step 5: Complete order
        logger.info("Step 5: Completing order");
        CheckoutStepTwoPage checkoutStepTwo = checkoutStepOne.clickContinue();
        CheckoutCompletePage completePage = checkoutStepTwo.clickFinish();
        assertTrue(completePage.isOrderSuccessful(),
                "Order should complete after sorting products");

        logger.info("✓ Sort and purchase flow successful!");
    }
}
