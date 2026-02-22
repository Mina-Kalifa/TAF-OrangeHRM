package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.HomePage;
import com.OrangeHRM.pages.OrangeLoginPage;
import com.OrangeHRM.tests.BaseTest;
import com.OrangeHRM.utils.TimeManager;
import com.OrangeHRM.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("PIM Module")
@Story("Employee Management")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mina")
@UITest
public class PIMTest extends BaseTest {

    private String uniqueId;

    @BeforeClass
    public void loadData() {
        testData = new JsonReader("orange-pim-data");
    }

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();

        // Generate a unique 5-digit employee ID using timestamp
        // Take last 5 digits to ensure it fits in the employee ID field
        String timestamp = TimeManager.getSimpleTimestamp();
        uniqueId = timestamp.substring(timestamp.length() - 5);

        // Login as Admin
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify Admin can add a new Employee")
    @Test(priority = 1)
    public void addNewEmployeeTC() {
        new HomePage(driver).navigateToPIM()
                .clickAddButton()
                .enterEmployeeName(testData.getJsonData("firstName"), testData.getJsonData("lastName"))
                .enterEmployeeId(uniqueId)
                .clickSave()
                .verifySuccessMessage()
                .verifyProfilePageLoaded();
    }

    @Description("Verify Admin can search for an existing Employee by ID")
    @Test(priority = 2)
    public void searchEmployeeByIdTC() {
        // Pre-requisite: Create an employee to search for
        new HomePage(driver).navigateToPIM()
                .clickAddButton()
                .enterEmployeeName("Search", "Me")
                .enterEmployeeId(uniqueId)
                .clickSave()
                .verifySuccessMessage();

        new HomePage(driver).navigateToPIM()
                .searchEmployeeById(uniqueId)
                .verifyEmployeeInTable(uniqueId);
    }

    @Description("Verify Admin can delete an Employee")
    @Test(priority = 3)
    public void deleteEmployeeTC() {
        // Pre-requisite: Create an employee to delete
        // Generate a different unique ID by adding 1 to the current uniqueId
        String idToDelete = String.format("%05d", (Integer.parseInt(uniqueId) + 1) % 100000);

        new HomePage(driver).navigateToPIM()
                .clickAddButton()
                .enterEmployeeName("Delete", "Me")
                .enterEmployeeId(idToDelete)
                .clickSave();

        new HomePage(driver).navigateToPIM()
                .searchEmployeeById(idToDelete)
                .deleteFirstEmployee()
                .verifySuccessMessage();
    }

    @Description("Verify Admin cannot add Employee without First Name")
    @Test(priority = 4)
    public void addEmployeeMissingFirstNameTC() {
        new HomePage(driver).navigateToPIM()
                .clickAddButton()
                .enterEmployeeName(testData.getJsonData("missingFirstName"), testData.getJsonData("lastName"))
                .clickSave()
                .verifyRequiredFieldError();
    }

    @Description("Verify Admin cannot add Employee without Last Name")
    @Test(priority = 5)
    public void addEmployeeMissingLastNameTC() {
        new HomePage(driver).navigateToPIM()
                .clickAddButton()
                .enterEmployeeName(testData.getJsonData("firstName"), testData.getJsonData("missingLastName"))
                .clickSave()
                .verifyRequiredFieldError();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}