package org.example.helpers;

import org.example.driver.DriverManager;
import org.example.logger.Log;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;

public final class AlertHelper {
    private static final String LOG_NAME = "Alert Helper";

    private AlertHelper() {
    }

    public static boolean isAlertPresent() {
        Log.write(LOG_NAME, "Checking if alert present");
        try {
            DriverManager.getDriver().switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    public static void clickAcceptAlertButton() {
        Log.write(LOG_NAME, "Clicking on accept in alert dialog");
        Alert alert = DriverManager.getDriver().switchTo().alert();
        alert.accept();
    }

    public static void enterTextToAlert(String text) {
        Log.write(LOG_NAME, "Entering text to the alert dialog");
        Alert alert = DriverManager.getDriver().switchTo().alert();
        alert.sendKeys(text);
    }

    public static String getAlertText() {
        Log.write(LOG_NAME, "Getting text from alert dialog");
        Alert alert = DriverManager.getDriver().switchTo().alert();
        return alert.getText();
    }
}
