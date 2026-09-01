package org.example.pageobjects.pages;

import org.example.elements.TextElement;
import org.example.forms.BaseForm;

public class MainPage extends BaseForm {
    private final TextElement alertsFrameAndWindowsTextElement
            = new TextElement("//a[contains(@href, 'alerts')]",
            "Alerts, Frame & Windows button");

    public MainPage() {
        super("//*[@class='home-content']", "Main Page");
    }

    public void clickAlertsFrameAndWindowsButton() {
        alertsFrameAndWindowsTextElement.click();
    }
}
