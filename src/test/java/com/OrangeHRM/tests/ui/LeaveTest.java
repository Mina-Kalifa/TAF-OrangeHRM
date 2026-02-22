package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.HomePage;
import com.OrangeHRM.pages.OrangeLoginPage;
import com.OrangeHRM.tests.BaseTest;
import com.OrangeHRM.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Leave Module")
@Story("Assign Leave")
@Severity(SeverityLevel.NORMAL)
@Owner("Mina")
@UITest
public class LeaveTest extends BaseTest {

    @BeforeClass
    public void loadData() {
        testData = new JsonReader("orange-leave-data");
    }

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify Admin can assign leave to an employee")
    @Test
    public void assignLeaveTC() {
        // Note: We use a hardcoded date/employee for stability in the demo environment
        // In a real framework, you would create a fresh employee and calculate dynamic
        // future dates.

        new HomePage(driver).navigateToLeave()
                .clickAssignLeave()
                .enterEmployeeName(testData.getJsonData("employeeName"))
                .selectLeaveType(testData.getJsonData("leaveType"))
                .fillFromDate(testData.getJsonData("fromDate"))
                .fillToDate(testData.getJsonData("toDate"))
                .clickAssign()
                .verifySuccessMessage();
    }

    @Description("Verify Admin cannot assign leave with From Date after To Date")
    @Test(priority = 2)
    public void assignLeaveInvalidDateRangeTC() {
        new HomePage(driver).navigateToLeave()
                .clickAssignLeave()
                .enterEmployeeName(testData.getJsonData("invalidDateRange.employeeName"))
                .selectLeaveType(testData.getJsonData("invalidDateRange.leaveType"))
                .fillFromDate(testData.getJsonData("invalidDateRange.fromDate"))
                .fillToDate(testData.getJsonData("invalidDateRange.toDate"))
                .clickAssign()
                .verifyInvalidDateRangeError();
    }

    @Description("Verify Admin cannot assign leave without filling required fields")
    @Test(priority = 3)
    public void assignLeaveMissingFieldsTC() {
        new HomePage(driver).navigateToLeave()
                .clickAssignLeave()
                // Directly click assign to trigger required field validations
                .clickAssign()
                .verifyRequiredFieldError();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}