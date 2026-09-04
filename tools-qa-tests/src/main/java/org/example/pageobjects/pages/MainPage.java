package org.example.pageobjects.pages;

import org.example.elements.TextElement;
import org.example.forms.BaseForm;

public class MainPage extends BaseForm {
    private final String bodyButtonTemplate = "//a[contains(@href, '%s')]";
    private final TextElement alertsFrameAndWindowsButton
            = new TextElement(bodyButtonTemplate.formatted("alerts"),
            "Alerts, Frame & Windows button");
    private final TextElement elementsButton = new TextElement(bodyButtonTemplate.formatted("elements"), "Elements button");
    private final TextElement widgetsButton = new TextElement(bodyButtonTemplate.formatted("widgets"), "Widgets button");

    public MainPage() {
        super("//*[@class='home-content']", "Main Page");
    }


    public void clickAlertsFrameAndWindowsButton() {
        alertsFrameAndWindowsButton.click();
    }

    public void clickElementsButton() {
        elementsButton.click();
    }

    public void clickWidgetsButton() {
        widgetsButton.click();
    }
}
