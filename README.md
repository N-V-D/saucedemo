## 📌 Project Overview
Automated functional test suite for the [SauceDemo](https://www.saucedemo.com) 
e-commerce web application built using Selenium WebDriver and TestNG.
The goal was to validate critical user workflows, identify defects, and 
document expected vs. actual behavior.

## 🧪 What's Tested
- **Login Module** — valid/invalid credentials, locked-out user, error messages
- **Product Catalog** — sorting, product details, UI consistency
- **Cart Module** — add/remove items, cart badge count, persistence
- **Checkout Flow** — form validation, order summary, order completion

## 🛠️ Tech Stack
| Tool | Purpose |
|---|---|
| Selenium WebDriver | Browser automation |
| TestNG | Test execution & reporting |
| Java | Test scripting language |
| JIRA | Defect tracking & documentation |

## 📁 Project Structure
src/
├── test/
│   ├── LoginTest.java
│   ├── CartTest.java
│   └── CheckoutTest.java
├── pages/          # Page Object Model classes
└── utils/          # Reusable helpers

## ▶️ How to Run
1. Clone the repo
2. Open in IntelliJ / Eclipse
3. Run `testng.xml` to execute the full suite

## 📊 Outcome
- Identified and documented X defects during test execution
- Validated expected vs. actual results across all core workflows
- Structured test cases for maintainability and reusability
