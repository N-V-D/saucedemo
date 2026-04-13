package test.java.com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.constants.AppConstants;
import com.saucedemo.dataproviders.TestDataProvider;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutStepOnePage;
import com.saucedemo.pages.CheckoutStepTwoPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductDetailPage;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

/**
 * UI Validation test class for SauceDemo application.
 * Contains tests for visual elements, page titles, URLs, and UI consistency.
 */
public class UIValidationTest extends BaseTest {

    /**
     * Test Case: Verify login page title
     * Expected: Page title should be "Swag Labs"
     */
    @Test(groups = {"smoke", "regression"}, priority = 1,
            description = "Verify login page title")
    public void testVerifyLoginPageTitle() {
        logger.info("Test: verifyLoginPageTitle");

        LoginPage loginPage = new LoginPage(driver);
        String pageTitle = loginPage.getPageTitle();

        logger.info("Login page title: " + pageTitle);
        assertEquals(pageTitle, "Swag Labs",
                "Login page title should be 'Swag Labs'");

        logger.info("Login page title verified");
    }

    /**
     * Test Case: Verify inventory page URL
     * Expected: URL should contain "inventory"
     */
    @Test(groups = {"smoke", "regression"}, priority = 2,
            description = "Verify inventory page URL contains inventory path")
    public void testVerifyInventoryPageURL() {
        logger.info("Test: verifyInventoryPageURL");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        String currentUrl = driver.getCurrentUrl();
        logger.info("Current URL: " + currentUrl);

        assertTrue(currentUrl.contains("inventory"),
                "URL should contain 'inventory' path");

        logger.info("Inventory page URL verified");
    }

    /**
     * Test Case: Verify all product images load
     * Expected: All product images should be displayed on inventory page
     */
    @Test(groups = {"regression"}, priority = 3,
            description = "Verify all product images display without broken links")
    public void testVerifyAllProductImagesLoad() {
        logger.info("Test: verifyAllProductImagesLoad");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Navigate to each product and verify image
        List<String> productNames = inventoryPage.getProductNames();

        for (String productName : productNames) {
            logger.info("Checking product: " + productName);
            inventoryPage.clickProduct(productName);

            ProductDetailPage productPage = new ProductDetailPage(driver);
            assertTrue(productPage.isImageDisplayed(),
                    "Product image should be displayed for: " + productName);

            String imageSrc = productPage.getImageSource();
            assertNotNull(imageSrc,
                    "Product image source should not be null");
            logger.info("Image source for " + productName + ": " + imageSrc);

            productPage.goBack();
        }

        logger.info("All product images verified");
    }

    /**
     * Test Case: Verify cart icon always visible on inventory page
     * Expected: Cart icon should be visible throughout inventory page
     */
    @Test(groups = {"smoke", "regression"}, priority = 4,
            description = "Verify cart icon visibility on inventory page")
    public void testVerifyCartIconAlwaysVisible() {
        logger.info("Test: verifyCartIconAlwaysVisible");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Verify cart icon is visible
        assertTrue(inventoryPage.isCartBadgeDisplayed(),
                "Cart icon should be visible on inventory page");

        // Add some products
        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());

        // Verify cart is still visible with badge
        assertTrue(inventoryPage.isCartBadgeDisplayed(),
                "Cart icon should remain visible after adding product");

