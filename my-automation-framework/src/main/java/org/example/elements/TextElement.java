package org.example.elements;

import org.example.helpers.WaitHelper;
import org.example.logger.Log;

public class TextElement extends BaseElement implements HasText {
    public TextElement(String locator, String name) {
        super(locator, name);
    }

    @Override
    public String getText() {
        Log.write(name, "Get text");
        return WaitHelper.untilPresenceOfElement(locator).getText();
    }
}
