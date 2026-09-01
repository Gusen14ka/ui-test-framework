package org.example.helpers;

import org.example.driver.DriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;

public final class AlertHelper {
    public static boolean isAlertPresent() {
        try {
            DriverManager.getDriver().switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    public static void clickAcceptAlertButton() {
        Alert alert = DriverManager.getDriver().switchTo().alert();
        alert.accept();
    }

    public static void enterTextToAlert(String text) {
        Alert alert = DriverManager.getDriver().switchTo().alert();
        alert.sendKeys(text);
    }

    public static String getAlertText() {
        Alert alert = DriverManager.getDriver().switchTo().alert();
        return alert.getText();
    }
}
