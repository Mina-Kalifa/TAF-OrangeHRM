package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.DashboardPage;
import com.OrangeHRM.pages.HomePage;
import com.OrangeHRM.pages.OrangeLoginPage;
import com.OrangeHRM.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Dashboard Module")
@Story("Dashboard Widgets Visibility")
@Severity(SeverityLevel.NORMAL)
@Owner("Mina")
@UITest
public class DashboardTest extends BaseTest {

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();

        // Login is required to access Dashboard
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify all main widgets load properly for Admin on Dashboard")
    @Test
    public void verifyDashboardWidgetsTC() {
        new HomePage(driver).navigateToDashboard()
                .verifyTimeAtWorkWidget()
                .verifyMyActionsWidget()
                .verifyQuickLaunchWidget()
                .verifyBuzzLatestPostsWidget();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
