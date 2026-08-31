package org.example.helpers;

import org.example.config.ConfigManager;
import org.example.driver.DriverManager;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class WaitHelper {
    public static WebDriverWait getWait() {
        return new WebDriverWait(DriverManager.getDriver(),
                Duration.ofSeconds(
                        ConfigManager.getInstance().getTimeout()));
    }
}
