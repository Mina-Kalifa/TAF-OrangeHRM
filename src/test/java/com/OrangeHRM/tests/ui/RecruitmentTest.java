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
@Feature("Recruitment")
@Story("Candidate Management")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mina")
@UITest
public class RecruitmentTest extends BaseTest {

        @BeforeClass
        public void loadData() {
                testData = new JsonReader("orange-recruitment-data");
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

        @Description("Verify Admin can add a new Candidate")
        @Test
        public void addCandidateTC() {
                String uniqueEmail = "test" + TimeManager.getSimpleTimestamp() + "@example.com";

                new HomePage(driver).navigateToRecruitment() // You need to add this method to HomePage
                                .clickAdd()
                                .enterCandidateDetails(
                                                testData.getJsonData("firstName"),
                                                testData.getJsonData("lastName"),
                                                uniqueEmail)
                                .selectVacancy(testData.getJsonData("vacancy"))
                                .clickSave()
                                .verifySuccessMessage()
                                .verifyApplicationInitiated();
        }

        @Description("Verify Admin cannot add Candidate without First Name")
        @Test(priority = 2)
        public void addCandidateMissingFirstNameTC() {
                new HomePage(driver).navigateToRecruitment()
                                .clickAdd()
                                .enterCandidateDetails(
                                                testData.getJsonData("missingFirstName"),
                                                testData.getJsonData("lastName"),
                                                "test@example.com")
                                .clickSave()
                                .verifyRequiredFieldError();
        }

        @Description("Verify Admin cannot add Candidate without Last Name")
        @Test(priority = 3)
        public void addCandidateMissingLastNameTC() {
                new HomePage(driver).navigateToRecruitment()
                                .clickAdd()
                                .enterCandidateDetails(
                                                testData.getJsonData("firstName"),
                                                testData.getJsonData("missingLastName"),
                                                "test@example.com")
                                .clickSave()
                                .verifyRequiredFieldError();
        }

        @Description("Verify Admin cannot add Candidate with Invalid Email")
        @Test(priority = 4)
        public void addCandidateInvalidEmailTC() {
                new HomePage(driver).navigateToRecruitment()
                                .clickAdd()
                                .enterCandidateDetails(
                                                testData.getJsonData("firstName"),
                                                testData.getJsonData("lastName"),
                                                testData.getJsonData("invalidEmail"))
                                .clickSave()
                                .verifyInvalidEmailError();
        }

        @AfterMethod
        public void tearDown() {
                driver.quitDriver();
        }
}