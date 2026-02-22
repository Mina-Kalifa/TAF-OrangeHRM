package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.HomePage;
import com.OrangeHRM.pages.OrangeLoginPage;
import com.OrangeHRM.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Time Module")
@Story("Punch In and Out")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mina")
@UITest
public class TimeTest extends BaseTest {

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify user can Punch In/Out")
    @Test
    public void punchInOutTC() {
        new HomePage(driver).navigateToTime()
                .navigateToPunchInOut()
                .enterNote("Automated Punch")
                .clickPunchButton()
                .verifySuccessMessage();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
