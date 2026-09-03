package org.example.pageobjects.pages;

import org.example.elements.TextElement;
import org.example.forms.BaseForm;
import org.example.helpers.WaitHelper;
import org.example.pageobjects.forms.MenuForm;

public class AlertsPage extends BaseForm {

    private final TextElement alertButton = new TextElement("//button[@id='alertButton']", "Alert button");
    private final TextElement confirmAlertButton = new TextElement("//button[@id='confirmButton']", "Confirm Alert button");
    private final TextElement confirmResultLabel = new TextElement("//*[@id='confirmResult']", "Confirm result label");
    private final TextElement promptAlertButton = new TextElement("//button[@id='promtButton']", "Prompt Alert button");
    private final TextElement promptResultLabel = new TextElement("//*[@id='promptResult']", "Prompt result label");

    private final MenuForm menuForm = new MenuForm();

    public AlertsPage() {
        super("//*[@id='javascriptAlertsWrapper']", "Alerts page");
    }

    public void clickAlertButton() {
        alertButton.click();
        WaitHelper.waitForAlert();
    }

    public void clickConfirmAlertButton() {
        confirmAlertButton.click();
        WaitHelper.waitForAlert();
    }

    public String getConfirmResult() {
        return confirmResultLabel.getText();
    }

    public void clickPromptAlertButton() {
        promptAlertButton.click();
        WaitHelper.waitForAlert();
    }

    public String getPromptResult() {
        return promptResultLabel.getText();
    }
}
