package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class RecruitmentPage {
    private final GUIDriver driver;

    public RecruitmentPage(GUIDriver driver) {
        this.driver = driver;
    }

    // --- Locators ---
    private final SmartLocator addButton = new SmartLocator("Add Candidate Button",
            By.xpath("//button[contains(.,'Add')]"))
            .addBackup(By.cssSelector(".oxd-button--secondary"));
    private final SmartLocator saveButton = new SmartLocator("Save Button", By.xpath("//button[contains(.,'Save')]"))
            .addBackup(By.cssSelector(".oxd-button--primary"));

    // Add Candidate Form
    private final SmartLocator firstNameInput = new SmartLocator("First Name Input", By.name("firstName"))
            .addBackup(By.xpath("//input[@name='firstName']"));
    private final SmartLocator lastNameInput = new SmartLocator("Last Name Input", By.name("lastName"))
            .addBackup(By.xpath("//input[@name='lastName']"));
    private final SmartLocator emailInput = new SmartLocator("Email Input",
            By.xpath("//label[text()='Email']/../following-sibling::div//input"))
            .addBackup(By.xpath("//label[normalize-space()='Email']/../following-sibling::div//input"));
    private final SmartLocator vacancyDropdown = new SmartLocator("Vacancy Dropdown",
            By.xpath(
                    "//label[normalize-space()='Vacancy']/../following-sibling::div//i[contains(@class, 'oxd-select-text--arrow')]"))
            .addBackup(By.xpath(
                    "//label[normalize-space()='Vacancy']/../following-sibling::div//div[contains(@class, 'oxd-select-text-input')]"));

    // Application Stages (Status)
    private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
            By.cssSelector(".oxd-toast-container .oxd-toast--success"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));

    // Validation Errors
    private final SmartLocator requiredFieldError = new SmartLocator("Required Field Error",
            By.xpath("//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'Required')]"))
            .addBackup(By.xpath("//span[contains(., 'Required')]"));
    private final SmartLocator invalidEmailError = new SmartLocator("Invalid Email Error", By.xpath(
            "//span[contains(@class, 'oxd-input-field-error-message') and contains(normalize-space(), 'Expected format')]"))
            .addBackup(By.xpath("//span[contains(normalize-space(), 'Expected format')]"));
    // --- Actions ---

    @Step("Click Add Candidate")
    public RecruitmentPage clickAdd() {
        driver.element().click(addButton);
        return this;
    }

    @Step("Enter Candidate Details: {fName} {lName}")
    public RecruitmentPage enterCandidateDetails(String fName, String lName, String email) {
        driver.element().type(firstNameInput, fName);
        driver.element().type(lastNameInput, lName);
        driver.element().type(emailInput, email);
        return this;
    }

    @Step("Select Vacancy: {vacancy}")
    public RecruitmentPage selectVacancy(String vacancy) {
        driver.element().click(vacancyDropdown);
        driver.element().click(By.xpath("//div[@role='listbox']//span[text()='" + vacancy + "']"));
        return this;
    }

    @Step("Click Save")
    public RecruitmentPage clickSave() {
        driver.element().click(saveButton);
        return this;
    }

    // --- Validations ---

    @Step("Verify Candidate Saved Successfully")
    public RecruitmentPage verifySuccessMessage() {
        driver.verification().isElementVisible(successMessage.getPrimary());
        return this;
    }

    @Step("Verify Status is 'Application Initiated'")
    public RecruitmentPage verifyApplicationInitiated() {
        driver.verification().isElementVisible(By.xpath("//p[text()='Status: Application Initiated']"));
        return this;
    }

    @Step("Verify 'Required' error message is visible")
    public RecruitmentPage verifyRequiredFieldError() {
        driver.verification().isElementVisible(requiredFieldError.getPrimary());
        return this;
    }

    @Step("Verify 'Expected format' error message is visible")
    public RecruitmentPage verifyInvalidEmailError() {
        driver.verification().isElementVisible(invalidEmailError.getPrimary());
        return this;
    }
}