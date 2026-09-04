package org.example.driver;

import lombok.Getter;
import org.openqa.selenium.WebDriver;

@Getter
public class DriverManager {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            driver = DriverFactory.create();
        }
        return driver;
    }

    private DriverManager() {
    }

    public static void quite() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
