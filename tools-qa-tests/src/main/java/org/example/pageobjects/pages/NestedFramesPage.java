package org.example.pageobjects.pages;

import org.example.forms.BaseForm;
import org.example.helpers.FramesHelper;
import org.openqa.selenium.By;

public class NestedFramesPage extends BaseForm {
    private final By parentFrameLocator = By.id("frame1");
    private final By frameTextLocator = By.tagName("body");
    private final By childFrameLocator = By.tagName("iframe");

    public NestedFramesPage() {
        super("//*[@class='text-center' and contains(text(), 'Nested')]", "Nested Frames page");
    }

    public String getParentFrameText() {
        return FramesHelper.getTextFromElementFromFrame(parentFrameLocator, frameTextLocator);
    }

    public String getChildFrameText() {
        FramesHelper.switchToFrame(parentFrameLocator);
        String childText = FramesHelper.getTextFromElementFromFrame(childFrameLocator, frameTextLocator);
        FramesHelper.switchDefaultContent();
        return childText;
    }
}
