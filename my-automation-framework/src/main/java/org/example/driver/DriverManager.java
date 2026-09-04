package org.example.driver;

import lombok.Getter;
import org.openqa.selenium.WebDriver;

@Getter
public class DriverManager {

    private static WebDriver driver;

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            driver = DriverFactory.create();
        }
        return driver;
    }

    public static void quite() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
