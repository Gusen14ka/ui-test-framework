package org.example.tests;

import org.example.data.TestData;
import org.example.logger.Log;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.forms.MenuOption;
import org.example.pageobjects.pages.FramesPage;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.MenuPage;
import org.example.pageobjects.pages.NestedFramesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IframeTest extends BaseTest {
    private static final String LOG_NAME = "Iframe Test";

    @Test
    public void iframeTest() {
        Log.write(LOG_NAME, "0. Start testing");

        Log.write(LOG_NAME, "1. Opening Main page");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        Log.write(LOG_NAME, "2.1. Opening Nested Frames page");
        mainPage.clickAlertsFrameAndWindowsButton();

        MenuPage menuPage = new MenuPage();
        Assert.assertTrue(menuPage.isIdentified(),
                "Menu page is not opened");

        MenuForm menuForm = menuPage.getMenuForm();
        Assert.assertTrue(menuForm.isIdentified(),
                "Menu form is not opened");

        menuForm.open(MenuOption.NESTED_FRAMES);
        NestedFramesPage nestedFramesPage = new NestedFramesPage();
        Assert.assertTrue(nestedFramesPage.isIdentified(),
                "Nested frames page is not opened");

        var data = TestData.getInstance().getIframeTestSchema();

        Log.write(LOG_NAME, "2.2. Testing Nested Frames page");
        String parentFrameText = nestedFramesPage.getParentFrameText();
        Assert.assertTrue(parentFrameText.contains(data.parentFrameText()),
                "Text '%s' is not on page".formatted(data.parentFrameText()));

        String childFrameText = nestedFramesPage.getChildFrameText();
        Assert.assertTrue(childFrameText.contains(data.childFrameText()),
                "Text '%s' is not on page".formatted(data.childFrameText()));

        Log.write(LOG_NAME, "3. Testing Frames page");
        menuForm.open(MenuOption.FRAMES);
        FramesPage framesPage = new FramesPage();
        Assert.assertTrue(framesPage.isIdentified(),
                "Frames page is not opened");
        var upperFrameText = framesPage.getUpperFrameText();
        var lowerFrameText = framesPage.getLowerFrameText();

        Assert.assertEquals(upperFrameText,
                lowerFrameText,
                "Texts in frames are not the same");

    }
}
