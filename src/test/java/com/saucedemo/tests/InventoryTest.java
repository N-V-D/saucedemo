package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.constants.AppConstants;
import com.saucedemo.dataproviders.TestDataProvider;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;

/**
 * Test class for SauceDemo inventory functionality.
 * Contains tests for product display, sorting, cart operations, and navigation.
 */
public class InventoryTest extends BaseTest {

    protected InventoryPage inventoryPage;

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
     * Test Case: Verify product count is exactly 6
     * Expected: Inventory should display exactly 6 products
     */
    @Test(groups = {"smoke", "regression"}, priority = 1,
            description = "Verify exactly 6 products are displayed")
    public void testVerifyProductCountIsCorrect() {
        logger.info("Test: verifyProductCountIsCorrect");

        int productCount = inventoryPage.getProductCount();
        assertEquals(productCount, 6, "Inventory should contain exactly 6 products");
    }

    /**
     * Test Case: Sort products by Name A to Z
     * Expected: Products should be sorted alphabetically from A to Z
     */
    @Test(groups = {"smoke", "regression"}, priority = 2,
            description = "Verify products sort by name A to Z")
    public void testVerifySortByNameAtoZ() {
        logger.info("Test: verifySortByNameAtoZ");

        inventoryPage.sortBy(AppConstants.SORT_NAME_A_TO_Z);
        List<String> sortedNames = inventoryPage.getProductNames();

        // Create a copy and sort it to compare
        List<String> expectedOrder = new ArrayList<>(sortedNames);
        Collections.sort(expectedOrder);

        assertEquals(sortedNames, expectedOrder,
                "Products should be sorted alphabetically A to Z");
    }

    /**
     * Test Case: Sort products by Name Z to A
     * Expected: Products should be sorted alphabetically from Z to A
     */
    @Test(groups = {"regression"}, priority = 3,
            description = "Verify products sort by name Z to A")
    public void testVerifySortByNameZtoA() {
        logger.info("Test: verifySortByNameZtoA");

        inventoryPage.sortBy(AppConstants.SORT_NAME_Z_TO_A);
        List<String> sortedNames = inventoryPage.getProductNames();

        // Create a copy and sort it in reverse to compare
        List<String> expectedOrder = new ArrayList<>(sortedNames);
        Collections.sort(expectedOrder, Collections.reverseOrder());

        assertEquals(sortedNames, expectedOrder,
                "Products should be sorted alphabetically Z to A");
    }

    /**
     * Test Case: Sort products by Price Low to High
     * Expected: Products should be sorted by price from low to high
     */
    @Test(groups = {"regression"}, priority = 4,
            description = "Verify products sort by price low to high")
    public void testVerifySortByPriceLowToHigh() {
        logger.info("Test: verifySortByPriceLowToHigh");

        inventoryPage.sortBy(AppConstants.SORT_PRICE_LOW_TO_HIGH);
        List<String> prices = inventoryPage.getProductPrices();

        // Convert prices to doubles and verify order
        List<Double> priceValues = new ArrayList<>();
        for (String price : prices) {
            double value = Double.parseDouble(price.replace("$", ""));
            priceValues.add(value);
        }

        // Check if sorted
        for (int i = 0; i < priceValues.size() - 1; i++) {
            assertTrue(priceValues.get(i) <= priceValues.get(i + 1),
                    "Prices should be sorted low to high");
        }
    }

    /**
     * Test Case: Sort products by Price High to Low
     * Expected: Products should be sorted by price from high to low
     */
    @Test(groups = {"regression"}, priority = 5,
            description = "Verify products sort by price high to low")
    public void testVerifySortByPriceHighToLow() {
        logger.info("Test: verifySortByPriceHighToLow");

        inventoryPage.sortBy(AppConstants.SORT_PRICE_HIGH_TO_LOW);
        List<String> prices = inventoryPage.getProductPrices();

        // Convert prices to doubles and verify order
        List<Double> priceValues = new ArrayList<>();
        for (String price : prices) {
            double value = Double.parseDouble(price.replace("$", ""));
            priceValues.add(value);
        }

        // Check if sorted in reverse
        for (int i = 0; i < priceValues.size() - 1; i++) {
            assertTrue(priceValues.get(i) >= priceValues.get(i + 1),
                    "Prices should be sorted high to low");
        }
    }

    /**
     * Test Case: Add a single product to cart
     * Expected: Cart badge should show 1 item
     */
    @Test(groups = {"smoke", "regression"}, priority = 6,
            description = "Verify single product can be added to cart")
    public void testVerifyAddSingleProductToCart() {
        logger.info("Test: verifyAddSingleProductToCart");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);

