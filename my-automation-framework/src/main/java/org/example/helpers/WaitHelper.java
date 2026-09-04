package org.example.helpers;

import org.example.config.ConfigManager;
import org.example.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class WaitHelper {
    private static WebDriverWait getWait() {
        return new WebDriverWait(DriverManager.getDriver(),
                Duration.ofSeconds(
                        ConfigManager.getInstance().getTimeout()));
    }

    public static WebElement untilElementToBeClickable(By locator) {
        return getWait().until(ExpectedConditions
                .elementToBeClickable(locator));
    }

    public static WebElement untilPresenceOfElement(By locator) {
        return getWait().until(ExpectedConditions
                .presenceOfElementLocated(locator));
    }

    public static WebElement untilVisibilityOfElement(By locator) {
        return getWait().until(ExpectedConditions
                .visibilityOfElementLocated(locator));
    }

    public static void waitForAlert() {
        getWait().until(ExpectedConditions.alertIsPresent());
    }

    public static void waitForInvisibilityOfElement(By locator) {
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static <T> T until(ExpectedCondition<T> condition) {
        return getWait().until(condition);
    }
}
