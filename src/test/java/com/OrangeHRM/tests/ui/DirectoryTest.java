package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.DirectoryPage;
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
@Feature("Directory Module")
@Story("Search Employee Directory")
@Severity(SeverityLevel.NORMAL)
@Owner("Mina")
@UITest
public class DirectoryTest extends BaseTest {

    @BeforeClass
    public void loadData() {
        testData = new JsonReader("orange-directory-data");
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

    @Description("Verify Admin can search for existing employee in Directory")
    @Test(priority = 1)
    public void searchValidEmployeeTC() {
        new HomePage(driver).navigateToDirectory()
                .searchEmployee(testData.getJsonData("validEmployeeName"))
                .verifyEmployeeCardVisible();
    }

    @Description("Verify Admin sees 'No Records Found' for invalid employee search")
    @Test(priority = 2)
    public void searchInvalidEmployeeTC() {
        new HomePage(driver).navigateToDirectory()
                .searchEmployee(testData.getJsonData("invalidEmployeeName"))
                .verifyNoRecordsMessage();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
