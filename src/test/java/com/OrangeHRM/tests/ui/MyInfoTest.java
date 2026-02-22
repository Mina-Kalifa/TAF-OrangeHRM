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
@Feature("My Info Module")
@Story("Personal Details")
@Severity(SeverityLevel.NORMAL)
@Owner("Mina")
@UITest
public class MyInfoTest extends BaseTest {

    @BeforeClass
    public void loadData() {
        testData = new JsonReader("orange-myinfo-data");
    }

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();

        // Login is required to access My Info
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify user can update their nickname in My Info")
    @Test
    public void updateNicknameTC() {
        // Generate a unique nickname to verify the update actually happened
        String dynamicNickname = testData.getJsonData("newNickname") + "_" + TimeManager.getSimpleTimestamp();

        new HomePage(driver).navigateToMyInfo()
                .updateNickname(dynamicNickname)
                .clickSave()
                .verifySuccessMessage()
                .verifyNickname(dynamicNickname);
    }

    @Description("Verify user cannot clear First Name in My Info")
    @Test(priority = 2)
    public void clearFirstNameTC() {
        new HomePage(driver).navigateToMyInfo()
                .clearFirstName()
                .clickSave()
                .verifyRequiredFieldError();
    }

    @Description("Verify user cannot clear Last Name in My Info")
    @Test(priority = 3)
    public void clearLastNameTC() {
        new HomePage(driver).navigateToMyInfo()
                .clearLastName()
                .clickSave()
                .verifyRequiredFieldError();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}