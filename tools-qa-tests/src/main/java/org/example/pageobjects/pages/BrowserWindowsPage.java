package org.example.pageobjects.pages;

import org.example.elements.TextElement;
import org.example.forms.BaseForm;

public class BrowserWindowsPage extends BaseForm {
    private final TextElement newTabButton = new TextElement("//button[@id = 'tabButton']", "New Tab button");

    public BrowserWindowsPage() {
        super("//*[@id = 'browserWindows']", "Browser Windows page");
    }

    public void clickNewTabButton() {
        newTabButton.click();
    }
}
