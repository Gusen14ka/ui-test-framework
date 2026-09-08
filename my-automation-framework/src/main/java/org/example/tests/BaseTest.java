package org.example.tests;

import org.example.config.ConfigManager;
import org.example.driver.DriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    @BeforeMethod
    void beforeMethod() {
        DriverManager.getDriver()
                .get(ConfigManager.getInstance().getCommonConfigSchema().baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    void afterMethod() {
        DriverManager.quit();
    }
}
