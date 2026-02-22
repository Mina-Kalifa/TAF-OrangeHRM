package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LeavePage {
    private final GUIDriver driver;

    public LeavePage(GUIDriver driver) {
        this.driver = driver;
    }

    // --- Locators using Smart Locator ---
    private final SmartLocator assignLeaveTab = new SmartLocator("Assign Leave Tab",
            By.xpath("//a[text()='Assign Leave']"))
            .addBackup(By.xpath("//div[@class='oxd-tabs-content']//a[contains(., 'Assign Leave')]"));
    private final SmartLocator employeeNameInput = new SmartLocator("Employee Name Input",
            By.xpath("//label[text()='Employee Name']/../following-sibling::div//input"))
            .addBackup(By.xpath("//label[normalize-space()='Employee Name']/../following-sibling::div//input"));
    private final SmartLocator employeeNameOption = new SmartLocator("Employee Name Auto-complete Option",
            By.xpath("//div[@role='listbox']//span"))
            .addBackup(By.xpath("//div[@role='listbox']//div[contains(@class, 'oxd-autocomplete-option')]"));
    private final SmartLocator leaveTypeDropdown = new SmartLocator("Leave Type Dropdown",
            By.xpath("//label[text()='Leave Type']/../following-sibling::div//div[@class='oxd-select-text-input']"))
            .addBackup(By.xpath(
                    "//label[normalize-space()='Leave Type']/../following-sibling::div//div[contains(@class, 'oxd-select-text-input')]"));
    private final SmartLocator fromDateInput = new SmartLocator("From Date Input",
            By.xpath("//label[text()='From Date']/../following-sibling::div//input"))
            .addBackup(By.xpath("//label[normalize-space()='From Date']/../following-sibling::div//input"));
    private final SmartLocator toDateInput = new SmartLocator("To Date Input",
            By.xpath("//label[text()='To Date']/../following-sibling::div//input"))
            .addBackup(By.xpath("//label[normalize-space()='To Date']/../following-sibling::div//input"));
    private final SmartLocator searchButton = new SmartLocator("Search Button",
            By.xpath("//button[contains(.,'Assign')]"))
            .addBackup(By.cssSelector(".oxd-button--secondary"));
    private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
            By.cssSelector(".oxd-toast-container .oxd-toast--success"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));

    // Validation Errors
    private final SmartLocator requiredFieldError = new SmartLocator("Required Field Error",
            By.xpath("//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'Required')]"))
            .addBackup(By.xpath("//span[contains(., 'Required')]"));
    private final SmartLocator invalidDateRangeError = new SmartLocator("Invalid Date Range Error", By.xpath(
            "//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'should be after')]"))
            .addBackup(By.xpath("//span[contains(., 'after')]"));

    // Popup that sometimes appears if balance is insufficient
    private final By confirmButton = By.xpath("//button[contains(.,'Ok')]");

    // --- Actions ---

    @Step("Click Assign Leave Tab")
    public LeavePage clickAssignLeave() {
        driver.element().click(assignLeaveTab);
        return this;
    }

    @Step("Enter Employee Name: {name}")
    public LeavePage enterEmployeeName(String name) {
        driver.element().type(employeeNameInput, name);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        } // Wait for API
        driver.element().click(employeeNameOption);
        return this;
    }

    @Step("Select Leave Type: {type}")
    public LeavePage selectLeaveType(String type) {
        driver.element().click(leaveTypeDropdown);
        driver.element().click(By.xpath("//div[@role='listbox']//span[text()='" + type + "']"));
        return this;
    }

    @Step("Fill From Date: {date}")
    public LeavePage fillFromDate(String date) {
        driver.element().clearField(fromDateInput);
        driver.element().type(fromDateInput, date);
        return this;
    }

    @Step("Fill To Date: {date}")
    public LeavePage fillToDate(String date) {
        driver.element().clearField(toDateInput);
        driver.element().type(toDateInput, date);
        return this;
    }

    @Step("Click Assign Button")
    public LeavePage clickAssign() {
        driver.element().click(searchButton);

        // Handle "Insufficient Balance" warning if it appears (common in demo data)
        try {
            org.openqa.selenium.support.ui.WebDriverWait shortWait = new org.openqa.selenium.support.ui.WebDriverWait(
                    driver.get(), java.time.Duration.ofSeconds(2));
            shortWait
                    .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(confirmButton));
            driver.element().click(confirmButton);
        } catch (Exception e) {
            // Element not found, proceed normally
        }
        return this;
    }

    // --- Validations ---
    @Step("Verify Leave Assigned Successfully")
    public LeavePage verifySuccessMessage() {
        driver.verification().isElementVisible(successMessage.getPrimary());
        return this;
    }

    @Step("Verify 'Required' error message is visible")
    public LeavePage verifyRequiredFieldError() {
        driver.verification().isElementVisible(requiredFieldError.getPrimary());
        return this;
    }

    @Step("Verify 'To date should be after from date' error message")
    public LeavePage verifyInvalidDateRangeError() {
        driver.verification().isElementVisible(invalidDateRangeError.getPrimary());
        return this;
    }
}