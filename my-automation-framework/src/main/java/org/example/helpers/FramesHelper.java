package org.example.helpers;

import org.example.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public final class FramesHelper {
    public static void switchToFrame(By frame){
        WebElement element = DriverManager.getDriver().findElement(frame);
        DriverManager.getDriver().switchTo().frame(element);
    }

    public static String getTextFromElementFromFrame(By frameLocator, By elementLocator){
        switchToFrame(frameLocator);
        String result = DriverManager.getDriver().findElement(elementLocator).getText();
        switchDefaultContent();
        return result;
    }

    public static void switchDefaultContent() {
        DriverManager.getDriver().switchTo().defaultContent();
    }
}
