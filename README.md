# SauceDemo – QA Testing Project

## Project Overview

This project was created as a final project for an IT Bootcamp Software Testing course. It focuses on manual and automated UI testing of the [SauceDemo](https://www.saucedemo.com/) web application.

The goal of the project is to practice software testing techniques, identify application defects, document test results, and automate selected test scenarios using Selenium WebDriver.

## Testing Scope

The project covers:

- Functional testing
- UI testing
- Positive and negative test scenarios
- Login and logout functionality
- Product listing and product details
- Shopping cart functionality
- Checkout process
- Sorting and navigation

Testing was performed using different SauceDemo test accounts, including:

- `standard_user`
- `visual_user`
- `problem_user`
- `error_user`

## Tools and Technologies

| Tool / Technology | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and assertions |
| Page Object Model (POM) | Test automation design pattern |
| PageFactory | Web element initialization |
| Maven | Project and dependency management |
| IntelliJ IDEA | Development environment |
| Excel | Test cases, test execution records, bug reports, and test data |
| Git & GitHub | Version control and project hosting |

## Project Structure

```text
SauceDemo-POM
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── pages
│   │   └── resources
│   │       └── TestData.xlsx
│   │
│   └── test
│       └── java
│           └── tests
│
├── TestDocumentation
│   └── SauceDemoTests.xlsx
│
├── pom.xml
└── README.md
```

## Test Documentation

The Excel documentation includes:

- Manual Test Cases
- Test Execution Records
- Bug Reports
- Project Summary

Manual testing was performed to evaluate application behavior across different test users and to document identified defects.

## Test Automation

Automated UI tests were developed using Java, Selenium WebDriver, and TestNG.

The automation framework follows the Page Object Model (POM) design pattern and uses PageFactory for WebElement initialization.

Maven is used to manage project dependencies and build configuration.

## How to Run the Tests

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java and Maven are configured.
4. Allow Maven to download the project dependencies.
5. Run the desired TestNG test classes.

## Application Under Test

[https://www.saucedemo.com/](https://www.saucedemo.com/)

---

**Project Type:** Manual and Automated Software Testing  
**Focus:** UI and Functional Testing  
**Framework:** Selenium WebDriver + TestNG + POM
