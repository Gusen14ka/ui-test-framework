package org.example.pageobjects.forms;

import org.example.elements.BaseElement;
import org.example.elements.TextElement;
import org.example.forms.BaseForm;

public class MenuForm extends BaseForm {
    private static final String alertsFrameWindowsHeaderLocator = "//a[contains(@href, 'alerts')]//ancestor::*[@class='element-group']//*[@class='group-header']";

    private final TextElement alertsFrameWindowsHeader = new TextElement(alertsFrameWindowsHeaderLocator, "Alerts Frame and Windows Header");
    private final TextElement alertsButton = new TextElement("//a[contains(@href, 'alerts')]", "Alerts button");
    private final TextElement nestedFramesButton = new TextElement("//a[contains(@href, 'nestedframes')]", "Nested Frames button");
    private final TextElement framesButton = new TextElement("//a[contains(@href, 'frames')]", "Frames button");

    public MenuForm() {
        super(alertsFrameWindowsHeaderLocator, "Widget Page");
    }

    private void clickOption(BaseElement header, BaseElement option) {
        if (!option.isVisible()) {
            header.click();
        }
        option.click();
    }

    public void openAlertsPage() {
        clickOption(alertsFrameWindowsHeader, alertsButton);
    }

    public void openNestedFramesPage() {
        clickOption(alertsFrameWindowsHeader, nestedFramesButton);
    }

    public void openFramesPage() {
        clickOption(alertsFrameWindowsHeader, framesButton);
    }
}
