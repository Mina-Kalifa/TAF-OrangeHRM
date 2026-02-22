package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class MyInfoPage {
        private final GUIDriver driver;

        public MyInfoPage(GUIDriver driver) {
                this.driver = driver;
        }

        // --- Locators using smart locators ---
        private final SmartLocator personalDetailsTab = new SmartLocator("Personal Details Tab",
                        By.xpath("//a[text()='Personal Details']"))
                        .addBackup(By.xpath("//div[@class='oxd-tabs-content']//a[contains(., 'Personal Details')]"));
        private final SmartLocator nicknameInput = new SmartLocator("Nickname Input",
                        By.xpath("//label[text()='Nickname']/../following-sibling::div//input"))
                        .addBackup(By.xpath("//label[normalize-space()='Nickname']/../following-sibling::div//input"));
        private final SmartLocator firstSaveButton = new SmartLocator("First Save Button (Personal Details)",
                        By.xpath("//div[@class='oxd-form-actions']//button[contains(.,'Save')]"))
                        .addBackup(By.xpath(
                                        "//div[@class='oxd-form-actions']//button[contains(@class, 'oxd-button--primary') and contains(., 'Save')]"));
        private final SmartLocator firstNameInput = new SmartLocator("First Name Input", By.name("firstName"))
                        .addBackup(By.xpath("//input[@name='firstName']"));
        private final SmartLocator lastNameInput = new SmartLocator("Last Name Input", By.name("lastName"))
                        .addBackup(By.xpath("//input[@name='lastName']"));
        private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
                        By.cssSelector(".oxd-toast-container .oxd-toast--success"))
                        .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));

        // Validation Errors
        private final SmartLocator requiredFieldError = new SmartLocator("Required Field Error",
                        By.xpath("//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'Required')]"))
                        .addBackup(By.xpath("//span[contains(., 'Required')]"));
        // --- Actions ---

        @Step("Update Nickname to: {nickname}")
        public MyInfoPage updateNickname(String nickname) {
                // Clear existing value first
                driver.element().clearField(nicknameInput);
                driver.element().type(nicknameInput, nickname);
                return this;
        }

        @Step("Click Save (Personal Details)")
        public MyInfoPage clickSave() {
                driver.element().click(firstSaveButton);
                return this;
        }

        @Step("Clear First Name")
        public MyInfoPage clearFirstName() {
                // Use keyboard events to clear React inputs accurately
                driver.element().clearField(firstNameInput);
                driver.element().type(firstNameInput, " ");
                driver.element().clearField(firstNameInput);
                try {
                        Thread.sleep(1000);
                } catch (Exception e) {
                }
                return this;
        }

        @Step("Clear Last Name")
        public MyInfoPage clearLastName() {
                driver.element().clearField(lastNameInput);
                driver.element().type(lastNameInput, " ");
                driver.element().clearField(lastNameInput);
                try {
                        Thread.sleep(1000);
                } catch (Exception e) {
                }
                return this;
        }

        // --- Validations ---

        @Step("Verify Update Success Message")
        public MyInfoPage verifySuccessMessage() {
                driver.verification().isElementVisible(successMessage.getPrimary());
                return this;
        }

        @Step("Verify Nickname saved as: {expected}")
        public MyInfoPage verifyNickname(String expected) {
                String actual = driver.element().getAttribute(nicknameInput, "value");
                driver.verification().Equals(actual, expected, "Nickname did not save correctly");
                return this;
        }

        @Step("Verify 'Required' error message is visible")
        public MyInfoPage verifyRequiredFieldError() {
                driver.verification().isElementVisible(requiredFieldError.getPrimary());
                return this;
        }
}