# Test Automation Framework (TAF) for OrangeHRM

A robust, scalable, and self-healing Test Automation Framework built from scratch to automate the end-to-end workflows of the OrangeHRM web application.

## 🚀 Overview

This repository contains a comprehensive UI and API test automation suite designed with maintainability, reliability, and detailed reporting in mind. It systematically tests various core modules of OrangeHRM, ensuring high software quality through automated regression runs.

### 🌟 Key Features

- **Page Object Model (POM):** Architected around the POM design pattern for maximum code reusability and reduced maintenance overhead.
- **Data-Driven Testing (DDT):** Seamless separation of test logic and test data using JSON files and Apache POI for Excel data handling.
- **Self-Healing Capabilities:** Implemented smart synchronization strategies and dynamic element handling to automatically recover from unexpected UI changes and eliminate flaky tests (`TimeoutExceptions`).
- **Extensive Module Coverage:** Automated complex workflows across diverse modules including Admin, PIM, Leave, Time, Recruitment, MyInfo, Performance, Directory, Buzz, and Claims.
- **Comprehensive Reporting:** Integrated with Allure Reports for visually appealing, detailed, and actionable test execution insights.
- **Artifact Capture:** Automatically captures screenshots and records videos of failed tests for rapid debugging.
- **CI/CD Ready:** Structured to easily plug into continuous integration pipelines (e.g., GitHub Actions) with support for parallel execution.

## 🛠️ Technology Stack

- **Language:** Java 21
- **Automation Tool:** Selenium WebDriver (v4.35)
- **Test Runner:** TestNG (v7.11)
- **Reporting:** Allure Reports
- **Logging:** Log4j2
- **Data Parsing:** JSON Simple, JsonPath, Apache POI
- **API Testing:** REST Assured
- **Build Tool:** Maven

## 📁 Framework Structure

```text
src/
├── main/java/com/OrangeHRM/
│   ├── pages/          # Page Object classes (e.g., LoginPage, PIMPage, LeavePage)
│   └── utils/          # Core utilities (SmartLocators, WaitHelpers, TimeManager)
├── test/java/com/OrangeHRM/
│   ├── base/           # BaseTest class with setup, teardown, and WebDriver initialization
│   └── tests/          # Test classes organized by module (e.g., ui/, api/)
├── test/resources/
│   ├── test-data/      # JSON/Excel files containing test data
│   └── config/         # Properties files
```

## ⚙️ Prerequisites

- **Java Development Kit (JDK) 21** installed and `JAVA_HOME` configured.
- **Apache Maven** installed and configured in system `PATH`.
- Accessible instance of the OrangeHRM Demo environment.

## 🏃‍♂️ Quick Start Guide

### 1. Configure Environment
Ensure `src/test/resources/config.properties` has the correct baseUrl and browser settings:
```properties
baseUrlWeb=https://opensource-demo.orangehrmlive.com
browser=chrome
headless=false
timeout=10
```

### 2. Execution Commands

**Run the Full Suite:**
```bash
mvn clean test
```

**Run Tests via TestNG XML:**
```bash
mvn clean test -DsuiteXmlFile=testng-orange.xml
```

**Run a Specific Module (e.g., Leave Module):**
```bash
mvn clean test -Dtest=LeaveTest
```

### 3. Generate and View Reports

After execution, generate and serve the Allure report:
```bash
mvn allure:report
mvn allure:serve
```

## 📊 Test Artifacts

- **Execution Logs:** Available in `test-output/Logs/`
- **Screenshots:** Captured automatically on failure under `test-output/screenshots/`
- **Video Recordings:** Saved for failed test sessions under `test-output/recordings/`
- **Reports:** Allure results are stored in `test-output/allure-results/`

## 🛡️ Best Practices Implemented

- **Test Isolation:** Each test dynamically generates unique data (e.g., 5-digit Employee IDs using timestamps) and cleans up after itself to prevent state leakage.
- **Explicit Synchronization:** Relies on robust `WebDriverWait` and custom expected conditions over static thread sleeps.
- **Fail-Fast Mechanism:** Quick failure detection with informative assertions and logging.

---

**Version:** 1.0-SNAPSHOT  
**Focus:** UI & API Test Automation, Quality Assurance, Continuous Testing
