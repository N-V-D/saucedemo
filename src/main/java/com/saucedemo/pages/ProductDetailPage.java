package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Product Detail page object for SauceDemo application.
 * Handles all interactions on the individual product details page.
 */
public class ProductDetailPage extends BasePage {

    // WebElement locators
    @FindBy(xpath = "//div[@class='inventory_details_name']")
    private WebElement productName;

    @FindBy(xpath = "//div[@class='inventory_details_desc']")
    private WebElement productDescription;

    @FindBy(xpath = "//div[@class='inventory_details_price']")
    private WebElement productPrice;

    @FindBy(xpath = "//img[@class='inventory_details_img']")
    private WebElement productImage;

    @FindBy(xpath = "//button[contains(text(), 'Add to cart')]")
    private WebElement addToCartButton;

    @FindBy(id = "back-to-products")
    private WebElement backButton;

    /**
     * Constructor for ProductDetailPage.
     *
     * @param driver the WebDriver instance
     */
    public ProductDetailPage(WebDriver driver) {
        super(driver);
        logger.info("ProductDetailPage initialized");
    }

    /**
     * Gets the product name.
     *
     * @return the product name displayed on the page
     */
    public String getProductName() {
        logger.info("Getting product name");
        return getText(productName);
    }

    /**
     * Gets the product description.
     *
     * @return the product description
     */
    public String getProductDescription() {
        logger.info("Getting product description");
        return getText(productDescription);
    }

    /**
     * Gets the product price.
     *
     * @return the product price
     */
    public String getProductPrice() {
        logger.info("Getting product price");
        return getText(productPrice);
    }

    /**
     * Checks if the product image is displayed.
     *
     * @return true if the image is visible
     */
    public boolean isImageDisplayed() {
        logger.info("Checking if product image is displayed");
        return isDisplayed(productImage);
    }

    /**
     * Gets the image source URL.
     *
     * @return the image source URL
     */
    public String getImageSource() {
        logger.info("Getting product image source");
        return getAttribute(productImage, "src");
    }

    /**
     * Checks if the description is not empty.
     *
     * @return true if description has content
     */
    public boolean isDescriptionNotEmpty() {
        logger.info("Checking if description is not empty");
        String description = getProductDescription();
        return description != null && !description.trim().isEmpty();
    }

    /**
     * Adds the product to cart.
     *
     * @return CartPage after adding to cart
     */
    public CartPage addToCart() {
        logger.info("Adding product to cart");
        click(addToCartButton);
        return new CartPage(driver);
    }

    /**
     * Goes back to the inventory page.
     *
     * @return InventoryPage after clicking back button
     */
    public InventoryPage goBack() {
        logger.info("Going back to inventory page");
        click(backButton);
        return new InventoryPage(driver);
    }

    /**
     * Checks if the add to cart button is displayed.
     *
     * @return true if the button is visible
     */
    public boolean isAddToCartButtonDisplayed() {
        logger.info("Checking if add to cart button is displayed");
        return isDisplayed(addToCartButton);
    }

    /**
     * Checks if the back button is displayed.
     *
     * @return true if the button is visible
     */
    public boolean isBackButtonDisplayed() {
        logger.info("Checking if back button is displayed");
        return isDisplayed(backButton);
    }

    /**
     * Gets the price as a double value.
     *
     * @return the price as double, 0 if cannot parse
     */
    public double getPriceAsDouble() {
        logger.info("Getting product price as double");
        try {
            String priceText = getProductPrice().replace("$", "").trim();
            return Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            logger.error("Could not parse price as double: " + e.getMessage());
            return 0;
        }
    }
}
