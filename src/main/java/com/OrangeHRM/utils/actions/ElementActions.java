package com.OrangeHRM.utils.actions;

import com.OrangeHRM.utils.SmartLocator;
import com.OrangeHRM.utils.WaitManager;
import com.OrangeHRM.utils.logs.LogsManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;

public class ElementActions {
    private final WebDriver driver;
    private WaitManager waitManager;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    // --- SELF HEALING LOGIC ---
    private WebElement findSmartElement(WebDriver d, SmartLocator locator) {
        // 1. Try Primary
        try {
            return d.findElement(locator.getPrimary());
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            LogsManager.info("⚠️ Primary locator failed for [" + locator.getName() + "]. Attempting Self-Healing...");

            // 2. Iterate Backups
            for (By backup : locator.getBackups()) {
                try {
                    WebElement element = d.findElement(backup);
                    LogsManager.info("✅ HEALED: Found element using backup: " + backup);

                    // Update primary in memory so next time it's fast
                    locator.setPrimary(backup);
                    return element;
                } catch (Exception ex) {
                    // Backup failed, try next
                }
            }
            // 3. If all fail, throw exception
            LogsManager.error("❌ Self-Healing failed. Element not found: " + locator.getName());
            throw e;
        }
    }

    //Clicking
    public ElementActions click(SmartLocator locator) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = findSmartElement(d, locator); // Use Smart Find

                Point initialLocation = element.getLocation();
                Point finalLocation = element.getLocation();
                if (!initialLocation.equals(finalLocation)) return false;

                element.click();
                LogsManager.info("Clicked on element: " + locator.getName());
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to click: " + locator.getName(), e.getMessage());
                return false;
            }
        });
        return this;
    }

    //Typing
    public ElementActions type(SmartLocator locator, String text) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = findSmartElement(d, locator); // Use Smart Find
                Point initialLocation = element.getLocation();
                Point finalLocation = element.getLocation();
                if (!initialLocation.equals(finalLocation)) return false;

                element.clear();
                element.sendKeys(text);
                LogsManager.info("Typed '" + text + "' into element: " + locator.getName());
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to type into: " + locator.getName(), e.getMessage());
                return false;
            }
        });
        return this;
    }
    //hovering
    public ElementActions hover(SmartLocator locator) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = findSmartElement(d, locator); // Use Smart Find
                Point initialLocation = element.getLocation();
                Point finalLocation = element.getLocation();
                if (!initialLocation.equals(finalLocation)) return false;

                new Actions(driver).moveToElement(element).perform();
                LogsManager.info("Hovered over element: " + locator.getName());
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to hover: " + locator.getName(), e.getMessage());
                return false;
            }
        });
        return this;
    }

    //Getting text
    public String getText(SmartLocator locator) {
        return waitManager.fluentWait().until(d -> {
            try {
                WebElement element = findSmartElement(d, locator); // Use Smart Find

                Point initialLocation = element.getLocation();
                Point finalLocation = element.getLocation();
                if (!initialLocation.equals(finalLocation)) return null;

                String text = element.getText();
                LogsManager.info("Got text '" + text + "' from element: " + locator.getName());
                return text;
            } catch (Exception e) {
                LogsManager.error("Failed to get text from: " + locator.getName(), e.getMessage());
                return null;
            }
        });
    }

    //upload file
    public ElementActions uploadFile(SmartLocator locator, String filePath) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = findSmartElement(d, locator); // Use Smart Find

                Point initialLocation = element.getLocation();
                Point finalLocation = element.getLocation();
                if (!initialLocation.equals(finalLocation)) return false;

                File file = new File(filePath);
                if (!file.exists()) {
                    LogsManager.error("File not found: " + filePath);
                    return false;
                }
                element.sendKeys(file.getAbsolutePath());
                LogsManager.info("Uploaded file '" + filePath + "' to element: " + locator.getName());
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to upload file to: " + locator.getName(), e.getMessage());
                return false;
            }
        });
        return this;
    }


    //select from dropdown
    public ElementActions selectByVisibleText(SmartLocator locator, String visibleText) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = findSmartElement(d, locator); // Use Smart Find


                Point initialLocation = element.getLocation();
                Point finalLocation = element.getLocation();
                if (!initialLocation.equals(finalLocation)) return false;

                Select dropdown = new Select(element);
                dropdown.selectByVisibleText(visibleText);
                LogsManager.info("Selected '" + visibleText + "' from dropdown: " + locator.getName());
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to select from dropdown: " + locator.getName(), e.getMessage());
                return false;
            }
        });
        return this;
    }

    // Clear field with enhanced logic for stubborn inputs
    public ElementActions clearField(SmartLocator locator) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = findSmartElement(d, locator); // Use Smart Find

                Point initialLocation = element.getLocation();
                Point finalLocation = element.getLocation();
                if (!initialLocation.equals(finalLocation)) return false;

                element.clear();
                // Additional clearing for stubborn fields
                if (!element.getAttribute("value").isEmpty()) {
                    element.sendKeys(Keys.CONTROL + "a");
                    element.sendKeys(Keys.DELETE);
                }
                LogsManager.info("Cleared field: " + locator.getName());
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to clear field: " + locator.getName(), e.getMessage());
                return false;
            }
        });
        return this;
    }

    // Get attribute value
    public String getAttribute(SmartLocator locator, String attribute) {
        return waitManager.fluentWait().until(d -> {
            try {
                WebElement element = findSmartElement(d, locator); // Use Smart Find

                Point initialLocation = element.getLocation();
                Point finalLocation = element.getLocation();
                if (!initialLocation.equals(finalLocation)) return null;

                String attrValue = element.getAttribute(attribute);
                LogsManager.info("Got attribute '" + attribute + "' with value '" + attrValue + "' from element: " + locator.getName());
                return attrValue;
            } catch (Exception e) {
                LogsManager.error("Failed to get attribute from: " + locator.getName(), e.getMessage());
                return null;
            }
        });
    }

    public void click(By locator) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                element.click();
                LogsManager.info("Clicked on element: " + locator);
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to click: " + locator, e.getMessage());
                return false;
            }
        });
    }
}
