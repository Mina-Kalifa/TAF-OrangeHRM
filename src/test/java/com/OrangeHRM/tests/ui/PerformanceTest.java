package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.HomePage;
import com.OrangeHRM.pages.OrangeLoginPage;
import com.OrangeHRM.pages.PerformancePage;
import com.OrangeHRM.tests.BaseTest;
import com.OrangeHRM.utils.TimeManager;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Performance Module")
@Story("Manage KPIs")
@Severity(SeverityLevel.NORMAL)
@Owner("Mina")
@UITest
public class PerformanceTest extends BaseTest {

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify Admin can add a new Key Performance Indicator")
    @Test
    public void addKPITC() {
        String kpiName = "Test_KPI_" + TimeManager.getSimpleTimestamp();

        new HomePage(driver).navigateToPerformance()
                .navigateToKPIs()
                .clickAddKPI()
                .enterKPIDetails(kpiName)
                .clickSave()
                .verifySuccessMessage();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
