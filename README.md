# Java Playwright Automation Boilerplate

[![Author](https://img.shields.io/badge/Author-Firnan%20Sholihuda-blue.svg)](https://github.com/firnan)

This is a clean, scalable boilerplate for UI Test Automation using **Java**, **Playwright**, **TestNG**, and **Allure Report**, implementing the **Page Object Model (POM)** design pattern. 

This project is built to jumpstart new UI automation projects with built-in configurations for environments, reporting, and dummy data generation.

## Features
- **Playwright Core**: Fast and reliable cross-browser automation.
- **Page Object Model (POM)**: Clean code architecture separating test logic from page actions.
- **TestNG**: Flexible test runner with data providers and parallel execution support.
- **Allure Report**: Beautiful, detailed reporting with automatic screenshot attachments on failure.
- **Environment Management**: Easily switch between configurations (e.g., Staging, Production) using local JSON files.
- **Data Generation**: Uses Java Faker for on-the-fly random data generation.

## Project Structure
```text
src/
├── main/
│   ├── java/core/
│   │   ├── base/      # Base test framework classes (BasePage, BaseLocator)
│   │   ├── config/    # Environment and configuration mappers
│   │   └── utils/     # Utilities like AllureManager, JsonParser
│   └── resources/     # Configuration data (e.g., data-staging.json)
└── test/
    ├── java/
    │   ├── base/      # Base tests configuration (TestNG Before/After hooks)
    │   ├── pages/     # Page Objects (e.g., LoginPage)
    │   └── tests/     # Actual test assertions (e.g., AuthenticationTest)
    └── resources/     # TestNG suite XML files
```

## Prerequisites
- Java JDK 21+
- Apache Maven 3.8+

## Setup & Execution

1. **Install Dependencies & Playwright Browsers**
   ```bash
   mvn clean compile
   mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
   ```

2. **Run Tests**
   ```bash
   # Run all tests using default testng.xml
   mvn clean test

   # Run tests targeting a specific suite
   mvn clean test -DsuiteXmlFile=src/test/resources/testng.xml
   ```

3. **View Allure Report**
   After running the tests, generate and serve the Allure report locally:
   ```bash
   mvn allure:serve
   ```

## Creating a New Test
1. **Define Locators**: Create a locator interface or class implementing `BaseLocator`.
2. **Create Page Object**: Create a class extending `BasePage` and implement page actions.
3. **Write Test**: Create a test class extending `BaseTest`. Use `@Test` annotations and assert the outcomes.

## Environment Configs
Configuration data (URLs, generic credentials) is managed via JSON inside `src/main/resources`. Default relies on `data-staging.json`. This is parsed into objects using Google Gson.
