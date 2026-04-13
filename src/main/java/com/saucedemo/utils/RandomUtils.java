package com.saucedemo.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.security.SecureRandom;

/**
 * Utility class for generating random data for testing.
 * Useful for boundary testing and randomized test scenarios.
 */
public class RandomUtils {

    private static final Logger logger = LogManager.getLogger(RandomUtils.class);
    private static final SecureRandom random = new SecureRandom();
    private static final String ALPHANUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final String NUMERIC = "0123456789";
    private static final String ALPHA_LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String ALPHA_UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String SPECIAL_CHARS = "!@#$%^&*()_+-=[]{}|;:,.<>?";

    /**
     * Generates a random string of specified length containing alphanumeric characters.
     *
     * @param length the length of the string to generate
     * @return random alphanumeric string
     */
    public static String generateRandomAlphanumeric(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(ALPHANUMERIC.charAt(random.nextInt(ALPHANUMERIC.length())));
        }
        logger.debug("Generated random alphanumeric string: " + sb.toString());
        return sb.toString();
    }

    /**
     * Generates a random numeric string (digits only).
     *
     * @param length the length of the string to generate
     * @return random numeric string
     */
    public static String generateRandomNumbers(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(NUMERIC.charAt(random.nextInt(NUMERIC.length())));
        }
        logger.debug("Generated random numeric string: " + sb.toString());
        return sb.toString();
    }

    /**
     * Generates a random alphabetic string (letters only, lowercase).
     *
     * @param length the length of the string to generate
     * @return random lowercase alphabetic string
     */
    public static String generateRandomAlpha(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(ALPHA_LOWERCASE.charAt(random.nextInt(ALPHA_LOWERCASE.length())));
        }
        logger.debug("Generated random alphabetic string: " + sb.toString());
        return sb.toString();
    }

    /**
     * Generates a random uppercase alphabetic string.
     *
     * @param length the length of the string to generate
     * @return random uppercase alphabetic string
     */
    public static String generateRandomAlphaUppercase(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(ALPHA_UPPERCASE.charAt(random.nextInt(ALPHA_UPPERCASE.length())));
        }
        logger.debug("Generated random uppercase alphabetic string: " + sb.toString());
        return sb.toString();
    }

    /**
     * Generates a random string with special characters.
     *
     * @param length the length of the string to generate
     * @return random string containing special characters
     */
    public static String generateRandomWithSpecialChars(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(SPECIAL_CHARS.charAt(random.nextInt(SPECIAL_CHARS.length())));
        }
        logger.debug("Generated random string with special chars: " + sb.toString());
        return sb.toString();
    }

    /**
     * Generates a random integer between min and max (inclusive).
     *
     * @param min the minimum value
     * @param max the maximum value
     * @return random integer between min and max
     */
    public static int generateRandomInt(int min, int max) {
        int value = random.nextInt((max - min) + 1) + min;
        logger.debug("Generated random integer: " + value);
        return value;
    }

    /**
     * Generates a random double between 0.0 and 1.0.
     *
     * @return random double
     */
    public static double generateRandomDouble() {
        double value = random.nextDouble();
        logger.debug("Generated random double: " + value);
        return value;
    }

    /**
     * Generates a random boolean (true or false).
     *
     * @return random boolean
     */
    public static boolean generateRandomBoolean() {
        boolean value = random.nextBoolean();
        logger.debug("Generated random boolean: " + value);
        return value;
    }

    /**
     * Generates a random email address for testing.
     *
     * @return randomly generated email address
     */
    public static String generateRandomEmail() {
        String username = generateRandomAlpha(8);
        String domain = generateRandomAlpha(6);
        String email = username + "@" + domain + ".com";
        logger.debug("Generated random email: " + email);
        return email;
    }

    /**
     * Generates a random phone number (10 digits).
     *
     * @return randomly generated phone number
     */
    public static String generateRandomPhoneNumber() {
        String phone = generateRandomNumbers(10);
        logger.debug("Generated random phone: " + phone);
        return phone;
    }

    /**
     * Generates a random postal code (5 digits).
     *
     * @return randomly generated postal code
     */
    public static String generateRandomPostalCode() {
        String postalCode = generateRandomNumbers(5);
        logger.debug("Generated random postal code: " + postalCode);
        return postalCode;
    }

    /**
     * Generates a random first name.
     *
     * @return randomly generated first name
     */
    public static String generateRandomFirstName() {
        String[] firstNames = {"John", "Jane", "Robert", "Emily", "Michael", "Sarah", "James", "Jessica", "David", "Amanda"};
        String name = firstNames[random.nextInt(firstNames.length)];
        logger.debug("Generated random first name: " + name);
        return name;
    }

    /**
     * Generates a random last name.
     *
     * @return randomly generated last name
     */
    public static String generateRandomLastName() {
        String[] lastNames = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis", "Rodriguez", "Martinez"};
        String name = lastNames[random.nextInt(lastNames.length)];
        logger.debug("Generated random last name: " + name);
        return name;
    }

    /**
     * Selects a random item from an array.
     *
     * @param items the array to select from
     * @return randomly selected item
     */
    public static <T> T selectRandomItem(T[] items) {
        T selected = items[random.nextInt(items.length)];
        logger.debug("Selected random item from array");
        return selected;
    }
}
