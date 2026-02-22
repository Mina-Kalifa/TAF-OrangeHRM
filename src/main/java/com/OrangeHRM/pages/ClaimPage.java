package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ClaimPage {
    private final GUIDriver driver;

    public ClaimPage(GUIDriver driver) {
        this.driver = driver;
    }

    private final SmartLocator submitClaimButton = new SmartLocator("Submit Claim Button",
            By.xpath("//a[contains(text(), 'Submit Claim')]"))
            .addBackup(By.xpath("//button[contains(., 'Submit Claim')]"));
    private final SmartLocator eventDropdown = new SmartLocator("Event Dropdown",
            By.xpath("//label[text()='Event']/../following-sibling::div//div[@class='oxd-select-wrapper']"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-select-text')]"));
    private final SmartLocator eventOption = new SmartLocator("Event Option (Accommodation)",
            By.xpath("//span[contains(text(), 'Accommodation')]"))
            .addBackup(By.xpath("//div[@role='listbox']//span[2]")); // Select first/second if specific not found
    private final SmartLocator currencyDropdown = new SmartLocator("Currency Dropdown",
            By.xpath("//label[text()='Currency']/../following-sibling::div//div[@class='oxd-select-wrapper']"))
            .addBackup(By.xpath("(//div[contains(@class, 'oxd-select-text')])[2]"));
    private final SmartLocator currencyOption = new SmartLocator("Currency Option (USD)",
            By.xpath("//span[contains(text(), 'United States Dollar')]"))
            .addBackup(By.xpath("//div[@role='listbox']//span[2]"));
    private final SmartLocator remarksInput = new SmartLocator("Remarks Textarea",
            By.xpath("//label[text()='Remarks']/../following-sibling::div//textarea"))
            .addBackup(By.tagName("textarea"));
    private final SmartLocator createButton = new SmartLocator("Create Button",
            By.xpath("//button[@type='submit' and contains(., 'Create')]"))
            .addBackup(By.xpath("//button[contains(@class, 'oxd-button--secondary')]"));
    private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
            By.cssSelector(".oxd-toast-container .oxd-toast--success"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));

    @Step("Click Submit Claim")
    public ClaimPage clickSubmitClaim() {
        driver.element().click(submitClaimButton);
        return this;
    }

    @Step("Select Event and Currency")
    public ClaimPage selectEventAndCurrency() {
        driver.element().click(eventDropdown);
        driver.element().click(eventOption);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
        driver.element().click(currencyDropdown);
        driver.element().click(currencyOption);
        return this;
    }

    @Step("Enter Remarks: {remarks}")
    public ClaimPage enterRemarks(String remarks) {
        driver.element().type(remarksInput, remarks);
        return this;
    }

    @Step("Click Create Button")
    public ClaimPage clickCreateButton() {
        driver.element().click(createButton);
        return this;
    }

    @Step("Verify Success Message")
    public ClaimPage verifySuccessMessage() {
        driver.verification().isElementVisible(successMessage.getPrimary());
        return this;
    }
}
