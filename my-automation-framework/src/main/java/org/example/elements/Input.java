package org.example.elements;

import org.example.logger.Log;

public class Input extends BaseElement {
    public Input(String locator, String name) {
        super(locator, name);
    }

    public String getValue() {
        Log.write(name, "Get value");
        return getVisibleElement()
                .getDomProperty(AttributesAndDomProperties.VALUE.getName());
    }

    public void setValue(String value) {
        clear();
        sendKeys(value);
    }
}
