package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DirectoryPage {
    private final GUIDriver driver;

    public DirectoryPage(GUIDriver driver) {
        this.driver = driver;
    }

    private final SmartLocator searchNameInput = new SmartLocator("Search Employee Name",
            By.xpath("//label[text()='Employee Name']/../following-sibling::div//input"))
            .addBackup(By.xpath("//input[@placeholder='Type for hints...']"));
    private final SmartLocator searchButton = new SmartLocator("Search Button",
            By.xpath("//button[@type='submit' and contains(., 'Search')]"))
            .addBackup(By.xpath("//div[@class='oxd-table-filter']//button[contains(@class, 'oxd-button--secondary')]"));
    private final SmartLocator employeeCard = new SmartLocator("Employee Card",
            By.xpath("//div[contains(@class, 'oxd-grid-item')]//p[contains(@class, 'oxd-text--p')]"))
            .addBackup(By.cssSelector(".oxd-grid-item .orangehrm-directory-card-header"));
    private final SmartLocator noRecordsMessage = new SmartLocator("No Records Found Message",
            By.xpath("//div[contains(@class, 'oxd-toast-content')]//p[contains(text(), 'No Records Found')]"))
            .addBackup(By.xpath("//*[contains(normalize-space(), 'No Records Found')]"));

    @Step("Search Employee Name: {name}")
    public DirectoryPage searchEmployee(String name) {
        driver.element().type(searchNameInput, name);
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
        }
        driver.element().click(searchButton);
        return this;
    }

    @Step("Verify Employee Card is Visible")
    public DirectoryPage verifyEmployeeCardVisible() {
        driver.verification().isElementVisible(employeeCard.getPrimary());
        return this;
    }

    @Step("Verify 'No Records Found' message is visible")
    public DirectoryPage verifyNoRecordsMessage() {
        driver.verification().isElementVisible(noRecordsMessage.getPrimary());
        return this;
    }
}
