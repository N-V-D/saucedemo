package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.constants.AppConstants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;
import java.util.ArrayList;

/**
 * Inventory page object for SauceDemo application.
 * Handles all interactions on the products inventory page.
 */
public class InventoryPage extends BasePage {

    // WebElement locators
    @FindBy(xpath = "//div[@class='inventory_item']")
    private List<WebElement> productList;

    @FindBy(xpath = "//select[@class='product_sort_container']")
    private WebElement sortDropdown;

    @FindBy(id = "shopping_cart_container")
    private WebElement cartIcon;

    @FindBy(xpath = "//span[@class='shopping_cart_badge']")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement burgerMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(xpath = "//footer")
    private WebElement footer;

    /**
     * Constructor for InventoryPage.
     *
     * @param driver the WebDriver instance
     */
    public InventoryPage(WebDriver driver) {
        super(driver);
        logger.info("InventoryPage initialized");
    }

    /**
     * Gets the total count of products on the page.
     *
     * @return the number of products
     */
    public int getProductCount() {
        logger.info("Getting product count");
        return productList.size();
    }

    /**
     * Gets all product names from the inventory.
     *
     * @return List of product names
     */
    public List<String> getProductNames() {
        logger.info("Getting all product names");
        List<String> productNames = new ArrayList<>();
        for (WebElement product : productList) {
            WebElement nameElement = product.findElement(By.xpath(".//div[@class='inventory_item_name']"));
            productNames.add(nameElement.getText());
        }
        return productNames;
    }

    /**
     * Gets all product prices from the inventory.
     *
     * @return List of product prices
     */
    public List<String> getProductPrices() {
        logger.info("Getting all product prices");
        List<String> productPrices = new ArrayList<>();
        for (WebElement product : productList) {
            WebElement priceElement = product.findElement(By.xpath(".//div[@class='inventory_item_price']"));
            productPrices.add(priceElement.getText());
        }
        return productPrices;
    }

    /**
     * Gets the first product name.
     *
     * @return the name of the first product
     */
    public String getFirstProductName() {
        logger.info("Getting first product name");
        if (!productList.isEmpty()) {
            WebElement firstProduct = productList.get(0);
            WebElement nameElement = firstProduct.findElement(By.xpath(".//div[@class='inventory_item_name']"));
            return nameElement.getText();
        }
        return "";
    }

    /**
     * Sorts products by the specified option.
     *
     * @param sortOption the sort option (e.g., "Name (A to Z)", "Price (low to high)")
     * @return this InventoryPage for method chaining
     */
    public InventoryPage sortBy(String sortOption) {
        logger.info("Sorting products by: " + sortOption);
        click(sortDropdown);
        By optionLocator = By.xpath("//option[text()='" + sortOption + "']");
        click(optionLocator);
        return this;
    }

    /**
     * Adds a product to cart by name.
     *
     * @param productName the name of the product to add
     * @return this InventoryPage for method chaining
     */
    public InventoryPage addProductToCart(String productName) {
        logger.info("Adding product to cart: " + productName);
        for (WebElement product : productList) {
            WebElement nameElement = product.findElement(By.xpath(".//div[@class='inventory_item_name']"));
            if (nameElement.getText().equals(productName)) {
                WebElement addButton = product.findElement(By.xpath(".//button[contains(text(), 'Add to cart')]"));
                click(addButton);
                logger.info("Product added to cart: " + productName);
                return this;
            }
        }
        logger.warn("Product not found: " + productName);
        return this;
    }

    /**
     * Removes a product from cart by name.
     *
     * @param productName the name of the product to remove
     * @return this InventoryPage for method chaining
     */
    public InventoryPage removeProductFromCart(String productName) {
        logger.info("Removing product from cart: " + productName);
        for (WebElement product : productList) {
            WebElement nameElement = product.findElement(By.xpath(".//div[@class='inventory_item_name']"));
            if (nameElement.getText().equals(productName)) {
                WebElement removeButton = product.findElement(By.xpath(".//button[contains(text(), 'Remove')]"));
                click(removeButton);
                logger.info("Product removed from cart: " + productName);
                return this;
            }
        }
        logger.warn("Product not found: " + productName);
        return this;
    }