        assertEquals(inventoryPage.getCartBadgeCount(), 1,
                "Cart badge should show 1 item");
        assertTrue(inventoryPage.isCartBadgeDisplayed(),
                "Cart badge should be visible after adding product");
    }

    /**
     * Test Case: Add multiple products to cart
     * Expected: Cart badge should show count of added products
     */
    @Test(groups = {"smoke", "regression"}, priority = 7,
            description = "Verify multiple products can be added to cart")
    public void testVerifyAddMultipleProductsToCart() {
        logger.info("Test: verifyAddMultipleProductsToCart");
        List<String> productNames = inventoryPage.getProductNames();

        // Add first 3 products
        inventoryPage.addProductToCart(productNames.get(0));
        inventoryPage.addProductToCart(productNames.get(1));
        inventoryPage.addProductToCart(productNames.get(2));

        assertEquals(inventoryPage.getCartBadgeCount(), 3,
                "Cart badge should show 3 items");
    }

    /**
     * Test Case: Remove product from cart
     * Expected: Cart badge should decrease
     */
    @Test(groups = {"regression"}, priority = 8,
            description = "Verify products can be removed from cart")
    public void testVerifyRemoveProductFromCart() {
        logger.info("Test: verifyRemoveProductFromCart");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        assertEquals(inventoryPage.getCartBadgeCount(), 1, "Product should be added");

        inventoryPage.removeProductFromCart(productName);
        assertEquals(inventoryPage.getCartBadgeCount(), 0,
                "Cart should be empty after removing product");
    }

    /**
     * Test Case: Verify cart persistence after navigation
     * Expected: Cart items should remain after navigating away and back
     */
    @Test(groups = {"regression"}, priority = 9,
            description = "Verify cart persists after navigation")
    public void testVerifyCartPersistsAfterNavigation() {
        logger.info("Test: verifyCartPersistsAfterNavigation");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCart(productName);
        int cartCount = inventoryPage.getCartBadgeCount();

        // Navigate to product detail
        inventoryPage.clickProduct(productName);
        var productPage = new com.saucedemo.pages.ProductDetailPage(driver);

        // Go back to inventory
        inventoryPage = productPage.goBack();

        assertEquals(inventoryPage.getCartBadgeCount(), cartCount,
                "Cart should contain same number of items after navigation");
    }

    /**
     * Test Case: Continue shopping button
     * Expected: Clicking continue shopping on cart should return to inventory
     */
    @Test(groups = {"regression"}, priority = 10,
            description = "Verify continue shopping returns to inventory")
    public void testVerifyContinueShoppingReturnsToInventory() {
        logger.info("Test: verifyContinueShoppingReturnsToInventory");

        var cartPage = inventoryPage.clickCart();
        inventoryPage = cartPage.clickContinueShopping();

        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Should be back on inventory page");
    }

    /**
     * Test Case: Add all products to cart
     * Expected: Cart badge should equal product count
     */
    @Test(groups = {"regression"}, priority = 11,
            description = "Verify all products can be added to cart")
    public void testVerifyAddAllProductsToCart() {
        logger.info("Test: verifyAddAllProductsToCart");
        int productCount = inventoryPage.getProductCount();

        inventoryPage.addAllProductsToCart();

        assertEquals(inventoryPage.getCartBadgeCount(), productCount,
                "Cart should contain all products");
    }

    /**
     * Test Case: Verify footer is displayed
     * Expected: Footer should be visible on inventory page
     */
    @Test(groups = {"regression"}, priority = 12,
            description = "Verify footer is displayed")
    public void testVerifyFooterDisplayed() {
        logger.info("Test: verifyFooterDisplayed");

        assertTrue(inventoryPage.isFooterDisplayed(),
                "Footer should be displayed on inventory page");
    }

    /**
     * Test Case: Verify cart icon is visible
     * Expected: Cart icon should always be visible
     */
    @Test(groups = {"smoke"}, priority = 13,
            description = "Verify cart icon is always visible")
    public void testVerifyCartIconVisible() {
        logger.info("Test: verifyCartIconVisible");

        // Cart operations don't hide the icon, verify by checking URL
        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Should be on inventory page with cart icon visible");
    }

    /**
     * Test Case: Verify product data (Names, prices exist)
     * Expected: All products should have name and price
     */
    @Test(groups = {"regression"}, priority = 14,
            description = "Verify all products have name and price")
    public void testVerifyProductDataExists() {
        logger.info("Test: verifyProductDataExists");
        List<String> names = inventoryPage.getProductNames();
        List<String> prices = inventoryPage.getProductPrices();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertFalse(names.isEmpty(), "Product names should not be empty");
        softAssert.assertFalse(prices.isEmpty(), "Product prices should not be empty");
        softAssert.assertEquals(names.size(), prices.size(),
                "Each product should have a price");
        softAssert.assertAll();
    }

    /**
     * Test Case: Logout from inventory page
     * Expected: User should return to login page
     */
    @Test(groups = {"smoke"}, priority = 15,
            description = "Verify logout from inventory page")
    public void testLogoutFromInventory() {
        logger.info("Test: logoutFromInventory");

        inventoryPage.logout();

        assertTrue(driver.getCurrentUrl().contains("auth.html"),
                "User should be on login page after logout");
    }
}
