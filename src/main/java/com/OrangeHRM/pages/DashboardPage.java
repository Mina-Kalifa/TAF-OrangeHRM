package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DashboardPage {
    private final GUIDriver driver;

    public DashboardPage(GUIDriver driver) {
        this.driver = driver;
    }

    // --- Locators using smart locators ---
    private final SmartLocator timeAtWorkWidget = new SmartLocator("Time at Work Widget",
            By.xpath("//p[text()='Time at Work']"))
            .addBackup(
                    By.xpath("//div[contains(@class, 'orangehrm-dashboard-widget') and contains(., 'Time at Work')]"));
    private final SmartLocator myActionsWidget = new SmartLocator("My Actions Widget",
            By.xpath("//p[text()='My Actions']"))
            .addBackup(By.xpath("//div[contains(@class, 'orangehrm-dashboard-widget') and contains(., 'My Actions')]"));
    private final SmartLocator quickLaunchWidget = new SmartLocator("Quick Launch Widget",
            By.xpath("//p[text()='Quick Launch']"))
            .addBackup(
                    By.xpath("//div[contains(@class, 'orangehrm-dashboard-widget') and contains(., 'Quick Launch')]"));
    private final SmartLocator buzzLatestPostsWidget = new SmartLocator("Buzz Latest Posts Widget",
            By.xpath("//p[text()='Buzz Latest Posts']"))
            .addBackup(By.xpath(
                    "//div[contains(@class, 'orangehrm-dashboard-widget') and contains(., 'Buzz Latest Posts')]"));

    // --- Validations ---

    @Step("Verify 'Time at Work' widget is visible")
    public DashboardPage verifyTimeAtWorkWidget() {
        driver.verification().isElementVisible(timeAtWorkWidget.getPrimary());
        return this;
    }

    @Step("Verify 'My Actions' widget is visible")
    public DashboardPage verifyMyActionsWidget() {
        driver.verification().isElementVisible(myActionsWidget.getPrimary());
        return this;
    }

    @Step("Verify 'Quick Launch' widget is visible")
    public DashboardPage verifyQuickLaunchWidget() {
        driver.verification().isElementVisible(quickLaunchWidget.getPrimary());
        return this;
    }

    @Step("Verify 'Buzz Latest Posts' widget is visible")
    public DashboardPage verifyBuzzLatestPostsWidget() {
        driver.verification().isElementVisible(buzzLatestPostsWidget.getPrimary());
        return this;
    }
}
