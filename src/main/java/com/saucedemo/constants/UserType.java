package com.saucedemo.constants;

/**
 * Enumeration of user types available in the SauceDemo application.
 * Each user type has different behaviors and permissions within the system.
 */
public enum UserType {
    STANDARD("standard_user"),
    LOCKED_OUT("locked_out_user"),
    PROBLEM_USER("problem_user"),
    PERFORMANCE_USER("performance_glitch_user");

    private final String username;

    /**
     * Constructor for UserType enum.
     *
     * @param username the username associated with this user type
     */
    UserType(String username) {
        this.username = username;
    }

    /**
     * Gets the username for this user type.
     *
     * @return the username as a String
     */
    public String getUsername() {
        return this.username;
    }
}