        logger.info("Cart icon visibility verified throughout page");
    }

    /**
     * Test Case: Verify footer text on inventory page
     * Expected: Footer should contain specific text
     */
    @Test(groups = {"regression"}, priority = 5,
            description = "Verify footer text display")
    public void testVerifyFooterText() {
        logger.info("Test: verifyFooterText");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        assertTrue(inventoryPage.isFooterDisplayed(),
                "Footer should be displayed on inventory page");

        String footerText = inventoryPage.getFooterText();
        logger.info("Footer text: " + footerText);

        assertTrue(footerText.length() > 0,
                "Footer should contain text");

        logger.info("Footer text verified");
    }

    /**
     * Test Case: Verify page titles across different pages
     * Expected: Each page should have appropriate title
     */
    @Test(dataProvider = "checkoutData", dataProviderClass = TestDataProvider.class,
            groups = {"regression"}, priority = 6,
            description = "Verify page titles on each checkout step")
    public void testVerifyPageTitleOnEachPage(String firstName, String lastName, String zip) {
        logger.info("Test: verifyPageTitleOnEachPage");

        LoginPage loginPage = new LoginPage(driver);
        assertEquals(loginPage.getPageTitle(), "Swag Labs",
                "Login page title should be 'Swag Labs'");

        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();
        assertEquals(inventoryPage.getPageTitle(), "Swag Labs",
                "Inventory page title should be 'Swag Labs'");

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        CartPage cartPage = inventoryPage.clickCart();
        assertEquals(cartPage.getPageTitle(), "Swag Labs",
                "Cart page title should be 'Swag Labs'");

        CheckoutStepOnePage checkoutStepOne = cartPage.clickCheckout();
        assertEquals(checkoutStepOne.getPageTitle(), "Swag Labs",
                "Checkout step 1 page title should be 'Swag Labs'");

        checkoutStepOne.fillCheckoutInfo(firstName, lastName, zip);
        CheckoutStepTwoPage checkoutStepTwo = checkoutStepOne.clickContinue();
        assertEquals(checkoutStepTwo.getPageTitle(), "Swag Labs",
                "Checkout step 2 page title should be 'Swag Labs'");

        CheckoutCompletePage completePage = checkoutStepTwo.clickFinish();
        assertEquals(completePage.getPageTitle(), "Swag Labs",
                "Order complete page title should be 'Swag Labs'");

        logger.info("All page titles verified correctly");
    }

    /**
     * Test Case: Verify all buttons are displayed on inventory page
     * Expected: Add to cart buttons should be visible for all products
     */
    @Test(groups = {"smoke"}, priority = 7,
            description = "Verify all action buttons are displayed")
    public void testVerifyAllActionButtonsDisplayed() {
        logger.info("Test: verifyAllActionButtonsDisplayed");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        List<String> productNames = inventoryPage.getProductNames();

        for (String productName : productNames) {
            inventoryPage.clickProduct(productName);
            ProductDetailPage productPage = new ProductDetailPage(driver);

            assertTrue(productPage.isAddToCartButtonDisplayed(),
                    "Add to cart button should be displayed for: " + productName);
            assertTrue(productPage.isBackButtonDisplayed(),
                    "Back button should be displayed for: " + productName);

            productPage.goBack();
        }

        logger.info("All action buttons verified");
    }

    /**
     * Test Case: Verify sorting dropdown options
     * Expected: All sort options should be available
     */
    @Test(groups = {"regression"}, priority = 8,
            description = "Verify sort dropdown contains all options")
    public void testVerifySortDropdownOptions() {
        logger.info("Test: verifySortDropdownOptions");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        // Verify each sort option can be selected
        String[] sortOptions = {
                AppConstants.SORT_NAME_AZ,
                AppConstants.SORT_NAME_ZA,
                AppConstants.SORT_PRICE_LH,
                AppConstants.SORT_PRICE_HL
        };

        for (String sortOption : sortOptions) {
            inventoryPage.sortBy(sortOption);
            logger.info("Successfully sorted by: " + sortOption);
        }

        logger.info("All sort options verified");
    }

    /**
     * Test Case: Verify checkout buttons are displayed
     * Expected: Checkout button should be visible in cart
     */
    @Test(groups = {"regression"}, priority = 9,
            description = "Verify checkout button is accessible")
    public void testVerifyCheckoutButtonAccessibility() {
        logger.info("Test: verifyCheckoutButtonAccessibility");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        inventoryPage.addProductToCart(inventoryPage.getFirstProductName());
        CartPage cartPage = inventoryPage.clickCart();

        assertTrue(cartPage.isCheckoutButtonDisplayed(),
                "Checkout button should be displayed in cart");
        assertTrue(cartPage.isContinueShoppingButtonDisplayed(),
                "Continue shopping button should be displayed in cart");

        logger.info("Checkout button accessibility verified");
    }

    /**
     * Test Case: Verify product count display
     * Expected: Product list should show exactly 6 products
     */
    @Test(groups = {"smoke", "regression"}, priority = 10,
            description = "Verify correct product count on inventory page")
    public void testVerifyProductCountDisplay() {
        logger.info("Test: verifyProductCountDisplay");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        inventoryPage.waitForProductsToLoad();

        int productCount = inventoryPage.getProductCount();
        logger.info("Product count: " + productCount);

        assertEquals(productCount, 6,
                "Inventory should display exactly 6 products");

        logger.info("Product count verified");
    }
}
