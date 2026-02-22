package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.BuzzPage;
import com.OrangeHRM.pages.HomePage;
import com.OrangeHRM.pages.OrangeLoginPage;
import com.OrangeHRM.tests.BaseTest;
import com.OrangeHRM.utils.TimeManager;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Buzz Module")
@Story("Post Status Update")
@Severity(SeverityLevel.NORMAL)
@Owner("Mina")
@UITest
public class BuzzTest extends BaseTest {

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify Admin can post a status update on Buzz")
    @Test
    public void postStatusUpdateTC() {
        String dynamicPost = "Hello Team! Automated test post at: " + TimeManager.getSimpleTimestamp();

        new HomePage(driver).navigateToBuzz()
                .enterPostText(dynamicPost)
                .clickPostButton()
                .verifySuccessMessage();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
