package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.OrangeLoginPage;
import com.OrangeHRM.tests.BaseTest;
import com.OrangeHRM.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Authentication")
@Story("User Login")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mina")
@UITest
public class OrangeLoginTest extends BaseTest {

    @Description("Verify user can login with valid credentials")
    @Test(priority = 1)
    public void validLoginTC() {
        new OrangeLoginPage(driver)
                .navigate()
                .enterUsername(testData.getJsonData("validUser.username"))
                .enterPassword(testData.getJsonData("validUser.password"))
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify user cannot login with invalid credentials")
    @Test(priority = 2)
    public void invalidLoginTC() {
        new OrangeLoginPage(driver)
                .navigate()
                .enterUsername(testData.getJsonData("invalidUser.username"))
                .enterPassword(testData.getJsonData("invalidUser.password"))
                .clickLoginButton()
                .verifyInvalidCredentialsError();
    }

    @Description("Verify user cannot login with empty username")
    @Test(priority = 3)
    public void emptyUsernameLoginTC() {
        new OrangeLoginPage(driver)
                .navigate()
                .enterUsername(testData.getJsonData("emptyUsername.username"))
                .enterPassword(testData.getJsonData("emptyUsername.password"))
                .clickLoginButton()
                .verifyRequiredFieldError();
    }

    @Description("Verify user cannot login with empty password")
    @Test(priority = 4)
    public void emptyPasswordLoginTC() {
        new OrangeLoginPage(driver)
                .navigate()
                .enterUsername(testData.getJsonData("emptyPassword.username"))
                .enterPassword(testData.getJsonData("emptyPassword.password"))
                .clickLoginButton()
                .verifyRequiredFieldError();
    }

    @Description("Verify user cannot login with both fields empty")
    @Test(priority = 5)
    public void bothEmptyLoginTC() {
        new OrangeLoginPage(driver)
                .navigate()
                .enterUsername(testData.getJsonData("bothEmpty.username"))
                .enterPassword(testData.getJsonData("bothEmpty.password"))
                .clickLoginButton()
                .verifyRequiredFieldError();
    }

    @Description("Verify user cannot login with SQL injection payload")
    @Test(priority = 6)
    public void sqlInjectionLoginTC() {
        new OrangeLoginPage(driver)
                .navigate()
                .enterUsername(testData.getJsonData("sqlInjection.username"))
                .enterPassword(testData.getJsonData("sqlInjection.password"))
                .clickLoginButton()
                .verifyInvalidCredentialsError();
    }

    @Description("Verify user cannot login with extremely long password")
    @Test(priority = 7)
    public void longPasswordLoginTC() {
        new OrangeLoginPage(driver)
                .navigate()
                .enterUsername(testData.getJsonData("longPassword.username"))
                .enterPassword(testData.getJsonData("longPassword.password"))
                .clickLoginButton()
                .verifyInvalidCredentialsError();
    }

    // Configurations
    @BeforeClass
    protected void preCondition() {
        // You will need to create 'orange-login-data.json' in your test resources
        testData = new JsonReader("orange-login-data");
    }

    @BeforeMethod
    public void setUp() {
        driver = new GUIDriver();
        // Removed extension tab closing if not needed for OrangeHRM

    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}