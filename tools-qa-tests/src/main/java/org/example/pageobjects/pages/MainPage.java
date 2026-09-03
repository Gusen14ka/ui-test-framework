package org.example.pageobjects.pages;

import org.example.elements.TextElement;
import org.example.forms.BaseForm;

public class MainPage extends BaseForm {
    private final TextElement alertsFrameAndWindowsButton
            = new TextElement("//a[contains(@href, 'alerts')]",
            "Alerts, Frame & Windows button");
    private final TextElement elementsButton = new TextElement("//a[contains(@href, 'elements')]", "Elements button");

    public MainPage() {
        super("//*[@class='home-content']", "Main Page");
    }


    public void clickAlertsFrameAndWindowsButton() {
        alertsFrameAndWindowsButton.click();
    }

    public void clickElementsButton() {
        elementsButton.click();
    }
}
