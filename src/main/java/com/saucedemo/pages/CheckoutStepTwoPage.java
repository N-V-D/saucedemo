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
 * Checkout Step Two page object for SauceDemo application.
 * Handles order review, pricing calculations, and order finalization.
 */
public class CheckoutStepTwoPage extends BasePage {

    // WebElement locators
    @FindBy(xpath = "//div[@class='cart_item']")
    private List<WebElement> itemList;

    @FindBy(xpath = "//div[@class='summary_subtotal_label']")
    private WebElement subtotalLabel;

    @FindBy(xpath = "//div[@class='summary_tax_label']")
    private WebElement taxLabel;

    @FindBy(xpath = "//div[@class='summary_total_label']")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(xpath = "//span[@class='title']")
    private WebElement pageTitle;

    /**
     * Constructor for CheckoutStepTwoPage.
     *
     * @param driver the WebDriver instance
     */
    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
        logger.info("CheckoutStepTwoPage initialized");
    }

    /**
     * Gets the subtotal amount.
     *
     * @return the subtotal as a string (e.g., "Item total: $29.97")
     */
    public String getSubtotal() {
        logger.info("Getting subtotal");
        return getText(subtotalLabel);
    }

    /**
     * Gets the tax amount.
     *
     * @return the tax as a string (e.g., "Tax: $2.40")
     */
    public String getTax() {
        logger.info("Getting tax");
        return getText(taxLabel);
    }

    /**
     * Gets the total amount.
     *
     * @return the total as a string (e.g., "Total: $32.37")
     */
    public String getTotal() {
        logger.info("Getting total");
        return getText(totalLabel);
    }

    /**
     * Gets the subtotal as a double value.
     *
     * @return subtotal as double
     */
    public double getSubtotalAsDouble() {
        logger.info("Getting subtotal as double");
        try {
            String subtotal = getSubtotal();
            String amount = subtotal.replaceAll("[^0-9.]", "");
            return Double.parseDouble(amount);
        } catch (NumberFormatException e) {
            logger.error("Could not parse subtotal: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Gets the tax as a double value.
     *
     * @return tax as double
     */
    public double getTaxAsDouble() {
        logger.info("Getting tax as double");
        try {
            String tax = getTax();
            String amount = tax.replaceAll("[^0-9.]", "");
            return Double.parseDouble(amount);
        } catch (NumberFormatException e) {
            logger.error("Could not parse tax: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Gets the total as a double value.
     *
     * @return total as double
     */
    public double getTotalAsDouble() {
        logger.info("Getting total as double");
        try {
            String total = getTotal();
            String amount = total.replaceAll("[^0-9.]", "");
            return Double.parseDouble(amount);
        } catch (NumberFormatException e) {
            logger.error("Could not parse total: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Gets all ordered item names.
     *
     * @return List of item names
     */
    public List<String> getOrderedItemNames() {
        logger.info("Getting ordered item names");
        List<String> itemNames = new ArrayList<>();
        List<WebElement> names = driver.findElements(By.xpath("//div[@class='inventory_item_name']"));
        for (WebElement name : names) {
            itemNames.add(getText(name));
        }
        return itemNames;
    }

    /**
     * Verifies that the total calculation is correct.
     * Total should equal Subtotal + Tax.
     *
     * @return true if calculation is correct
     */
    public boolean verifyTotalCalculation() {
        logger.info("Verifying total calculation");
        double subtotal = getSubtotalAsDouble();
        double tax = getTaxAsDouble();
        double total = getTotalAsDouble();
        double calculated = subtotal + tax;

        boolean isCorrect = Math.abs(calculated - total) < 0.01;
        if (isCorrect) {
            logger.info("Total calculation verified: " + total + " = " + subtotal + " + " + tax);
        } else {
            logger.error("Total calculation failed: " + total + " != " + subtotal + " + " + tax);
        }
        return isCorrect;
    }

    /**
     * Clicks the finish button to place the order.
     *
     * @return CheckoutCompletePage after clicking finish
     */
    public CheckoutCompletePage clickFinish() {
        logger.info("Clicking finish button");
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }

    /**
     * Clicks the cancel button.
     *
     * @return InventoryPage after clicking cancel
     */
    public InventoryPage clickCancel() {
        logger.info("Clicking cancel button");
        click(cancelButton);
        return new InventoryPage(driver);
    }

    /**
     * Gets the page title.
     *
     * @return the page title
     */
    public String getPageTitle() {
        logger.info("Getting checkout page title");
        return getText(pageTitle);
    }

    /**
     * Gets the count of items to be ordered.
     *
     * @return the number of items
     */
    public int getItemCount() {
        logger.info("Getting item count");
        return itemList.size();
    }

    /**
     * Checks if the finish button is displayed.
     *
     * @return true if finish button is visible
     */
    public boolean isFinishButtonDisplayed() {
        logger.info("Checking if finish button is displayed");
        return isDisplayed(finishButton);
    }

    /**
     * Checks if the cancel button is displayed.
     *
     * @return true if cancel button is visible
     */
    public boolean isCancelButtonDisplayed() {
        logger.info("Checking if cancel button is displayed");
        return isDisplayed(cancelButton);
    }

    /**
     * Checks if the subtotal is displayed.
     *
     * @return true if subtotal is visible
     */
    public boolean isSubtotalDisplayed() {
        logger.info("Checking if subtotal is displayed");
        return isDisplayed(subtotalLabel);
    }

    /**
     * Checks if the tax is displayed.
     *
     * @return true if tax is visible
     */
    public boolean isTaxDisplayed() {
        logger.info("Checking if tax is displayed");
        return isDisplayed(taxLabel);
    }

    /**
     * Checks if the total is displayed.
     *
     * @return true if total is visible
     */
    public boolean isTotalDisplayed() {
        logger.info("Checking if total is displayed");
        return isDisplayed(totalLabel);
    }
}
