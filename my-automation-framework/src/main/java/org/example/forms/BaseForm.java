package org.example.forms;

import org.example.elements.Button;

public abstract class BaseForm {
    protected final String locator;
    protected final String name;

    public BaseForm(String locator, String name) {
        this.locator = locator;
        this.name = name;
    }

    public boolean isIdentified() {
        return new Button(locator, name).isPresent();
    }
}
