package org.example.pageobjects.pages;

import org.example.forms.BaseForm;
import org.example.helpers.FramesHelper;
import org.openqa.selenium.By;

public class NestedFramesPage extends BaseForm {
    private final By parentFrameLocator = By.id("frame1");
    private final By parentTextLocator = By.tagName("body");
    private final By childFrameLocator = By.tagName("iframe");
    private final By childTextLocator = By.tagName("body");

    public NestedFramesPage() {
        super("//*[@id='frame1Wrapper']", "Nested Frames page");
    }

    public boolean isTextOnPage(String text) {
        String parentText = FramesHelper.getTextFromElementFromFrame(parentFrameLocator, parentTextLocator);

        FramesHelper.switchToFrame(parentFrameLocator);
        String childText = FramesHelper.getTextFromElementFromFrame(childFrameLocator, childTextLocator);
        FramesHelper.switchDefaultContent();

        return parentText.contains(text) || childText.contains(text);
    }
}
