package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class HomePage {
    private final GUIDriver driver;

    public HomePage(GUIDriver driver) {
        this.driver = driver;
    }

    // --- Locators (Side Menu) using smart locator ---
    private final SmartLocator adminLink = new SmartLocator("Admin Module Link", By.xpath("//span[text()='Admin']"))
            .addBackup(By.xpath("//a[contains(@href, '/admin')]"));
    private final SmartLocator pimLink = new SmartLocator("PIM Module Link", By.xpath("//span[text()='PIM']"))
            .addBackup(By.xpath("//a[contains(@href, '/pim')]"));
    private final SmartLocator leaveLink = new SmartLocator("Leave Module Link", By.xpath("//span[text()='Leave']"))
            .addBackup(By.xpath("//a[contains(@href, '/leave')]"));
    private final SmartLocator recruitmentLink = new SmartLocator("Recruitment Module Link",
            By.xpath("//span[text()='Recruitment']"))
            .addBackup(By.xpath("//a[contains(@href, '/recruitment')]"));
    private final SmartLocator myInfoLink = new SmartLocator("My Info Module Link",
            By.xpath("//span[text()='My Info']"))
            .addBackup(By.xpath("//a[contains(@href, '/my-info')]"));
    private final SmartLocator timeLink = new SmartLocator("Time Module Link", By.xpath("//span[text()='Time']"))
            .addBackup(By.xpath("//a[contains(@href, '/time')]"));
    private final SmartLocator dashboardLink = new SmartLocator("Dashboard Module Link",
            By.xpath("//span[text()='Dashboard']"))
            .addBackup(By.xpath("//a[contains(@href, '/dashboard')]"));
    private final SmartLocator directoryLink = new SmartLocator("Directory Module Link",
            By.xpath("//span[text()='Directory']"))
            .addBackup(By.xpath("//a[contains(@href, '/directory')]"));
    private final SmartLocator buzzLink = new SmartLocator("Buzz Module Link", By.xpath("//span[text()='Buzz']"))
            .addBackup(By.xpath("//a[contains(@href, '/buzz')]"));
    private final SmartLocator claimLink = new SmartLocator("Claim Module Link", By.xpath("//span[text()='Claim']"))
            .addBackup(By.xpath("//a[contains(@href, '/claim')]"));
    private final SmartLocator performanceLink = new SmartLocator("Performance Module Link",
            By.xpath("//span[text()='Performance']"))
            .addBackup(By.xpath("//a[contains(@href, '/performance')]"));
    private final SmartLocator userDropdown = new SmartLocator("User Dropdown",
            By.xpath("//span[@class='oxd-userdropdown-tab']"))
            .addBackup(By.xpath(
                    "//div[contains(@class, 'oxd-userdropdown')]//span[contains(@class, 'oxd-userdropdown-tab')]"));
    private final SmartLocator logoutLink = new SmartLocator("Logout Link", By.xpath("//a[text()='Logout']"))
            .addBackup(By.xpath("//a[contains(@href, '/logout')]"));

    @Step("Navigate to Recruitment Module")
    public RecruitmentPage navigateToRecruitment() {
        driver.element().click(recruitmentLink);
        return new RecruitmentPage(driver);
    }

    @Step("Navigate to My Info Module")
    public MyInfoPage navigateToMyInfo() {
        driver.element().click(myInfoLink);
        return new MyInfoPage(driver);
    }

    // --- Actions ---
    @Step("Navigate to Admin Module")
    public AdminPage navigateToAdmin() {
        driver.element().click(adminLink);
        return new AdminPage(driver);
    }

    @Step("Navigate to PIM Module")
    public PIMPage navigateToPIM() {
        driver.element().click(pimLink);
        return new PIMPage(driver);
    }

    @Step("Navigate to Leave Module")
    public LeavePage navigateToLeave() {
        driver.element().click(leaveLink);
        return new LeavePage(driver);
    }

    @Step("Navigate to Time Module")
    public TimePage navigateToTime() {
        driver.element().click(timeLink);
        return new TimePage(driver);
    }

    @Step("Navigate to Dashboard Module")
    public DashboardPage navigateToDashboard() {
        driver.element().click(dashboardLink);
        return new DashboardPage(driver);
    }

    @Step("Navigate to Directory Module")
    public DirectoryPage navigateToDirectory() {
        driver.element().click(directoryLink);
        return new DirectoryPage(driver);
    }

    @Step("Navigate to Buzz Module")
    public BuzzPage navigateToBuzz() {
        driver.element().click(buzzLink);
        return new BuzzPage(driver);
    }

    @Step("Navigate to Claim Module")
    public ClaimPage navigateToClaim() {
        driver.element().click(claimLink);
        return new ClaimPage(driver);
    }

    @Step("Navigate to Performance Module")
    public PerformancePage navigateToPerformance() {
        driver.element().click(performanceLink);
        return new PerformancePage(driver);
    }

    @Step("Logout from Application")
    public void logout() {
        driver.element().click(userDropdown);
        driver.element().click(logoutLink);
    }
}