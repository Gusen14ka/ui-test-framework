package org.example.pageobjects.pages;

import org.example.forms.BaseForm;
import org.example.helpers.FramesHelper;
import org.openqa.selenium.By;

public class FramesPage extends BaseForm {
    private final By UpperFrameLocator = By.id("frame1");
    private final By LowerFrameLocator = By.id("frame2");
    private final By HeaderInFrameLocator = By.id("sampleHeading");

    public FramesPage() {
        super("//iframe[@id='frame2']", "Frames Page");
    }

    public String getUpperFrameText() {
        return FramesHelper.getTextFromElementFromFrame(UpperFrameLocator, HeaderInFrameLocator);
    }

    public String getLowerFrameText() {
        return FramesHelper.getTextFromElementFromFrame(LowerFrameLocator, HeaderInFrameLocator);
    }
}
