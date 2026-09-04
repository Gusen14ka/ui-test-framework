package org.example.elements;

import org.example.helpers.JsHelper;
import org.example.helpers.WaitHelper;
import org.example.logger.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public interface Typeable {
    By getLocator();

    String getName();

    default void sendKeys(CharSequence... keys) {
        Log.write(getName(), "Sending keys");
        WebElement element = WaitHelper.untilPresenceOfElement(getLocator());
        JsHelper.scrollToElement(element);
        WaitHelper.untilElementToBeClickable(getLocator()).sendKeys(keys);
    }

    default void clear() {
        Log.write(getName(), "Clearing element");
        WebElement element = WaitHelper.untilPresenceOfElement(getLocator());
        JsHelper.scrollToElement(element);
        WaitHelper.untilElementToBeClickable(getLocator()).clear();
    }
}
