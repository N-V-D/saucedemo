package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import com.saucedemo.constants.AppConstants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.ArrayList;
import java.util.List;

/**
 * Cart page object for SauceDemo application.
 * Handles all interactions on the shopping cart page.
 */
public class CartPage extends BasePage {

    // WebElement locators
    @FindBy(xpath = "//div[@class='cart_item']")
    private List<WebElement> cartItems;

    @FindBy(xpath = "//div[@class='cart_item_label']//div[@class='inventory_item_name']")
    private List<WebElement> itemNames;

    @FindBy(xpath = "//div[@class='cart_item_label']//div[@class='inventory_item_price']")
    private List<WebElement> itemPrices;

    @FindBy(xpath = "//div[@class='cart_quantity']")
    private List<WebElement> itemQuantities;

    @FindBy(xpath = "//button[contains(text(), 'Remove')]")
    private List<WebElement> removeButtons;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(xpath = "//div[@class='cart_list']")
    private WebElement cartList;

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    /**
     * Constructor for CartPage.
     *
     * @param driver the WebDriver instance
     */
    public CartPage(WebDriver driver) {
        super(driver);
        logger.info("CartPage initialized");
    }

    /**
     * Gets the total count of items in the cart.
     *
     * @return the number of items in cart
     */
    public int getCartItemCount() {
        logger.info("Getting cart item count");
        return cartItems.size();
    }

    /**
     * Gets all item names from the cart.
     *
     * @return List of item names
     */
    public List<String> getCartItemNames() {
        logger.info("Getting all cart item names");
        List<String> names = new ArrayList<>();
        for (WebElement item : itemNames) {
            names.add(getText(item));
        }
        return names;
    }

    /**
     * Gets all item prices from the cart.
     *
     * @return List of item prices
     */
    public List<String> getCartItemPrices() {
        logger.info("Getting all cart item prices");
        List<String> prices = new ArrayList<>();
        for (WebElement item : itemPrices) {
            prices.add(getText(item));
        }
        return prices;
    }

    /**
     * Removes an item from the cart by name.
     *
     * @param itemName the name of the item to remove
     * @return this CartPage for method chaining
     */
    public CartPage removeItem(String itemName) {
        logger.info("Removing item from cart: " + itemName);
        for (int i = 0; i < itemNames.size(); i++) {
            if (getText(itemNames.get(i)).equals(itemName)) {
                click(removeButtons.get(i));
                logger.info("Item removed: " + itemName);
                return this;
            }
        }
        logger.warn("Item not found in cart: " + itemName);
        return this;
    }

    /**
     * Clicks the checkout button.
     *
     * @return CheckoutStepOnePage after clicking checkout
     */
    public CheckoutStepOnePage clickCheckout() {
        logger.info("Clicking checkout button");
        click(checkoutButton);
        return new CheckoutStepOnePage(driver);
    }

    /**
     * Clicks the continue shopping button.
     *
     * @return InventoryPage after continuing shopping
     */
    public InventoryPage clickContinueShopping() {
        logger.info("Clicking continue shopping button");
        click(continueShoppingButton);
        return new InventoryPage(driver);
    }

    /**
     * Checks if an item exists in the cart by name.
     *
     * @param itemName the name of the item to check
     * @return true if item is in cart
     */
    public boolean isItemInCart(String itemName) {
        logger.info("Checking if item is in cart: " + itemName);
        for (WebElement item : itemNames) {
            if (getText(item).equals(itemName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the quantity of a specific item in the cart.
     *
     * @param itemName the name of the item
     * @return the quantity, or 0 if item not found
     */
    public int getItemQuantity(String itemName) {
        logger.info("Getting quantity for item: " + itemName);
        for (int i = 0; i < itemNames.size(); i++) {
            if (getText(itemNames.get(i)).equals(itemName)) {
                String quantityText = getText(itemQuantities.get(i));
                try {
                    return Integer.parseInt(quantityText);
                } catch (NumberFormatException e) {
                    logger.error("Could not parse quantity: " + quantityText);
                    return 0;
                }
            }
        }
        return 0;
    }

    /**
     * Checks if the cart is empty.
     *
     * @return true if no items in cart
     */
    public boolean isCartEmpty() {
        logger.info("Checking if cart is empty");
        return getCartItemCount() == 0;
    }

    /**
     * Gets the page title.
     *
     * @return the page title
     */
    public String getPageTitle() {
        logger.info("Getting cart page title");
        return getText(pageTitle);
    }

    /**
     * Checks if the checkout button is displayed.
     *
     * @return true if checkout button is visible
     */
    public boolean isCheckoutButtonDisplayed() {
        logger.info("Checking if checkout button is displayed");
        return isDisplayed(checkoutButton);
    }

    /**
     * Checks if the continue shopping button is displayed.
     *
     * @return true if continue shopping button is visible
     */
    public boolean isContinueShoppingButtonDisplayed() {
        logger.info("Checking if continue shopping button is displayed");
        return isDisplayed(continueShoppingButton);
    }

    /**
     * Removes all items from the cart.
     *
     * @return this CartPage for method chaining
     */
    public CartPage removeAllItems() {
        logger.info("Removing all items from cart");
        List<WebElement> buttons = driver.findElements(By.xpath("//button[contains(text(), 'Remove')]"));
        while (!buttons.isEmpty()) {
            click(buttons.get(0));
            buttons = driver.findElements(By.xpath("//button[contains(text(), 'Remove')]"));
        }
        return this;
    }

    /**
     * Gets the total price of all items in cart.
     *
     * @return total price
     */
    public double getTotalPrice() {
        logger.info("Getting total price of items in cart");
        double total = 0;
        for (String price : getCartItemPrices()) {
            try {
                double itemPrice = Double.parseDouble(price.replace("$", "").trim());
                total += itemPrice;
            } catch (NumberFormatException e) {
                logger.error("Could not parse price: " + price);
            }
        }
        return total;
    }
}
