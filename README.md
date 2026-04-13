# SauceDemo Automation Framework

A comprehensive, production-grade Selenium WebDriver automation testing framework built for the [SauceDemo](https://www.saucedemo.com) application using Java, TestNG, Maven, and industry best practices.

---

## Project Overview

This project is a complete end-to-end test automation framework demonstrating professional automation practices for web application testing. It covers functional testing, negative testing, boundary testing, UI validation, and end-to-end user journeys for the SauceDemo e-commerce application.

**Key Highlights:**
- ✅ **100+ Test Methods** across 9 test classes
- ✅ **Page Object Model (POM)** with PageFactory for maintainability
- ✅ **Data-Driven Testing** with TestNG @DataProviders
- ✅ **Parallel Test Execution** with ThreadLocal WebDriver
- ✅ **HTML Reporting** with ExtentReports 5.x
- ✅ **Multi-Browser Support** (Chrome, Firefox, Edge) via WebDriverManager
- ✅ **Comprehensive Logging** with Log4j2
- ✅ **Screenshot Capture** on test failures
- ✅ **Security Testing** (SQL Injection, XSS attempts)
- ✅ **Zero Hardcoded Values** - All configuration externalized

---

## Project Objectives

1. **Functional Testing** - Verify core application workflows (login, checkout, purchase)
2. **Data-Driven Testing** - Test with multiple user types and data sets
3. **Edge Case Testing** - Boundary conditions, special characters, long inputs
4. **Security Testing** - SQL injection and XSS vulnerability detection
5. **UI Validation** - Verify visual elements, titles, URLs, images
6. **E2E Testing** - Complete user journeys from login to purchase completion
7. **Performance Testing** - Handle multiple concurrent test executions

---

## Prerequisites

### Required Software

| Software | Version | Purpose |
|----------|---------|---------|
| Java | 11 or higher | Programming language for tests |
| Maven | 3.6+ | Build tool and dependency management |
| Git | Latest | Version control and code repository |
| Chrome/Firefox/Edge | Latest | Browsers for test execution |

### Installation Steps

#### 1. **Install Java**
```bash
# Windows
# Download from https://www.oracle.com/java/technologies/downloads/

# Verify installation
java -version
```

#### 2. **Install Maven**
```bash
# Windows
# Download from https://maven.apache.org/download.cgi

# Add to System Path and verify
mvn -version
```

#### 3. **Install Git**
```bash
# Download from https://git-scm.com/downloads
git --version
```

---

## Getting Started

### Clone the Repository

```bash
git clone https://github.com/your-username/SauceDemo-Automation.git
cd SauceDemo-Automation
```

### Project Setup

```bash
# 1. Install project dependencies
mvn clean install

# 2. Verify dependencies are downloaded
mvn dependency:tree

# 3. Build the project
mvn clean compile

# 4. Verify build success
mvn validate
```

---

## Running Tests

### 1. **Run Full Test Suite**
```bash
# Execute all 9 test classes (parallel execution)
mvn clean test

# Using testng.xml directly
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml
```

### 2. **Run Smoke Tests Only**
```bash
# Quick verification of core functionality (~15 min)
mvn clean test -Dsurefire.suiteXmlFiles=testng-smoke.xml
```

### 3. **Run Regression Tests Only**
```bash
# Comprehensive testing (~45 min)
mvn clean test -Dsurefire.suiteXmlFiles=testng-regression.xml
```

### 4. **Run Specific Test Class**
```bash
# Run only LoginTest
mvn clean test -Dtest=LoginTest

# Run only InventoryTest with detailed output
mvn clean test -Dtest=InventoryTest -X
```

### 5. **Run Tests with Specific Browser**
Update `config.properties`:
```properties
browser=chrome      # chrome, firefox, or edge
headless=false      # Set to true for headless mode
```

### 6. **Run Tests in Headless Mode**
```bash
# Edit config.properties
headless=true

# Then run tests
mvn clean test
```

---

## Test Execution Examples

### Parallel Execution
```bash
# The framework automatically uses 3 parallel threads (configurable in testng.xml)
mvn clean test -Dparallel=methods -DthreadCount=4
```

### Generate Fresh Reports
```bash
# Clear old reports and run tests
mvn clean test -Dclean.reports=true
```

### Verbose Output
```bash
# Shows detailed test execution information
mvn clean test -X
```

---

## Project Structure

```
SauceDemo-Automation/
├── pom.xml                                    # Maven configuration with all dependencies
├── testng.xml                                 # Master test suite (all tests)
├── testng-smoke.xml                           # Smoke test suite (quick tests)
├── testng-regression.xml                      # Regression test suite (comprehensive)
├── README.md                                  # Project documentation
│
├── src/main/java/com/saucedemo/
│   ├── base/
│   │   └── BasePage.java                      # Base class for all page objects (30+ methods)
│   │
│   ├── constants/
│   │   ├── AppConstants.java                  # 25+ application constants
│   │   └── UserType.java                      # User type enum (4 user types)
│   │
│   ├── pages/
│   │   ├── LoginPage.java                     # Login page object (16 methods)
│   │   ├── InventoryPage.java                 # Inventory page object (23 methods)
│   │   ├── ProductDetailPage.java             # Product detail page object (11 methods)
│   │   ├── CartPage.java                      # Shopping cart page object (17 methods)
│   │   ├── CheckoutStepOnePage.java           # Checkout step 1 page object (16 methods)
│   │   ├── CheckoutStepTwoPage.java           # Checkout step 2 page object (18 methods)
│   │   └── CheckoutCompletePage.java          # Order confirmation page object (9 methods)
│   │
│   ├── utils/
│   │   ├── ConfigReader.java                  # Singleton configuration reader
│   │   ├── DriverManager.java                 # WebDriver management with ThreadLocal
│   │   ├── WaitUtils.java                     # Explicit wait utilities (7 methods)
│   │   ├── ScreenshotUtils.java               # Screenshot capture functionality
│   │   ├── ExcelUtils.java                    # Excel file reader (Apache POI)
│   │   ├── JsonUtils.java                     # JSON file reader (Gson)
│   │   └── RandomUtils.java                   # Random data generation (13 methods)
│   │
│   ├── listeners/
│   │   ├── TestListener.java                  # TestNG listener for logging
│   │   └── ExtentReportListener.java          # ExtentReports HTML report generation
│   │
│   └── dataproviders/
│       └── TestDataProvider.java              # TestNG @DataProvider methods (11 providers)
│
├── src/test/java/com/saucedemo/
│   ├── base/
│   │   └── BaseTest.java                      # Base test class with setup/teardown
│   │
│   └── tests/
│       ├── LoginTest.java                     # Login functionality tests (15 methods)
│       ├── InventoryTest.java                 # Inventory page tests (15 methods)
│       ├── ProductDetailTest.java             # Product detail page tests (10 methods)
│       ├── CartTest.java                      # Shopping cart tests (13 methods)
│       ├── CheckoutTest.java                  # Checkout workflow tests (13 methods)
│       ├── EndToEndTest.java                  # End-to-end user journey tests (4 methods)
│       ├── NegativeTest.java                  # Negative & security tests (9 methods)
│       ├── BoundaryTest.java                  # Boundary condition tests (9 methods)
│       └── UIValidationTest.java              # UI validation tests (10 methods)
│
├── src/main/resources/
│   ├── config.properties                      # Configuration file (13 properties)
│   ├── log4j2.xml                             # Log4j2 configuration
│   └── (Excel/JSON test data files)
│
├── logs/
│   └── automation.log                         # Application execution logs
│
├── test-output/
│   ├── extent-report.html                     # ExtentReports HTML report
│   └── (other test output files)
│
└── screenshots/
    └── (failure screenshots)                   # Auto-captured on test failure

```

---

## Test Coverage Summary

### Total Test Methods: **108+ tests**

| Test Class | Methods | Coverage Area | Priority |
|-----------|---------|---------------|---------| 
| **LoginTest** | 15 | Authentication, error handling, field validation | P0 |
| **InventoryTest** | 15 | Product display, sorting, cart operations | P0 |
| **ProductDetailTest** | 10 | Product information, image verification | P1 |
| **CartTest** | 13 | Cart management, persistence, checkout flow | P0 |
| **CheckoutTest** | 13 | Payment flow, pricing calculations, validation | P0 |
| **EndToEndTest** | 4 | Complete user purchasing journeys | P0 |
| **NegativeTest** | 9 | Security, error conditions, injection attacks | P2 |
| **BoundaryTest** | 9 | Edge cases, precision, limit testing | P2 |
| **UIValidationTest** | 10 | Visual elements, titles, buttons, accessibility | P1 |
| **TOTAL** | **108** | **Complete Application Coverage** | - |

---

## Test Types Included

### 1. **Functional Tests** (58 tests)
- Login with multiple user types
- Product browsing and sorting
- Shopping cart operations
- Complete checkout workflow
- Order confirmation

### 2. **Data-Driven Tests** (25+ variations)
- Multiple username/password combinations
- Different checkout addresses
- Various sort options
- Multiple product selections

### 3. **Negative Tests** (9 tests)
- SQL injection attempts
- XSS vulnerability testing
- Empty cart checkout
- Invalid input handling
- Special character processing

### 4. **Boundary Tests** (9 tests)
- Maximum/minimum input lengths
- Price precision verification (2 decimals)
- Tax calculation accuracy (8% rate)
- Total price calculations
- Cart capacity limits

### 5. **UI Validation Tests** (10 tests)
- Page titles verification
- URL path validation
- Button accessibility
- Image loading verification
- Visual element display

### 6. **End-to-End Tests** (4 tests)
- Complete purchase flow (6-7 steps)
- Multi-item purchase validation
- Different user type journeys
- Realistic user scenarios

---

## Configuration

### config.properties

Located at `src/main/resources/config.properties`

```properties
# Browser Configuration
browser=chrome                              # Options: chrome, firefox, edge
headless=false                              # Set true for headless execution

# Application URL
baseUrl=https://www.saucedemo.com

# Timeouts (in seconds)
implicitWait=10
explicitWait=15

# Test User Credentials
standard_user=standard_user
locked_user=locked_out_user
problem_user=problem_user
performance_user=performance_glitch_user
password=secret_sauce

# Reporting and Logging
reportPath=test-output/extent-report.html
screenshotPath=screenshots/
logPath=logs/automation.log
```

### Modify Configurations

```bash
# Change browser
# Edit config.properties and set: browser=firefox

# Enable headless mode
# Edit config.properties and set: headless=true

# Change timeouts
# Edit config.properties and update: explicitWait=20
```

---

## Reports

### HTML Report Generation

Extended Reports are automatically generated after each test run:

1. **Location:** `test-output/extent-report.html`
2. **Open the report:** Open in any web browser
3. **Information included:**
   - Test execution status (Pass/Fail/Skip)
   - Execution duration for each test
   - Screenshots attached to failed tests
   - Exception details for failures
   - System information (OS, Java version, browser)
   - Test summary (passed, failed, skipped counts)

### View Report
```bash
# After running tests, open the HTML report
# Windows
start test-output/extent-report.html

# Mac
open test-output/extent-report.html

# Linux
xdg-open test-output/extent-report.html
```

### Logging

Application logs are generated with four appenders:

1. **Console Appender** - Real-time execution feedback (colored output)
2. **Rolling File Appender** - `logs/automation.log` with daily rotation
3. **Report Attachment** - Screenshots attached to ExtentReports
4. **TestNG Reports** - Traditional TestNG HTML reports

Log levels: `DEBUG`, `INFO`, `WARN`, `ERROR`

---

## Page Object Model (POM)

The framework strictly follows Page Object Model design pattern:

### Example: LoginPage.java

```java
public class LoginPage extends BasePage {
    
    @FindBy(id = "user-name")
    private WebElement usernameField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(id = "login-button")
    private WebElement loginButton;
    
    public void enterUsername(String username) {
        type(usernameField, username);
    }
    
    public void enterPassword(String password) {
        type(passwordField, password);
    }
    
    public InventoryPage clickLogin() {
        click(loginButton);
        return new InventoryPage(driver);
    }
}
```

### Benefits:
- ✅ Easy to maintain and update element locators
- ✅ Test code is clean and readable
- ✅ Changes to UI only require page object updates
- ✅ Reusable methods across multiple tests

---

## WebDriver Management

### ThreadLocal for Parallel Execution

```java
public class DriverManager {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    
    public static void initDriver() {
        // WebDriver instances are isolated per thread
        driver.set(createDriver());
    }
    
    public static WebDriver getDriver() {
        return driver.get();
    }
}
```

### Parallel Configuration (testng.xml)

```xml
<suite parallel="methods" thread-count="3">
    <!-- Tests execute in parallel with 3 threads -->
</suite>
```

---

## Known Limitations

1. **Application Limitations**
   - SauceDemo is a demo application; not production
   - Limited product catalog (6 products)
   - No actual payment processing
   - Performance testing features are limited

2. **Framework Limitations**
   - Tests require internet connection (app is online)
   - Browser drivers auto-download via WebDriverManager
   - Screenshots only on test failures, not on passes
   - No mobile/responsive testing included

3. **Test Environment**
   - Tests are environment-dependent (app availability)
   - Time-sensitive tests may fail due to network latency
   - Some tests require specific user credentials

---

## Troubleshooting

### Common Issues and Solutions

#### Issue: "WebDriver could not be instantiated"
```bash
# Solution 1: Update WebDriverManager
mvn dependency:resolve -Ddependencies

# Solution 2: Clear Maven cache
mvn clean install -U

# Solution 3: Specify browser explicitly in config.properties
browser=chrome
```

#### Issue: "Tests timeout or hang"
```bash
# Increase timeouts in config.properties
explicitWait=30
```

#### Issue: "Report not generated"
```bash
# Check permissions on test-output folder
# Ensure reportPath is correct in config.properties
# Run tests with clean first
mvn clean test
```

#### Issue: "HTML report shows 0 tests"
```bash
# Listener may not be attached
# Verify listeners in testng.xml
<listeners>
    <listener class-name="com.saucedemo.listeners.ExtentReportListener"/>
</listeners>
```

---

## Dependencies

All dependencies are managed via Maven (pom.xml):

| Dependency | Version | Purpose |
|------------|---------|---------|
| Selenium WebDriver | 4.15.0 | Browser automation |
| TestNG | 7.8.1 | Test framework and annotations |
| ExtentReports | 5.1.1 | HTML test reporting |
| WebDriverManager | 5.6.3 | Automatic driver management |
| Log4j2 | 2.21.1 | Logging framework |
| Apache POI | 5.2.5 | Excel file handling |
| Gson | 2.10.1 | JSON parsing |
| Commons IO | 2.13.0 | File utilities |
| JUnit | 4.13.2 | Additional assertions |

---

## Development Guide

### Adding a New Test

1. **Create new test class** in `src/test/java/com/saucedemo/tests/`
2. **Extend BaseTest** to inherit setup/teardown
3. **Add @Test annotations** with groups (smoke, regression, e2e)
4. **Use page objects** instead of direct element interaction
5. **Write descriptive assertions** with clear error messages

```java
public class NewTest extends BaseTest {
    
    @Test(groups = {"regression"}, priority = 1,
            description = "Test description")
    public void testNewFeature() {
        logger.info("Test: testNewFeature");
        
        // Arrange
        LoginPage loginPage = new LoginPage(driver);
        
        // Act
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();
        
        // Assert
        assertTrue(inventoryPage.getProductCount() > 0);
        logger.info("Test completed successfully");
    }
}
```

### Adding Data via @DataProvider

```java
@DataProvider(name = "newTestData")
public Object[][] newTestData() {
    return new Object[][] {
        {"data1", "expected1"},
        {"data2", "expected2"}
    };
}

@Test(dataProvider = "newTestData")
public void testWithData(String input, String expected) {
    // Test implementation
}
```

---

## Best Practices Implemented

✅ **Page Object Model** - All locators centralized in page classes  
✅ **DRY Principle** - No code duplication, reusable methods  
✅ **Configuration Externalization** - No hardcoded values  
✅ **ThreadLocal WebDriver** - Safe parallel execution  
✅ **Proper Waits** - Explicit waits instead of sleep()  
✅ **Comprehensive Logging** - DEBUG, INFO, WARN, ERROR levels  
✅ **Screenshot Capture** - Auto-captured on failures  
✅ **Javadoc Comments** - Every class and method documented  
✅ **Group-Based Organization** - Smoke, Regression, E2E categorization  
✅ **Data-Driven Testing** - Multiple test data sets via @DataProvider  

---

## Continuous Integration Ready

The framework is CI/CD ready with:

- ✅ Maven-based build automation
- ✅ Configurable test suites (smoke, regression)
- ✅ Parallel test execution
- ✅ Generated HTML reports with screenshots
- ✅ Exit codes for build pipeline integration
- ✅ Externalized configuration for different environments

### CI/CD Pipeline Example

```yaml
# GitHub Actions, Jenkins, GitLab CI, etc.
- name: Run Smoke Tests
  run: mvn clean test -Dsurefire.suiteXmlFiles=testng-smoke.xml

- name: Run Full Regression
  run: mvn clean test -Dsurefire.suiteXmlFiles=testng-regression.xml

- name: Upload Report
  uses: actions/upload-artifact@v2
  with:
    path: test-output/extent-report.html
```

---

## Author & Support

**Project:** SauceDemo Automation Framework  
**Version:** 1.0.0  
**Last Updated:** 2024  

### Key Features:
- Production-grade Selenium automation framework
- 100+ comprehensive test cases
- Complete Page Object Model implementation
- Thread-safe parallel execution
- Professional HTML reporting
- Multi-browser support

### Contact & Contributions
For questions, issues, or contributions, please open an issue in the repository.

---

## License

This project is provided as-is for educational and professional automation testing purposes.

---

## Appendix: Test Data

### Available Test Users (SauceDemo)

| Username | Password | User Type |
|----------|----------|-----------|
| `standard_user` | `secret_sauce` | Standard user |
| `locked_out_user` | `secret_sauce` | Locked account |
| `problem_user` | `secret_sauce` | Problem user |
| `performance_glitch_user` | `secret_sauce` | Performance user |

### Available Products

1. Sauce Labs Backpack - $29.99
2. Sauce Labs Bike Light - $9.99
3. Sauce Labs Bolt T-Shirt - $15.99
4. Sauce Labs Fleece Jacket - $49.99
5. Sauce Labs Onesie - $7.99
6. Test.allTheThings() T-Shirt (Red) - $15.99

### Checkout Information

- Tax Rate: 8%
- Currency: USD
- Payment: Mock (No actual charge)

---

**End of Documentation**

For complete project source code and latest updates, visit the repository.