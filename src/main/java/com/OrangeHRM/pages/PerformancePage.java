package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PerformancePage {
    private final GUIDriver driver;

    public PerformancePage(GUIDriver driver) {
        this.driver = driver;
    }

    private final SmartLocator configureDropdown = new SmartLocator("Configure Dropdown",
            By.xpath("//span[normalize-space()='Configure']"))
            .addBackup(
                    By.xpath("//li[contains(@class, 'oxd-topbar-body-nav-tab')]//span[contains(text(), 'Configure')]"));
    private final SmartLocator kpisLink = new SmartLocator("KPIs Link", By.xpath("//a[normalize-space()='KPIs']"))
            .addBackup(By.xpath("//ul[@class='oxd-dropdown-menu']//a[contains(text(), 'KPIs')]"));
    private final SmartLocator addKpiButton = new SmartLocator("Add KPI Button",
            By.xpath("//button[contains(., 'Add')]"))
            .addBackup(By.xpath("//div[@class='orangehrm-header-container']//button"));
    private final SmartLocator kpiNameInput = new SmartLocator("KPI Name Input",
            By.xpath("//label[text()='Key Performance Indicator']/../following-sibling::div//input"))
            .addBackup(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
    private final SmartLocator jobTitleDropdown = new SmartLocator("Job Title Dropdown",
            By.xpath("//label[text()='Job Title']/../following-sibling::div//div[@class='oxd-select-wrapper']"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-select-text')]"));
    private final SmartLocator jobTitleOption = new SmartLocator("Job Title Option",
            By.xpath("//div[@role='listbox']//span[2]"))
            .addBackup(By.xpath("//span[contains(text(), 'QA Engineer') or contains(text(), 'CEO')]"));
    private final SmartLocator saveButton = new SmartLocator("Save Button",
            By.xpath("//button[@type='submit' and contains(., 'Save')]"))
            .addBackup(By.xpath("//button[contains(@class, 'oxd-button--secondary')]"));
    private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
            By.cssSelector(".oxd-toast-container .oxd-toast--success"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));

    @Step("Navigate to Configure KPIs")
    public PerformancePage navigateToKPIs() {
        driver.element().click(configureDropdown);
        driver.element().click(kpisLink);
        return this;
    }

    @Step("Click Add KPI")
    public PerformancePage clickAddKPI() {
        driver.element().click(addKpiButton);
        return this;
    }

    @Step("Enter KPI Details: {kpiName}")
    public PerformancePage enterKPIDetails(String kpiName) {
        driver.element().type(kpiNameInput, kpiName);
        driver.element().click(jobTitleDropdown);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
        driver.element().click(jobTitleOption);
        return this;
    }

    @Step("Click Save Button")
    public PerformancePage clickSave() {
        driver.element().click(saveButton);
        return this;
    }

    @Step("Verify Success Message")
    public PerformancePage verifySuccessMessage() {
        driver.verification().isElementVisible(successMessage.getPrimary());
        return this;
    }
}
