package org.example.elements;

import org.example.logger.Log;

public class ProgressBar extends BaseElement implements Readable<Integer>, HasText {

    public ProgressBar(String locator, String name) {
        super(locator, name);
    }

    @Override
    public Integer getValue() {
        Log.write(name, "Getting value");
        return Integer.parseInt(getVisibleElement().getAttribute("aria-valuenow"));
    }

    @Override
    public String getText() {
        Log.write(name, "Getting text");
        return getVisibleElement().getText();
    }
}
