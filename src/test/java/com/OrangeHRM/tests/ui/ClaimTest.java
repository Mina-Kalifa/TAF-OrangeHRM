package com.OrangeHRM.tests.ui;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.UITest;
import com.OrangeHRM.pages.ClaimPage;
import com.OrangeHRM.pages.HomePage;
import com.OrangeHRM.pages.OrangeLoginPage;
import com.OrangeHRM.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Claim Module")
@Story("Submit Expense Claim")
@Severity(SeverityLevel.NORMAL)
@Owner("Mina")
@UITest
public class ClaimTest extends BaseTest {

    @BeforeMethod
    public void setupAndLogin() {
        driver = new GUIDriver();
        new OrangeLoginPage(driver).navigate()
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickLoginButton()
                .verifyLoginSuccess();
    }

    @Description("Verify Admin can initiate an expense claim")
    @Test
    public void submitExpenseClaimTC() {
        new HomePage(driver).navigateToClaim()
                .clickSubmitClaim()
                .selectEventAndCurrency()
                .enterRemarks("Test Travel Expenses")
                .clickCreateButton()
                .verifySuccessMessage();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