    /**
     * Gets the cart badge count.
     *
     * @return the number displayed on the cart badge
     */
    public int getCartBadgeCount() {
        logger.info("Getting cart badge count");
        try {
            if (isDisplayed(cartBadge)) {
                String badgeText = getText(cartBadge);
                return Integer.parseInt(badgeText);
            }
        } catch (Exception e) {
            logger.warn("Cart badge not found or not a number");
        }
        return 0;
    }

    /**
     * Clicks on the cart icon to navigate to cart page.
     *
     * @return CartPage after clicking the cart icon
     */
    public CartPage clickCart() {
        logger.info("Clicking on cart icon");
        click(cartIcon);
        return new CartPage(driver);
    }

    /**
     * Clicks on the burger menu to open navigation menu.
     *
     * @return this InventoryPage for method chaining
     */
    public InventoryPage clickBurgerMenu() {
        logger.info("Clicking on burger menu");
        click(burgerMenu);
        return this;
    }

    /**
     * Logs out the user.
     *
     * @return LoginPage after logout
     */
    public LoginPage logout() {
        logger.info("Logging out");
        clickBurgerMenu();
        waitForVisibility(By.id("logout_sidebar_link"), AppConstants.MEDIUM_WAIT);
        click(logoutLink);
        return new LoginPage(driver);
    }

    /**
     * Adds all products to cart.
     *
     * @return this InventoryPage for method chaining
     */
    public InventoryPage addAllProductsToCart() {
        logger.info("Adding all products to cart");
        List<WebElement> addButtons = driver.findElements(By.xpath("//button[contains(text(), 'Add to cart')]"));
        for (WebElement button : addButtons) {
            click(button);
        }
        return this;
    }

    /**
     * Clicks on a product by name to view details.
     *
     * @param productName the name of the product
     * @return ProductDetailPage after clicking the product
     */
    public ProductDetailPage clickProduct(String productName) {
        logger.info("Clicking on product: " + productName);
        for (WebElement product : productList) {
            WebElement nameElement = product.findElement(By.xpath(".//div[@class='inventory_item_name']"));
            if (nameElement.getText().equals(productName)) {
                click(nameElement);
                return new ProductDetailPage(driver);
            }
        }
        logger.warn("Product not found: " + productName);
        return new ProductDetailPage(driver);
    }

    /**
     * Gets the footer text.
     *
     * @return the footer text
     */
    public String getFooterText() {
        logger.info("Getting footer text");
        return getText(footer);
    }

    /**
     * Checks if the footer is displayed.
     *
     * @return true if footer is visible
     */
    public boolean isFooterDisplayed() {
        logger.info("Checking if footer is displayed");
        return isDisplayed(footer);
    }

    /**
     * Checks if the cart badge is displayed.
     *
     * @return true if cart badge is visible
     */
    public boolean isCartBadgeDisplayed() {
        logger.info("Checking if cart badge is displayed");
        try {
            return isDisplayed(cartBadge);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Waits for products to load on the page.
     *
     * @return this InventoryPage for method chaining
     */
    public InventoryPage waitForProductsToLoad() {
        logger.info("Waiting for products to load");
        waitForVisibility(By.xpath("//div[@class='inventory_item']"), AppConstants.MEDIUM_WAIT);
        return this;
    }

    /**
     * Gets the product price by product name.
     *
     * @param productName the name of the product
     * @return the price of the product
     */
    public String getProductPrice(String productName) {
        logger.info("Getting price for product: " + productName);
        for (WebElement product : productList) {
            WebElement nameElement = product.findElement(By.xpath(".//div[@class='inventory_item_name']"));
            if (nameElement.getText().equals(productName)) {
                WebElement priceElement = product.findElement(By.xpath(".//div[@class='inventory_item_price']"));
                return priceElement.getText();
            }
        }
        return "";
    }

    /**
     * Removes all products from cart.
     *
     * @return this InventoryPage for method chaining
     */
    public InventoryPage removeAllProductsFromCart() {
        logger.info("Removing all products from cart");
        List<WebElement> removeButtons = driver.findElements(By.xpath("//button[contains(text(), 'Remove')]"));
        while (!removeButtons.isEmpty()) {
            click(removeButtons.get(0));
            removeButtons = driver.findElements(By.xpath("//button[contains(text(), 'Remove')]"));
        }
        return this;
    }
}
