package org.example.elements;

import org.example.helpers.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

public abstract class BaseElement {
    protected final By locator;
    protected final String name;

    public BaseElement(String locator, String name) {
        this.locator = By.xpath(locator);
        this.name = name;
    }

    public void waitForDisplayed() {
        WaitHelper.untilVisibilityOfElement(locator);
    }

    public boolean isPresent() {
        try {
            WaitHelper.untilPresenceOfElement(locator);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void click() {
        WaitHelper.untilElementToBeClickable(locator).click();
    }
}
