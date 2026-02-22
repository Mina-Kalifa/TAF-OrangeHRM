package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import com.OrangeHRM.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PIMPage {
        private final GUIDriver driver;

        public PIMPage(GUIDriver driver) {
                this.driver = driver;
        }

        // --- Locators ---
        // Improved button locators to be specific to the button type
        private final SmartLocator addButton = new SmartLocator("Add Employee Button",
                        By.xpath("//button[contains(@class, 'oxd-button--secondary') and contains(., 'Add')]"))
                        .addBackup(By.xpath("//button[contains(., 'Add') and contains(@class, 'oxd-button')]"));
        private final SmartLocator saveButton = new SmartLocator("Save Employee Button",
                        By.xpath("//button[contains(@class, 'oxd-button--primary') and contains(., 'Save')]"))
                        .addBackup(By.xpath("//button[contains(., 'Save') and contains(@class, 'oxd-button')]"));
        private final SmartLocator resetButton = new SmartLocator("Reset Button",
                        By.xpath("//form//button[@type='button' and contains(normalize-space(), 'Reset')]"))
                        .addBackup(By.xpath("//button[contains(., 'Reset')]"));
        private final SmartLocator searchButton = new SmartLocator("Search Button",
                        By.xpath("//button[contains(@class, 'oxd-button--secondary') and contains(., 'Search')]"))
                        .addBackup(By.xpath("//button[contains(., 'Search') and contains(@class, 'oxd-button')]"));
        // Add Employee Form
        private final SmartLocator firstNameInput = new SmartLocator("First Name Input", By.name("firstName"))
                        .addBackup(By.xpath("//input[@name='firstName']"));
        private final SmartLocator lastNameInput = new SmartLocator("Last Name Input", By.name("lastName"))
                        .addBackup(By.xpath("//input[@name='lastName']"));
        private final SmartLocator employeeIdInput = new SmartLocator("Employee ID Input",
                        By.xpath("//label[text()='Employee Id']/../following-sibling::div//input"))
                        .addBackup(By.xpath(
                                        "//label[normalize-space()='Employee Id']/../following-sibling::div//input"));

        // Search Fields
        private final SmartLocator searchIdInput = new SmartLocator("Search Employee ID Input",
                        By.xpath("//label[text()='Employee Id']/../following-sibling::div//input"))
                        .addBackup(By.xpath(
                                        "//label[normalize-space()='Employee Id']/../following-sibling::div//input"));
        // Table & Actions
        private final SmartLocator deleteIcon = new SmartLocator("Delete Icon for First Employee", By.xpath(
                        "(//div[@class='oxd-table-body']//div[contains(@class, 'oxd-table-card')])[1]//button[.//i[contains(@class, 'bi-trash') or contains(@class, 'oxd-icon-delete')]]"))
                        .addBackup(By.xpath(
                                        "(//div[contains(@class, 'oxd-table-body')]//button[contains(@class, 'oxd-button--text') and contains(., 'Delete')])[1]"));
        private final SmartLocator confirmDeleteButton = new SmartLocator("Confirm Delete Button",
                        By.xpath("//button[contains(@class, 'oxd-button--primary') and contains(., 'Yes, Delete')]"))
                        .addBackup(By.xpath(
                                        "//button[contains(@class, 'oxd-button--primary') and contains(., 'Confirm')]"));
        // Success Message
        private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
                        By.cssSelector(".oxd-toast-container .oxd-toast--success"))
                        .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));
        // Validation Errors
        private final SmartLocator requiredFieldError = new SmartLocator("Required Field Error", By
                        .xpath("//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'Required')]"))
                        .addBackup(By.xpath("//span[contains(., 'Required')]"));
        // Employee Profile Header (to confirm profile page loaded)
        private final SmartLocator personalDetailsHeader = new SmartLocator("Personal Details Header",
                        By.xpath("//h6[text()='Personal Details']"))
                        .addBackup(By.xpath(
                                        "//div[contains(@class, 'oxd-topbar-header-title') and contains(., 'Personal Details')]"));

        // Spinner to wait for when searching
        private final SmartLocator loadingSpinner = new SmartLocator("Loading Spinner",
                        By.xpath("//div[contains(@class, 'oxd-table-spinner')]"))
                        .addBackup(By.xpath("//div[contains(@class, 'oxd-table-spinner') and contains(., 'Loading')]"));
        // --- Actions ---

        @Step("Click 'Add' Employee Button")
        public PIMPage clickAddButton() {
                // Wait for the button to be interactive to avoid 'no such element' errors
                driver.verification().isElementVisible(addButton.getPrimary());
                driver.element().click(addButton);
                return this;
        }

        @Step("Enter First Name: {fName}, Last Name: {lName}")
        public PIMPage enterEmployeeName(String fName, String lName) {
                driver.element().type(firstNameInput, fName);
                driver.element().type(lastNameInput, lName);
                return this;
        }

        @Step("Set Employee ID manually: {id}")
        public PIMPage enterEmployeeId(String id) {
                // 1. Clear the auto-generated value
                driver.element().clearField(employeeIdInput);
                // 2. Type the new unique ID
                LogsManager.info("Entered Employee ID passed: " + id);
                driver.element().type(employeeIdInput, id);
                LogsManager.info("Entered Employee ID actually: "
                                + driver.element().getAttribute(employeeIdInput, "value"));
                return this;
        }

        @Step("Click Save Employee")
        public PIMPage clickSave() {
                driver.element().click(saveButton);
                return this;
        }

        @Step("Search Employee by ID: {id}")
        public PIMPage searchEmployeeById(String id) {
                try {
                        Thread.sleep(2000);
                } catch (Exception e) {
                }
                // Wait for the Reset button to be visible before interacting
                driver.verification().isElementVisible(resetButton.getPrimary());
                driver.element().click(resetButton);

                // Wait specifically for the ID input to be cleared/ready after reset
                // (Optional: add a small sleep if the reset animation is slow,
                // but explicit typing usually handles it)

                driver.element().type(searchIdInput, id);
                driver.element().click(searchButton);
                try {
                        Thread.sleep(2000);
                } catch (Exception e) {
                } // Wait for table refresh
                return this;
        }

        @Step("Delete First Employee in Table")
        public PIMPage deleteFirstEmployee() {
                driver.element().click(deleteIcon);
                driver.element().click(confirmDeleteButton);
                return this;
        }

        // --- Validations ---

        @Step("Verify Success Toast Message")
        public PIMPage verifySuccessMessage() {
                driver.verification().isElementVisible(successMessage.getPrimary());
                return this;
        }

        @Step("Verify Employee Profile is Open")
        public PIMPage verifyProfilePageLoaded() {
                driver.verification().isElementVisible(personalDetailsHeader.getPrimary());
                return this;
        }

        @Step("Verify Employee with ID {id} is in Search Results")
        public PIMPage verifyEmployeeInTable(String id) {
                // FIX: Use 'normalize-space()' to ignore whitespace padding
                // FIX: Use 'contains' to be more robust than strict text equality
                driver.verification().isElementVisible(By.xpath("//div[contains(normalize-space(),'" + id + "')]"));
                return this;
        }

        @Step("Verify 'Required' error message is visible")
        public PIMPage verifyRequiredFieldError() {
                driver.verification().isElementVisible(requiredFieldError.getPrimary());
                return this;
        }

        public String getAutoGeneratedEmployeeId() {
                // Wait for the Employee ID input to be visible and have a value
                driver.verification().isElementVisible(employeeIdInput.getPrimary());
                String autoId = driver.element().getAttribute(employeeIdInput, "value");
                LogsManager.info("Auto-generated Employee ID: " + autoId);
                return autoId;
        }
}