package org.example.pageobjects.pages;

import org.example.forms.BaseForm;
import org.example.helpers.FramesHelper;
import org.openqa.selenium.By;

import java.util.Objects;

public class FramesPage extends BaseForm {
    private final By UpperFrameLocator = By.id("frame1");
    private final By LowerFrameLocator = By.id("frame2");
    private final By HeaderInFrameLocator = By.id("sampleHeading");

    public FramesPage() {
        super("//iframe[@id='frame2']", "Frames Page");
    }

    public boolean isTextInFramesTheSame() {
        String upperFrameText = FramesHelper.getTextFromElementFromFrame(UpperFrameLocator, HeaderInFrameLocator);
        String lowerFrameText = FramesHelper.getTextFromElementFromFrame(LowerFrameLocator, HeaderInFrameLocator);

        return Objects.equals(upperFrameText, lowerFrameText);
    }
}
