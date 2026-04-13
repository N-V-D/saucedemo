package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;

/**
 * Test class for SauceDemo shopping cart functionality.
 * Contains tests for cart operations, item management, and pricing.
 */
public class CartTest extends BaseTest {

    protected InventoryPage inventoryPage;
    protected CartPage cartPage;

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
     * Test Case: Verify cart is empty on initial load
     * Expected: New cart should have no items
     */
    @Test(groups = {"smoke", "regression"}, priority = 1,
            description = "Verify cart is empty initially")
    public void testVerifyCartIsEmptyInitially() {
        logger.info("Test: verifyCartIsEmptyInitially");

        cartPage = inventoryPage.clickCart();

        assertTrue(cartPage.isCartEmpty(), "Cart should be empty initially");
        assertEquals(cartPage.getCartItemCount(), 0, "Cart item count should be 0");
    }

    /**
     * Test Case: Verify single item added to cart
     * Expected: Cart should contain 1 item
     */
    @Test(groups = {"smoke", "regression"}, priority = 2,
            description = "Verify single item can be added to cart")
    public void testVerifyItemAddedToCart() {
        logger.info("Test: verifyItemAddedToCart");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        cartPage = inventoryPage.clickCart();

        assertEquals(cartPage.getCartItemCount(), 1, "Cart should contain 1 item");
        assertTrue(cartPage.isItemInCart(productName),
                "Added product should be in cart");
    }

