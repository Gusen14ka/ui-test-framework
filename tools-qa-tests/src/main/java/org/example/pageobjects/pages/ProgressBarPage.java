package org.example.pageobjects.pages;

import org.example.elements.ProgressBar;
import org.example.elements.TextElement;
import org.example.forms.BaseForm;
import org.example.helpers.WaitHelper;

public class ProgressBarPage extends BaseForm {
    private static final String progressBarLocator = "//*[@role='progressbar']";
    private final ProgressBar progressBar = new ProgressBar(progressBarLocator, "Progress Bar");
    private final TextElement startStopButton = new TextElement("//button[@id='startStopButton']", "Start Stop Button");

    public ProgressBarPage() {
        super(progressBarLocator, "ProgressBar Page");
    }

    public void stopAtValue(int targetValue) {
        WaitHelper.untilValueReached(progressBar::getValue, targetValue);
        clickStartStopButton();
    }

    public void clickStartStopButton() {
        startStopButton.click();
    }

    public int getProgressValue() {
        return Integer.parseInt(
                progressBar.getText().replaceAll("\\D", ""));
    }
}
