package org.example.driver;

import org.example.browser.Browser;
import org.example.config.ConfigManager;
import org.openqa.selenium.WebDriver;

public class DriverFactory {
    public static WebDriver create() {
        var config = ConfigManager.getInstance();
        return Browser.valueOf(config.getCommonConfigSchema().browser()
                .toUpperCase()).createDriver(config);
    }
}