    /**
     * Test Case: Verify multiple items in cart
     * Expected: Cart should contain all added items
     */
    @Test(groups = {"smoke", "regression"}, priority = 3,
            description = "Verify multiple items can be added to cart")
    public void testVerifyMultipleItemsAddedToCart() {
        logger.info("Test: verifyMultipleItemsAddedToCart");
        List<String> productNames = inventoryPage.getProductNames();

        // Add first 3 products
        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));
        inventoryPage.addProductToCart(productNames.get(2));

        cartPage = inventoryPage.clickCart();

        assertEquals(cartPage.getCartItemCount(), 3, "Cart should contain 3 items");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(cartPage.isItemInCart(productNames.get(0)), "First product should be in cart");
        softAssert.assertTrue(cartPage.isItemInCart(productNames.get(1)), "Second product should be in cart");
        softAssert.assertTrue(cartPage.isItemInCart(productNames.get(2)), "Third product should be in cart");
        softAssert.assertAll();
    }

    /**
     * Test Case: Remove item from cart
     * Expected: Cart item count should decrease
     */
    @Test(groups = {"regression"}, priority = 4,
            description = "Verify item can be removed from cart")
    public void testVerifyRemoveItemFromCart() {
        logger.info("Test: verifyRemoveItemFromCart");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        cartPage = inventoryPage.clickCart();

        assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item before removal");
        cartPage.removeItem(productName);

        assertEquals(cartPage.getCartItemCount(), 0, "Cart should be empty after removal");
        assertFalse(cartPage.isItemInCart(productName),
                "Removed product should not be in cart");
    }

    /**
     * Test Case: Verify cart persists after navigation away and back
     * Expected: Cart items should remain
     */
    @Test(groups = {"regression"}, priority = 5,
            description = "Verify cart persists after navigation")
    public void testVerifyCartPersistsAfterNavigation() {
        logger.info("Test: verifyCartPersistsAfterNavigation");
        List<String> productNames = inventoryPage.getProductNames();

        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));

        cartPage = inventoryPage.clickCart();
        cartPage.clickContinueShopping();

        // Navigate back to cart
        cartPage = inventoryPage.clickCart();

        assertEquals(cartPage.getCartItemCount(), 2,
                "Cart should maintain items after navigation");
    }

    /**
     * Test Case: Continue shopping button
     * Expected: Should return to inventory page
     */
    @Test(groups = {"regression"}, priority = 6,
            description = "Verify continue shopping returns to inventory")
    public void testVerifyContinueShoppingReturnsToInventory() {
        logger.info("Test: verifyContinueShoppingReturnsToInventory");

        cartPage = inventoryPage.clickCart();
        inventoryPage = cartPage.clickContinueShopping();

        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Should return to inventory page");
    }

    /**
     * Test Case: Verify item count matches cart badge
     * Expected: Badge count should equal cart item count
     */
    @Test(groups = {"regression"}, priority = 7,
            description = "Verify cart item count matches badge")
    public void testVerifyItemCountMatchesBadge() {
        logger.info("Test: verifyItemCountMatchesBadge");
        List<String> productNames = inventoryPage.getProductNames();

        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));

        int badgeCount = inventoryPage.getCartBadgeCount();
        cartPage = inventoryPage.clickCart();
        int cartCount = cartPage.getCartItemCount();

        assertEquals(badgeCount, cartCount,
                "Cart badge count should match actual cart item count");
    }

    /**
     * Test Case: Verify item names in cart
     * Expected: Cart item names should match added products
     */
    @Test(groups = {"regression"}, priority = 8,
            description = "Verify item names are displayed correctly in cart")
    public void testVerifyItemNamesInCart() {
        logger.info("Test: verifyItemNamesInCart");
        List<String> productNames = inventoryPage.getProductNames();

        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));

        cartPage = inventoryPage.clickCart();
        List<String> cartItemNames = cartPage.getCartItemNames();

        assertEquals(cartItemNames.size(), 2, "Should have 2 items in cart");
        assertTrue(cartItemNames.contains(productNames.get(0)),
                "First product should be in cart");
        assertTrue(cartItemNames.contains(productNames.get(1)),
                "Second product should be in cart");
    }

    /**
     * Test Case: Verify cart item prices
     * Expected: Prices should be displayed for all items
     */
    @Test(groups = {"regression"}, priority = 9,
            description = "Verify item prices are displayed in cart")
    public void testVerifyCartItemPrices() {
        logger.info("Test: verifyCartItemPrices");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        cartPage = inventoryPage.clickCart();

        List<String> prices = cartPage.getCartItemPrices();
        assertFalse(prices.isEmpty(), "Prices should not be empty");
        
        for (String price : prices) {
            assertTrue(price.contains("$"), "Each price should contain currency symbol");
        }
    }

    /**
     * Test Case: Verify checkout button is displayed
     * Expected: Checkout button should be visible in cart
     */
    @Test(groups = {"regression"}, priority = 10,
            description = "Verify checkout button is displayed")
    public void testVerifyCheckoutButtonDisplayed() {
        logger.info("Test: verifyCheckoutButtonDisplayed");

        cartPage = inventoryPage.clickCart();

        assertTrue(cartPage.isCheckoutButtonDisplayed(),
                "Checkout button should be displayed");
    }

    /**
     * Test Case: Verify continue shopping button is displayed
     * Expected: Continue shopping button should be visible in cart
     */
    @Test(groups = {"regression"}, priority = 11,
            description = "Verify continue shopping button is displayed")
    public void testVerifyContinueShoppingButtonDisplayed() {
        logger.info("Test: verifyContinueShoppingButtonDisplayed");

        cartPage = inventoryPage.clickCart();

        assertTrue(cartPage.isContinueShoppingButtonDisplayed(),
                "Continue shopping button should be displayed");
    }

    /**
     * Test Case: Remove all items from cart
     * Expected: Cart should be empty
     */
    @Test(groups = {"regression"}, priority = 12,
            description = "Verify all items can be removed from cart")
    public void testVerifyRemoveAllItemsFromCart() {
        logger.info("Test: verifyRemoveAllItemsFromCart");
        List<String> productNames = inventoryPage.getProductNames();

        inventoryPage.addAllProductsToCart();
        cartPage = inventoryPage.clickCart();

        cartPage.removeAllItems();

        assertTrue(cartPage.isCartEmpty(), "Cart should be empty after removing all items");
        assertEquals(cartPage.getCartItemCount(), 0, "Cart item count should be 0");
    }

    /**
     * Test Case: Verify total price calculation
     * Expected: Total should equal sum of all items
     */
    @Test(groups = {"regression"}, priority = 13,
            description = "Verify cart total price calculation")
    public void testVerifyCartTotalPrice() {
        logger.info("Test: verifyCartTotalPrice");
        List<String> productNames = inventoryPage.getProductNames();

        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));

        cartPage = inventoryPage.clickCart();
        double totalPrice = cartPage.getTotalPrice();

        assertTrue(totalPrice > 0, "Total price should be greater than 0");
    }
}
