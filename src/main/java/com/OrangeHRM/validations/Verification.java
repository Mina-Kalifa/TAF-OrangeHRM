package com.OrangeHRM.validations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

// Hard Assertion
public class Verification extends BaseAssertion{
    public Verification() {
        super();
    }
    public Verification(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    @Override
    protected void assertEquals(String actual, String expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    public void isFieldEmpty(By locator, String fieldName) {
        String value = driver.findElement(locator).getAttribute("value");
        assertTrue(value.isEmpty(), "Expected " + fieldName + " to be empty, but it was not.");
    }
}
