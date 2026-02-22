package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.AdminPage;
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
@Feature("Admin Module")
@Story("User Management")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mina")
@UITest
public class AdminTest extends BaseTest {

    String uniqueSuffix;

    @BeforeClass
    public void loadData() {
        testData = new JsonReader("orange-admin-data");
    }

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();
        uniqueSuffix = TimeManager.getSimpleTimestamp(); // Ensure unique usernames

        // Pre-condition: Login as Admin
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify Admin can create a new System User")
    @Test(priority = 1)
    public void createNewAdminUserTC() {
        String newUsername = testData.getJsonData("newUser.username") + uniqueSuffix;

        new HomePage(driver).navigateToAdmin()
                .clickAddButton()
                .selectUserRole("Admin")
                .selectStatus("Enabled")
                .enterEmployeeName(testData.getJsonData("newUser.employeeName")) // Must be a valid existing employee
                .enterUsername(newUsername)
                .enterPassword(testData.getJsonData("newUser.password"))
                .clickSave()
                .verifySuccessMessage();
    }

    @Description("Verify Admin can search for an existing User")
    @Test(priority = 2)
    public void searchUserTC() {
        // We will search for the default 'Admin' user to ensure stability
        new HomePage(driver).navigateToAdmin()
                .searchUser("Admin")
                .verifyUserInTable("Admin");
    }

    @Description("Verify Admin can delete a User")
    @Test(priority = 3)
    public void deleteUserTC() {
        // Create a user first to delete, ensuring isolation
        String userToDelete = "DeleteMe" + uniqueSuffix;

        new HomePage(driver).navigateToAdmin()
                .clickAddButton()
                .selectUserRole("ESS")
                .selectStatus("Enabled")
                .enterEmployeeName(testData.getJsonData("newUser.employeeName"))
                .enterUsername(userToDelete)
                .enterPassword("password123")
                .clickSave()
                .verifySuccessMessage();

        new AdminPage(driver)
                .searchUser(userToDelete)
                .verifyUserInTable(userToDelete)
                .deleteFirstUser()
                .verifySuccessMessage();
    }

    @Description("Verify Admin cannot create User with mismatched passwords")
    @Test(priority = 4)
    public void createAdminMismatchedPasswordsTC() {
        String newUsername = testData.getJsonData("passwordMismatch.username") + uniqueSuffix;

        new HomePage(driver).navigateToAdmin()
                .clickAddButton()
                .selectUserRole("Admin")
                .selectStatus("Enabled")
                .enterEmployeeName(testData.getJsonData("passwordMismatch.employeeName"))
                .enterUsername(newUsername)
                .enterPassword(
                        testData.getJsonData("passwordMismatch.password"),
                        testData.getJsonData("passwordMismatch.confirmPassword"))
                .verifyPasswordMismatchError();
    }

    @Description("Verify Admin cannot create User without required fields")
    @Test(priority = 5)
    public void createAdminMissingFieldsTC() {
        new HomePage(driver).navigateToAdmin()
                .clickAddButton()
                // Saving immediately to trigger required field errors
                .clickSave()
                .verifyRequiredFieldError();
    }

    @Description("Verify Admin cannot create User with short password")
    @Test(priority = 6)
    public void createAdminShortPasswordTC() {
        String newUsername = testData.getJsonData("invalidPassword.username") + uniqueSuffix;

        new HomePage(driver).navigateToAdmin()
                .clickAddButton()
                .selectUserRole("Admin")
                .selectStatus("Enabled")
                .enterEmployeeName(testData.getJsonData("invalidPassword.employeeName"))
                .enterUsername(newUsername)
                .enterPassword(testData.getJsonData("invalidPassword.password"))
                .verifyInvalidPasswordError();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}