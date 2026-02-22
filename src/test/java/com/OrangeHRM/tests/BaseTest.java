package com.OrangeHRM.tests;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.drivers.WebDriverProvider;
import com.OrangeHRM.utils.dataReader.JsonReader;
import org.openqa.selenium.WebDriver;

public class BaseTest implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;





    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}
