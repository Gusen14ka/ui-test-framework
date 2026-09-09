package org.example.elements;

import lombok.Getter;
import org.example.driver.DriverManager;
import org.example.helpers.JsHelper;
import org.example.helpers.WaitHelper;
import org.example.logger.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;

import java.util.List;

@Getter
public abstract class BaseElement {
    protected final By locator;
    protected final String name;

    public BaseElement(String locator, String name) {
        this.locator = By.xpath(locator);
        this.name = name;
    }

    protected WebElement getVisibleElement() {
        return WaitHelper.untilVisibilityOfElement(locator);
    }

    protected void sendKeys(CharSequence... keys) {
        Log.write(getName(), "Sending keys");
        WebElement element = WaitHelper.untilPresenceOfElement(getLocator());
        JsHelper.scrollToElement(element);
        WaitHelper.untilElementToBeClickable(getLocator()).sendKeys(keys);
    }

    protected void clear() {
        Log.write(getName(), "Clearing element");
        WebElement element = WaitHelper.untilPresenceOfElement(getLocator());
        JsHelper.scrollToElement(element);
        WaitHelper.untilElementToBeClickable(getLocator()).clear();
    }

    public boolean isPresent() {
        Log.write(name, "Checking if present");
        try {
            WaitHelper.untilPresenceOfElement(locator);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isVisible() {
        Log.write(name, "Checking if element is visible");
        List<WebElement> elements = DriverManager.getDriver().findElements(locator);
        return !elements.isEmpty() && elements.getFirst().isDisplayed();
    }

    public void click() {
        Log.write(name, "Clicking on element");
        WebElement element = WaitHelper.untilPresenceOfElement(locator);
        JsHelper.scrollToElement(element);
        WaitHelper.untilElementToBeClickable(locator).click();
    }

    public String getText() {
        Log.write(name, "Getting text");
        return getVisibleElement().getText();
    }
}
