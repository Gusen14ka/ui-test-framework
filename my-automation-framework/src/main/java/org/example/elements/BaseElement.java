package org.example.elements;

import org.example.driver.DriverManager;
import org.example.helpers.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public abstract class BaseElement {
    protected final By locator;
    protected final String name;

    public BaseElement(String locator, String name) {
        this.locator = By.xpath(locator);
        this.name = name;
    }

    public void waitForDisplayed() {
        WaitHelper.getWait().until(ExpectedConditions
                .visibilityOfElementLocated(locator));
    }

    public boolean isPresent() {
        List<WebElement> elements = DriverManager.getDriver().findElements(locator);
        return !elements.isEmpty();
    }

    public void click() {
        WaitHelper.getWait().until(ExpectedConditions
                .elementToBeClickable(locator)).click();
    }
}
