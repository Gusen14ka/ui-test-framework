package org.example.helpers;

import org.example.driver.DriverManager;
import org.example.logger.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public final class FramesHelper {
    private static final String LOG_NAME = "Frames Helper";

    private FramesHelper() {
    }

    public static void switchToFrame(By frame) {
        Log.write(LOG_NAME, "Switching to other frame");
        WebElement element = DriverManager.getDriver().findElement(frame);
        DriverManager.getDriver().switchTo().frame(element);
    }

    public static String getTextFromElementFromFrame(By frameLocator, By elementLocator) {
        Log.write(LOG_NAME, "Get text from element in frame");
        switchToFrame(frameLocator);
        String result = WaitHelper.untilVisibilityOfElement(elementLocator).getText();
        switchDefaultContent();
        return result;
    }

    public static void switchDefaultContent() {
        Log.write(LOG_NAME, "Switching to default content");
        DriverManager.getDriver().switchTo().defaultContent();
    }
}