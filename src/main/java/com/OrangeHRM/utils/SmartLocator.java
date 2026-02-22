package com.OrangeHRM.utils;

import org.openqa.selenium.By;
import java.util.ArrayList;
import java.util.List;

public class SmartLocator {
    private String name;
    private By primary;
    private List<By> backups;

    public SmartLocator(String name, By primary) {
        this.name = name;
        this.primary = primary;
        this.backups = new ArrayList<>();
    }

    public SmartLocator addBackup(By backup) {
        this.backups.add(backup);
        return this; // Return this for chaining
    }

    public By getPrimary() {
        return primary;
    }

    public void setPrimary(By newPrimary) {
        this.primary = newPrimary;
    }

    public List<By> getBackups() {
        return backups;
    }

    public String getName() {
        return name;
    }
}