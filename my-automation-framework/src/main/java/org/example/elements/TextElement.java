package org.example.elements;

import org.example.helpers.WaitHelper;

public class TextElement extends BaseElement implements HasText {
    public TextElement(String locator, String name) {
        super(locator, name);
    }

    @Override
    public String getText() {
        return WaitHelper.untilPresenceOfElement(locator).getText();
    }
}
