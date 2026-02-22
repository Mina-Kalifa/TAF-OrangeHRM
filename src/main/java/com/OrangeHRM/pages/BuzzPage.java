package com.OrangeHRM.pages;

import com.OrangeHRM.drivers.GUIDriver;
import com.OrangeHRM.utils.SmartLocator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class BuzzPage {
    private final GUIDriver driver;

    public BuzzPage(GUIDriver driver) {
        this.driver = driver;
    }

    private final SmartLocator postInput = new SmartLocator("Post Input Textarea",
            By.xpath("//textarea[contains(@class, 'oxd-buzz-post-input')]"))
            .addBackup(By.tagName("textarea"));
    private final SmartLocator postButton = new SmartLocator("Post Button",
            By.xpath("//button[@type='submit' and contains(., 'Post')]"))
            .addBackup(By.xpath("//div[@class='oxd-buzz-post-slot']//button[contains(@class, 'oxd-button--main')]"));
    private final SmartLocator successMessage = new SmartLocator("Success Toast Message",
            By.cssSelector(".oxd-toast-container .oxd-toast--success"))
            .addBackup(By.xpath("//div[contains(@class, 'oxd-toast--success')]"));

    @Step("Enter Post Text: {text}")
    public BuzzPage enterPostText(String text) {
        driver.element().type(postInput, text);
        return this;
    }

    @Step("Click Post Button")
    public BuzzPage clickPostButton() {
        driver.element().click(postButton);
        return this;
    }

    @Step("Verify Post Success Message")
    public BuzzPage verifySuccessMessage() {
        driver.verification().isElementVisible(successMessage.getPrimary());
        return this;
    }
}
