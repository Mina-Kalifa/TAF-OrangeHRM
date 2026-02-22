package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AdminPage {
        private final GUIDriver driver;

        public AdminPage(GUIDriver driver) {
                this.driver = driver;
        }

        // --- Smart Locators ---
        private final SmartLocator addButton = new SmartLocator("Add User Button",
                        By.xpath("//button[contains(.,'Add')]"))
                        .addBackup(By.cssSelector(".oxd-button--secondary")); // Backup locator if primary fails
        private final SmartLocator saveButton = new SmartLocator("Save Button",
                        By.xpath("//button[@type='submit' and contains(normalize-space(), 'Save')]"))
                        .addBackup(By.xpath(
                                        "//button[contains(@class, 'oxd-button--primary') and contains(., 'Save')]"));
        private final SmartLocator resetButton = new SmartLocator("Reset Button",
                        By.xpath("//button[@type='button' and contains(normalize-space(), 'Reset')]"))
                        .addBackup(By.xpath("//button[contains(., 'Reset')]"));
        private final SmartLocator searchButton = new SmartLocator("Search Button",
                        By.xpath("//button[contains(.,'Search')]"))
                        .addBackup(By.cssSelector(".oxd-button--secondary"));
        private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
                        By.cssSelector(".oxd-toast-container .oxd-toast--success"))
                        .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));
        // Form Fields
        private final SmartLocator userRoleDropdown = new SmartLocator("User Role Dropdown",
                        By.xpath("//label[text()='User Role']/../following-sibling::div//div[@class='oxd-select-text-input']"))
                        .addBackup(By.xpath(
                                        "//label[normalize-space()='User Role']/../following-sibling::div//div[contains(@class, 'oxd-select-text-input')]"));
        private final SmartLocator statusDropdown = new SmartLocator("Status Dropdown",
                        By.xpath("//label[text()='Status']/../following-sibling::div//div[@class='oxd-select-text-input']"))
                        .addBackup(By.xpath(
                                        "//label[normalize-space()='Status']/../following-sibling::div//div[contains(@class, 'oxd-select-text-input')]"));
        private final SmartLocator employeeNameInput = new SmartLocator("Employee Name Input",
                        By.xpath("//label[text()='Employee Name']/../following-sibling::div//input"))
                        .addBackup(By.xpath(
                                        "//label[normalize-space()='Employee Name']/../following-sibling::div//input"));
        private final SmartLocator employeeNameOption = new SmartLocator("Employee Name Auto-complete Option",
                        By.xpath("//div[@role='listbox']//span"))
                        .addBackup(By.xpath(
                                        "//div[@role='listbox']//div[contains(@class, 'oxd-autocomplete-option')]"));
        private final SmartLocator usernameInput = new SmartLocator("Username Input",
                        By.xpath("//label[text()='Username']/../following-sibling::div//input"))
                        .addBackup(By.xpath("//label[normalize-space()='Username']/../following-sibling::div//input"));
        private final SmartLocator passwordInput = new SmartLocator("Password Input (Admin user)",
                        By.xpath(
                                        "//label[contains(., 'Password') and not(contains(., 'Confirm'))]/../following-sibling::div//input[@type='password']"))
                        .addBackup(By.xpath(
                                        "//div[contains(@class, 'user-password-cell')]//input[@type='password']"));
        private final SmartLocator confirmPasswordInput = new SmartLocator("Confirm Password Input",
                        By.xpath("//label[contains(., 'Confirm Password')]/../following-sibling::div//input[@type='password']"))
                        .addBackup(By.xpath(
                                        "//label[normalize-space()='Confirm Password *']/../following-sibling::div//input[@type='password']"));

        // Search Results (search input section is often separate; keep specific
        // locator)
        private final SmartLocator searchUsernameInput = new SmartLocator("Search Username Input",
                        By.xpath("//label[text()='Username']/../following-sibling::div//input"))
                        .addBackup(By.xpath("//label[normalize-space()='Username']/../following-sibling::div//input"));
        private final SmartLocator deleteIcon = new SmartLocator("Delete Icon for First User",
                        By.xpath(
                                        "(//div[@class='oxd-table-body']//div[contains(@class, 'oxd-table-card')])[1]//button[.//i[contains(@class, 'bi-trash') or contains(@class, 'oxd-icon-delete')]]"))
                        .addBackup(By.xpath(
                                        "(//div[contains(@class, 'oxd-table-body')]//button[contains(@class, 'oxd-button--text') and contains(., 'Delete')])[1]"));
        private final SmartLocator confirmDeleteButton = new SmartLocator("Confirm Delete Button",
                        By.xpath("//button[contains(.,'Yes, Delete')]"))
                        .addBackup(By.xpath("//button[contains(.,'Confirm')]"));

        // Validation Errors
        private final SmartLocator passwordMismatchError = new SmartLocator("Password Mismatch Error", By.xpath(
                        "//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'Passwords do not match')]"))
                        .addBackup(By.xpath("//span[contains(., 'Passwords do not match')]"));
        private final SmartLocator requiredFieldError = new SmartLocator("Required Field Error",
                        By.xpath("//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'Required')]"))
                        .addBackup(By.xpath("//span[contains(., 'Required')]"));
        private final SmartLocator invalidPasswordError = new SmartLocator("Invalid Password Error", By
                        .xpath("//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'Should have at least')]"))
                        .addBackup(By.xpath("//span[contains(., 'Should have at least')]"));

        // --- Actions ---

        @Step("Click 'Add' User Button")
        public AdminPage clickAddButton() {
                driver.element().click(addButton);
                return this;
        }

        @Step("Select User Role: {role}")
        public AdminPage selectUserRole(String role) {
                driver.element().click(userRoleDropdown);
                driver.element().click(
                                By.xpath("//div[@role='listbox']//div[contains(normalize-space(.), '" + role + "')]"));
                return this;
        }

        @Step("Select Status: {status}")
        public AdminPage selectStatus(String status) {
                driver.element().click(statusDropdown);
                driver.element().click(By
                                .xpath("//div[@role='listbox']//div[contains(normalize-space(.), '" + status + "')]"));
                return this;
        }

        @Step("Enter Employee Name: {name}")
        public AdminPage enterEmployeeName(String name) {
                driver.element().type(employeeNameInput, name);

                // Wait for the auto-complete API to return results
                try {
                        Thread.sleep(2000);
                } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                }

                driver.element().click(employeeNameOption);
                return this;
        }

        @Step("Enter Username: {username}")
        public AdminPage enterUsername(String username) {
                driver.element().type(usernameInput, username);
                return this;
        }

        @Step("Enter Password")
        public AdminPage enterPassword(String password) {
                return enterPassword(password, password);
        }

        @Step("Enter Password: {password} and Confirm Password: {confirmPassword}")
        public AdminPage enterPassword(String password, String confirmPassword) {
                driver.element().type(passwordInput, password);
                driver.element().type(confirmPasswordInput, confirmPassword);
                return this;
        }

        @Step("Click Save")
        public AdminPage clickSave() {
                driver.element().click(saveButton);
                return this;
        }

        @Step("Search for Username: {username}")
        public AdminPage searchUser(String username) {
                driver.element().click(resetButton); // Clear previous searches
                driver.element().type(searchUsernameInput, username);
                driver.element().click(searchButton);
                try {
                        Thread.sleep(2000);
                } catch (Exception e) {
                } // Wait for table refresh
                return this;
        }

        @Step("Delete first user in table")
        public AdminPage deleteFirstUser() {
                driver.element().click(deleteIcon);
                driver.element().click(confirmDeleteButton);
                return this;
        }

        // --- Validations ---

        @Step("Verify Success Toast Message Appears")
        public AdminPage verifySuccessMessage() {
                driver.verification().isElementVisible(successMessage.getPrimary());
                return this;
        }

        @Step("Verify User {username} exists in table")
        public AdminPage verifyUserInTable(String username) {
                driver.verification()
                                .isElementVisible(By.xpath("//div[contains(normalize-space(.), '" + username + "')]"));
                return this;
        }

        @Step("Verify 'Passwords do not match' error message")
        public AdminPage verifyPasswordMismatchError() {
                driver.verification().isElementVisible(passwordMismatchError.getPrimary());
                return this;
        }

        @Step("Verify 'Required' error message is visible")
        public AdminPage verifyRequiredFieldError() {
                driver.verification().isElementVisible(requiredFieldError.getPrimary());
                return this;
        }

        @Step("Verify 'Invalid Password' size error message")
        public AdminPage verifyInvalidPasswordError() {
                driver.verification().isElementVisible(invalidPasswordError.getPrimary());
                return this;
        }
}