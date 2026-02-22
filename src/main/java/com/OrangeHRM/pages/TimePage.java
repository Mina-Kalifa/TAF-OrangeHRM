package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class TimePage {
    private final GUIDriver driver;

    public TimePage(GUIDriver driver) {
        this.driver = driver;
    }

    private final SmartLocator attendanceDropdown = new SmartLocator("Attendance Dropdown",
            By.xpath("//span[normalize-space()='Attendance']"))
            .addBackup(By
                    .xpath("//li[contains(@class, 'oxd-topbar-body-nav-tab')]//span[contains(text(), 'Attendance')]"));
    private final SmartLocator punchInOutLink = new SmartLocator("Punch In/Out Link",
            By.xpath("//a[normalize-space()='Punch In/Out']"))
            .addBackup(By.xpath("//ul[@class='oxd-dropdown-menu']//a[contains(text(), 'Punch In/Out')]"));
    private final SmartLocator noteInput = new SmartLocator("Note Input",
            By.xpath("//label[text()='Note']/../following-sibling::div//textarea"))
            .addBackup(By.tagName("textarea"));
    private final SmartLocator punchButton = new SmartLocator("Punch In/Out Button", By
            .xpath("//button[contains(@class, 'oxd-button--secondary') and (contains(., 'In') or contains(., 'Out'))]"))
            .addBackup(By.xpath("//div[contains(@class, 'orangehrm-card-container')]//button[@type='submit']"));
    private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
            By.cssSelector(".oxd-toast-container .oxd-toast--success"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));

    @Step("Navigate to Punch In/Out")
    public TimePage navigateToPunchInOut() {
        driver.element().click(attendanceDropdown);
        driver.element().click(punchInOutLink);
        return this;
    }

    @Step("Enter Note: {note}")
    public TimePage enterNote(String note) {
        driver.element().type(noteInput, note);
        return this;
    }

    @Step("Click Punch Button")
    public TimePage clickPunchButton() {
        driver.element().click(punchButton);
        return this;
    }

    @Step("Verify Success Message")
    public TimePage verifySuccessMessage() {
        driver.verification().isElementVisible(successMessage.getPrimary());
        return this;
    }
}
