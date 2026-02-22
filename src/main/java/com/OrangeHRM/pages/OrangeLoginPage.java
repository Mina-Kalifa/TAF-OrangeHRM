package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import com.OrangeHRM.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class OrangeLoginPage {
    private final GUIDriver driver;
    // OrangeHRM usually redirects to /web/index.php/auth/login, but base URL handles it
    private final String loginEndpoint = "/web/index.php/auth/login";

    public OrangeLoginPage(GUIDriver driver) {
        this.driver = driver;
    }

    // --- Locators for OrangeHRM using smart locators ---
    private final SmartLocator usernameField = new SmartLocator("Username Input", By.name("username"))
            .addBackup(By.xpath("//input[@name='username']"));
    private final SmartLocator passwordField = new SmartLocator("Password Input", By.name("password"))
            .addBackup(By.xpath("//input[@name='password']"));
    private final SmartLocator loginButton = new SmartLocator("Login Button", By.xpath("//button[@type='submit']"))
            .addBackup(By.cssSelector("button.oxd-button--main"));
    private final SmartLocator dashboardHeader = new SmartLocator("Dashboard Header", By.xpath("//h6[text()='Dashboard']"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-topbar-header-title') and contains(., 'Dashboard')]"));
    private final SmartLocator invalidCredentialError = new SmartLocator("Invalid Credentials Error", By.xpath("//p[contains(@class, 'oxd-alert-content-text') and contains(., 'Invalid credentials')]"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-alert-content') and contains(., 'Invalid credentials')]//p"));
    private final SmartLocator requiredError = new SmartLocator("Required Field Error", By.xpath("//span[contains(@class, 'oxd-input-field-error-message') and contains(., 'Required')]"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-input-field-error-message') and contains(., 'Required')]//span"));

    // --- Actions ---
    @Step("Navigate to OrangeHRM Login Page")
    public OrangeLoginPage navigate() {
        // Ensure your properties file has the new OrangeHRM URL
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb"));
        return this;
    }

    @Step("Enter username {username}")
    public OrangeLoginPage enterUsername(String username) {
        driver.element().type(usernameField, username);
        return this;
    }

    @Step("Enter password {password}")
    public OrangeLoginPage enterPassword(String password) {
        driver.element().type(passwordField, password);
        return this;
    }

    @Step("Click login button")
    public OrangeLoginPage clickLoginButton() {
        driver.element().click(loginButton);
        return this;
    }

    // --- Validations ---
    @Step("Verify Login Successful (Dashboard visible)")
    public OrangeLoginPage verifyLoginSuccess() {
        driver.verification().isElementVisible(dashboardHeader.getPrimary());
        return this;
    }

    @Step("Verify 'Invalid Credentials' error message is displayed")
    public OrangeLoginPage verifyInvalidCredentialsError() {
        driver.verification().isElementVisible(invalidCredentialError.getPrimary());
        String actualText = driver.element().getText(invalidCredentialError);
        driver.verification().Equals(actualText, "Invalid credentials", "Error message mismatch");
        return this;
    }

    @Step("Verify 'Required' error message is displayed for empty fields")
    public OrangeLoginPage verifyRequiredFieldError() {
        driver.verification().isElementVisible(requiredError.getPrimary());
         String actualText = driver.element().getText(requiredError);
        driver.verification().Equals(actualText, "Required", "Error message mismatch");
        return this;
    }
}