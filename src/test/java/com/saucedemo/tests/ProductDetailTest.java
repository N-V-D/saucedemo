package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductDetailPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;

/**
 * Test class for SauceDemo product detail page functionality.
 * Contains tests for product information display and navigation.
 */
public class ProductDetailTest extends BaseTest {

    protected InventoryPage inventoryPage;
    protected ProductDetailPage productDetailPage;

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
     * Test Case: Verify product name on detail page
     * Expected: Product name should be displayed and match inventory
     */
    @Test(groups = {"smoke", "regression"}, priority = 1,
            description = "Verify product name is displayed on detail page")
    public void testVerifyProductNameOnDetailPage() {
        logger.info("Test: verifyProductNameOnDetailPage");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);

        String detailPageName = productDetailPage.getProductName();
        assertEquals(detailPageName, productName,
                "Product name on detail page should match inventory name");
    }

    /**
     * Test Case: Verify product price on detail page
     * Expected: Product price should be displayed and not empty
     */
    @Test(groups = {"smoke", "regression"}, priority = 2,
            description = "Verify product price is displayed on detail page")
    public void testVerifyProductPriceOnDetailPage() {
        logger.info("Test: verifyProductPriceOnDetailPage");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);
        String price = productDetailPage.getProductPrice();

        assertNotNull(price, "Product price should not be null");
        assertFalse(price.isEmpty(), "Product price should not be empty");
        assertTrue(price.contains("$"), "Price should contain currency symbol");
    }

    /**
     * Test Case: Verify product description exists
     * Expected: Product description should be displayed and not empty
     */
    @Test(groups = {"regression"}, priority = 3,
            description = "Verify product description exists")
    public void testVerifyProductDescriptionNotEmpty() {
        logger.info("Test: verifyProductDescriptionNotEmpty");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);

        assertTrue(productDetailPage.isDescriptionNotEmpty(),
                "Product description should not be empty");
    }

    /**
     * Test Case: Verify product image is displayed
     * Expected: Product image should be visible
     */
    @Test(groups = {"smoke", "regression"}, priority = 4,
            description = "Verify product image is displayed")
    public void testVerifyProductImageDisplayed() {
        logger.info("Test: verifyProductImageDisplayed");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);

        assertTrue(productDetailPage.isImageDisplayed(),
                "Product image should be displayed");
        
        String imageSrc = productDetailPage.getImageSource();
        assertNotNull(imageSrc, "Image source should not be null");
        assertFalse(imageSrc.isEmpty(), "Image source should not be empty");
    }

    /**
     * Test Case: Verify back button returns to inventory
     * Expected: Clicking back button should return to inventory page
     */
    @Test(groups = {"smoke", "regression"}, priority = 5,
            description = "Verify back button returns to inventory")
    public void testVerifyBackButtonReturnsToInventory() {
        logger.info("Test: verifyBackButtonReturnsToInventory");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);
        assertTrue(productDetailPage.isBackButtonDisplayed(),
                "Back button should be displayed");

        inventoryPage = productDetailPage.goBack();

        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Should return to inventory page");
    }

    /**
     * Test Case: Verify add to cart button is displayed
     * Expected: Add to cart button should be visible
     */
    @Test(groups = {"regression"}, priority = 6,
            description = "Verify add to cart button is displayed")
    public void testVerifyAddToCartButtonDisplayed() {
        logger.info("Test: verifyAddToCartButtonDisplayed");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);

        assertTrue(productDetailPage.isAddToCartButtonDisplayed(),
                "Add to cart button should be displayed");
    }

    /**
     * Test Case: Verify price format (has 2 decimal places)
     * Expected: Product price should follow currency format
     */
    @Test(groups = {"regression"}, priority = 7,
            description = "Verify price has correct currency format")
    public void testVerifyPriceFormat() {
        logger.info("Test: verifyPriceFormat");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);
        String price = productDetailPage.getProductPrice();

        // Price should match format like "$29.99"
        assertTrue(price.matches("\\$\\d+\\.\\d{2}"),
                "Price should be in format $XX.XX");
    }

    /**
     * Test Case: Verify price can be parsed as double
     * Expected: Price string should be convertible to double
     */
    @Test(groups = {"regression"}, priority = 8,
            description = "Verify price can be parsed as decimal number")
    public void testVerifyPriceCanBeParsed() {
        logger.info("Test: verifyPriceCanBeParsed");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);
        double price = productDetailPage.getPriceAsDouble();

        assertTrue(price > 0, "Price should be greater than 0");
    }

    /**
     * Test Case: Add product to cart from detail page
     * Expected: Cart should increment after adding
     */
    @Test(groups = {"regression"}, priority = 9,
            description = "Verify product can be added to cart from detail page")
    public void testAddProductToCartFromDetailPage() {
        logger.info("Test: addProductToCartFromDetailPage");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);
        var cartPage = productDetailPage.addToCart();

        assertTrue(cartPage.isItemInCart(productName),
                "Product should be in cart");
    }

    /**
     * Test Case: Verify all detail page elements
     * Expected: All key elements should be displayed
     */
    @Test(groups = {"regression"}, priority = 10,
            description = "Verify all product detail elements are displayed")
    public void testVerifyAllDetailPageElementsDisplayed() {
        logger.info("Test: verifyAllDetailPageElementsDisplayed");
        String productName = inventoryPage.getFirstProductName();

        productDetailPage = inventoryPage.clickProduct(productName);

        assertTrue(productDetailPage.getProductName().length() > 0,
                "Product name should exist");
        assertTrue(productDetailPage.getProductDescription().length() > 0,
                "Product description should exist");
        assertTrue(productDetailPage.getProductPrice().length() > 0,
                "Product price should exist");
        assertTrue(productDetailPage.isImageDisplayed(),
                "Product image should be displayed");
        assertTrue(productDetailPage.isAddToCartButtonDisplayed(),
                "Add to cart button should be displayed");
        assertTrue(productDetailPage.isBackButtonDisplayed(),
                "Back button should be displayed");
    }
}
