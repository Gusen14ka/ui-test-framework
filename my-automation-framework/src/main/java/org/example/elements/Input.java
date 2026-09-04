package org.example.elements;

import org.example.logger.Log;
import org.openqa.selenium.WebElement;

public class Input extends BaseElement implements HasValue {
    public Input(String locator, String name) {
        super(locator, name);
    }

    @Override
    public String getValue() {
        Log.write(name, "Get value");
        return getVisibleElement()
                .getDomProperty("value");
    }

    @Override
    public void setValue(String value) {
        Log.write(name, "Set value");
        WebElement element = getVisibleElement();
        element.clear();
        element.sendKeys(value);
    }
}
