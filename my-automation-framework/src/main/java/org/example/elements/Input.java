package org.example.elements;

import org.example.logger.Log;

public class Input extends BaseElement implements Typeable, HasValue<String> {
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
        clear();
        sendKeys(value);
    }
}
