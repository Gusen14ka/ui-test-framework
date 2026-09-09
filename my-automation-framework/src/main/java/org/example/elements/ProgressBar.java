package org.example.elements;

import org.example.logger.Log;

public class ProgressBar extends BaseElement {

    public ProgressBar(String locator, String name) {
        super(locator, name);
    }

    public Integer getValue() {
        Log.write(name, "Getting value");
        return Integer.parseInt(getVisibleElement()
                .getAttribute(AttributesAndDomProperties
                        .ARIA_VALUENOW.getName()));
    }
}
