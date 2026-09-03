package org.example.elements;

import org.example.driver.DriverManager;
import org.example.helpers.JsHelper;
import org.example.helpers.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;

import java.util.List;

public abstract class BaseElement {
    protected final By locator;
    protected final String name;

    public BaseElement(String locator, String name) {
        this.locator = By.xpath(locator);
        this.name = name;
    }

    public boolean isPresent() {
        try {
            WaitHelper.untilPresenceOfElement(locator);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isVisible() {
        List<WebElement> elements = DriverManager.getDriver().findElements(locator);
        return !elements.isEmpty() && elements.getFirst().isDisplayed();
    }

    public void click() {
        WebElement element = WaitHelper.untilPresenceOfElement(locator);
        JsHelper.scrollToElement(element);
        WaitHelper.untilElementToBeClickable(locator).click();
    }

    protected  WebElement getVisibleElement() {
        return WaitHelper.untilVisibilityOfElement(locator);
    }
}
