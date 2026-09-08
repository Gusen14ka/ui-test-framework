package org.example.helpers;

import org.example.config.ConfigManager;
import org.example.driver.DriverManager;
import org.example.logger.Log;
import org.example.logger.LogLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Supplier;

public final class WaitHelper {
    private static final String LOG_NAME = "Wait Helper";

    private WaitHelper() {
    }

    private static WebDriverWait getWait() {
        return new WebDriverWait(DriverManager.getDriver(),
                Duration.ofSeconds(
                        ConfigManager.getInstance().getCommonConfigSchema().timeout()));
    }

    public static WebElement untilElementToBeClickable(By locator) {
        Log.write(LogLevel.DEBUG, LOG_NAME, "Waiting for element to be clickable");
        return getWait().until(ExpectedConditions
                .elementToBeClickable(locator));
    }

    public static WebElement untilPresenceOfElement(By locator) {
        Log.write(LogLevel.DEBUG, LOG_NAME, "Waiting for presence of element");
        return getWait().until(ExpectedConditions
                .presenceOfElementLocated(locator));
    }

    public static WebElement untilVisibilityOfElement(By locator) {
        Log.write(LogLevel.DEBUG, LOG_NAME, "Waiting for visibility of element");
        return getWait().until(ExpectedConditions
                .visibilityOfElementLocated(locator));
    }

    public static void waitForAlert() {
        Log.write(LogLevel.DEBUG, LOG_NAME, "Waiting for the alert to appear");
        getWait().until(ExpectedConditions.alertIsPresent());
    }

    public static void waitForInvisibilityOfElement(By locator) {
        Log.write(LogLevel.DEBUG, LOG_NAME, "Waiting for invisibility of element");
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static <T> T until(ExpectedCondition<T> condition, String logMessage) {
        Log.write(LogLevel.DEBUG, LOG_NAME, "Waiting for %s".formatted(logMessage));
        return getWait().until(condition);
    }

    public static <T extends Comparable<? super T>> void untilValueReached(Supplier<T> currentValueSupplier,
                                                                           T targetValue) {
        long deadline = System.currentTimeMillis() + Duration.ofSeconds(ConfigManager.getInstance().getCommonConfigSchema().timeout()).toMillis();

        while (System.currentTimeMillis() < deadline) {
            if (currentValueSupplier.get().compareTo(targetValue) >= 0) {
                return;
            }
        }

        throw new TimeoutException("Progress bar has not reached the target value");
    }
}
