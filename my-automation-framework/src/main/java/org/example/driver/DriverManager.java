package org.example.driver;

import lombok.Getter;
import org.openqa.selenium.WebDriver;

@Getter
public class DriverManager {
    private static DriverManager instance;

    private WebDriver driver;

    public static DriverManager getInstance() {
        if (instance == null) {
            instance = new DriverManager();
        }
        return instance;
    }

    public void quite() {
        if (instance != null) {
            instance.driver.quit();
            instance = null;
        }
    }
}
