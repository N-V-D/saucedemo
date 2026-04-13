package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.constants.AppConstants;
import com.saucedemo.dataproviders.TestDataProvider;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;

/**
 * Test class for SauceDemo login functionality.
 * Contains tests for valid login, invalid credentials, error scenarios, and logout.
 */
public class LoginTest extends BaseTest {

    /**
     * Test Case: Valid login with standard user credentials
     * Expected: User should land on inventory page
     */
    @Test(groups = {"smoke", "regression"}, priority = 1,
            description = "Verify standard user can login successfully")
    public void testValidLoginStandardUser() {
        logger.info("Test: validLoginStandardUser");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAsStandardUser();

        // Verify inventory page is loaded
        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "User should be redirected to inventory page");
    }

    /**
     * Test Case: Valid login with problem user
     * Expected: User should land on inventory page
     */
    @Test(groups = {"smoke", "regression"}, priority = 2,
            description = "Verify problem user can login successfully")
    public void testValidLoginProblemUser() {
        logger.info("Test: validLoginProblemUser");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAsProblemUser();

        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Problem user should be redirected to inventory page");
    }

    /**
     * Test Case: Valid login with performance user
     * Expected: User should land on inventory page
     */
    @Test(groups = {"regression"}, priority = 3,
            description = "Verify performance user can login successfully")
    public void testValidLoginPerformanceUser() {
        logger.info("Test: validLoginPerformanceUser");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAsPerformanceUser();

        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Performance user should be redirected to inventory page");
    }

    /**
     * Test Case: Login with locked out user
     * Expected: Error message should be displayed
     */
    @Test(groups = {"smoke", "regression"}, priority = 4,
            description = "Verify locked user receives error message")
    public void testLockedOutUserShowsError() {
        logger.info("Test: lockedOutUserShowsError");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAsLockedUser();

        // Verify error message is displayed
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for locked user");
        assertEquals(loginPage.getErrorMessage(),
                AppConstants.LOCKED_USER_ERROR,
                "Error message should match locked user error");
    }

    /**
     * Test Case: Login with empty username
     * Expected: Error message should indicate username is required
     */
    @Test(groups = {"regression"}, priority = 5,
            description = "Verify empty username shows error")
    public void testEmptyUsernameShowsError() {
        logger.info("Test: emptyUsernameShowsError");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterPassword(ConfigReader.getPassword());
        loginPage.clickLogin();

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for empty username");
        String errorMsg = loginPage.getErrorMessage();
        assertTrue(errorMsg.contains("Username"),
                "Error message should mention username");
    }

    /**
     * Test Case: Login with empty password
     * Expected: Error message should indicate password is required
     */
    @Test(groups = {"regression"}, priority = 6,
            description = "Verify empty password shows error")
    public void testEmptyPasswordShowsError() {
        logger.info("Test: emptyPasswordShowsError");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(ConfigReader.getStandardUser());
        loginPage.clickLogin();

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for empty password");
        String errorMsg = loginPage.getErrorMessage();
        assertTrue(errorMsg.contains("Password"),
                "Error message should mention password");
    }

    /**
     * Test Case: Login with both username and password empty
     * Expected: Error message for empty username (first validation)
     */
    @Test(groups = {"regression"}, priority = 7,
            description = "Verify empty username and password shows error")
    public void testEmptyBothFieldsShowsError() {
        logger.info("Test: emptyBothFieldsShowsError");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLogin();

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for empty fields");
    }

    /**
     * Test Case: Login with wrong password
     * Expected: Invalid credentials error message
     */
    @Test(groups = {"regression"}, priority = 8,
            description = "Verify wrong password shows error")
    public void testWrongPasswordShowsError() {
        logger.info("Test: wrongPasswordShowsError");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginWithCredentials(ConfigReader.getStandardUser(), "wrong_password");

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for wrong password");
        String errorMsg = loginPage.getErrorMessage();
        assertTrue(errorMsg.contains("do not match"),
                "Error should indicate credentials mismatch");
    }

    /**
     * Test Case: Login with wrong username
     * Expected: Invalid credentials error message
     */
    @Test(groups = {"regression"}, priority = 9,
            description = "Verify wrong username shows error")
    public void testWrongUsernameShowsError() {
        logger.info("Test: wrongUsernameShowsError");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginWithCredentials("wrong_user", ConfigReader.getPassword());

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for wrong username");
        String errorMsg = loginPage.getErrorMessage();
        assertTrue(errorMsg.contains("do not match"),
                "Error should indicate credentials mismatch");
    }

    /**
     * Test Case: Login and then logout
     * Expected: User should return to login page
     */
    @Test(groups = {"smoke", "regression"}, priority = 10,
            description = "Verify complete login and logout flow")
    public void testLoginAndLogout() {
        logger.info("Test: loginAndLogout");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAsStandardUser();
        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "User should be on inventory page");

        var inventoryPage = new com.saucedemo.pages.InventoryPage(driver);
        inventoryPage.logout();

        assertTrue(driver.getCurrentUrl().contains("auth.html"),
                "User should be back on login page after logout");
    }

    /**
     * Test Case: Login with data provider - valid credentials
     * Expected: User should land on inventory page for each credential set
     */
    @Test(dataProvider = "validCredentials", dataProviderClass = TestDataProvider.class,
            groups = {"regression"}, priority = 11,
            description = "Parameterized test for valid login credentials")
    public void testLoginWithValidCredentials(String username, String password) {
        logger.info("Test: loginWithValidCredentials - User: " + username);
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginWithCredentials(username, password);

        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "User should be redirected to inventory page for: " + username);
    }

    /**
     * Test Case: Verify error message can be dismissed
     * Expected: Error message should disappear after clicking close button
     */
    @Test(groups = {"regression"}, priority = 12,
            description = "Verify error message can be dismissed")
    public void testDismissErrorMessage() {
        logger.info("Test: dismissErrorMessage");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAsLockedUser();
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");

        loginPage.dismissError();
        assertFalse(loginPage.isErrorMessageDisplayed(),
                "Error message should be dismissed");
    }

    /**
     * Test Case: Verify login button is displayed
     * Expected: Login button should be visible on page load
     */
    @Test(groups = {"smoke"}, priority = 13,
            description = "Verify login button is displayed on page")
    public void testLoginButtonIsDisplayed() {
        logger.info("Test: loginButtonIsDisplayed");
        LoginPage loginPage = new LoginPage(driver);

        assertTrue(loginPage.isLoginButtonDisplayed(),
                "Login button should be displayed");
    }

    /**
     * Test Case: Verify page title on login page
     * Expected: Page title should match expected value
     */
    @Test(groups = {"smoke"}, priority = 14,
            description = "Verify login page title")
    public void testLoginPageTitle() {
        logger.info("Test: loginPageTitle");
        LoginPage loginPage = new LoginPage(driver);

        String expectedTitle = "Swag Labs";
        assertEquals(driver.getTitle(), expectedTitle,
                "Page title should be '" + expectedTitle + "'");
    }

    /**
     * Test Case: Verify field values after entry
     * Expected: Field values should match what was entered
     */
    @Test(groups = {"regression"}, priority = 15,
            description = "Verify username and password field values")
    public void testFieldValuesAfterEntry() {
        logger.info("Test: fieldValuesAfterEntry");
        LoginPage loginPage = new LoginPage(driver);
        String username = ConfigReader.getStandardUser();
        String password = ConfigReader.getPassword();

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(loginPage.getUsernameFieldValue(), username,
                "Username field should contain entered value");
        softAssert.assertEquals(loginPage.getPasswordFieldValue(), password,
                "Password field should contain entered value");
        softAssert.assertAll();
    }
}
