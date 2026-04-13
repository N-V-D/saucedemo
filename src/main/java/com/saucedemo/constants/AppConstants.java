package com.saucedemo.constants;

/**
 * Application constants for SauceDemo automation framework.
 * Contains all string constants used throughout the application for tests and pages.
 */
public class AppConstants {
    
    // Page Titles
    public static final String LOGIN_PAGE_TITLE = "Swag Labs";
    public static final String INVENTORY_PAGE_TITLE = "Swag Labs";
    public static final String PRODUCT_DETAIL_PAGE_TITLE = "Swag Labs";
    public static final String CART_PAGE_TITLE = "Swag Labs";
    public static final String CHECKOUT_PAGE_TITLE = "Swag Labs";
    
    // Error Messages
    public static final String LOCKED_USER_ERROR = "Epic sadface: Sorry, this user has been locked out.";
    public static final String EMPTY_USERNAME_ERROR = "Epic sadface: Username is required";
    public static final String EMPTY_PASSWORD_ERROR = "Epic sadface: Password is required";
    public static final String INVALID_CREDENTIALS_ERROR = "Epic sadface: Username and password do not match any user in this service";
    
    // Checkout Messages
    public static final String CHECKOUT_COMPLETE_HEADER = "Thank you for your order!";
    public static final String CHECKOUT_COMPLETE_TEXT = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";
    public static final String EMPTY_FIRST_NAME_ERROR = "Error: First Name is required";
    public static final String EMPTY_LAST_NAME_ERROR = "Error: Last Name is required";
    public static final String EMPTY_POSTAL_CODE_ERROR = "Error: Postal Code is required";
    
    // Sort Options
    public static final String SORT_NAME_A_TO_Z = "Name (A to Z)";
    public static final String SORT_NAME_Z_TO_A = "Name (Z to A)";
    public static final String SORT_PRICE_LOW_TO_HIGH = "Price (low to high)";
    public static final String SORT_PRICE_HIGH_TO_LOW = "Price (high to low)";
    
    // Product Messages
    public static final String PRODUCT_ADDED_MESSAGE = "Product added to cart";
    public static final String PRODUCT_REMOVED_MESSAGE = "Product removed from cart";
    
    // Footer
    public static final String FOOTER_TEXT = "© 2023 Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy";
    
    // Cart Messages
    public static final String CART_EMPTY = "Your Cart is Empty";
    public static final String CONTINUE_SHOPPING_BUTTON = "Continue Shopping";
    public static final String CHECKOUT_BUTTON = "Checkout";
    
    // Tax percentage
    public static final double TAX_RATE = 0.08;
    
    // Timeouts (in seconds)
    public static final int SHORT_WAIT = 5;
    public static final int MEDIUM_WAIT = 10;
    public static final int LONG_WAIT = 15;
}
