package org.example.tests;

import org.example.data.TestData;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.pages.FramesPage;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.MenuPage;
import org.example.pageobjects.pages.NestedFramesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IframeTest implements BaseTest {
    @Test
    public void testIframeTest()
    {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        mainPage.clickAlertsFrameAndWindowsButton();

        MenuPage menuPage = new MenuPage();
        Assert.assertTrue(menuPage.isIdentified(),
                "Menu page is not opened");

        MenuForm menuForm = menuPage.getMenuForm();
        Assert.assertTrue(menuForm.isIdentified(),
                "Menu form is not opened");

        menuForm.openNestedFramesPage();
        NestedFramesPage nestedFramesPage = new NestedFramesPage();
        Assert.assertTrue(nestedFramesPage.isIdentified(),
                "Nested frames page is not opened");

        var data = TestData.getInstance().getIframeTestSchema();

        String parentFrameText = nestedFramesPage.getParentFrameText();
        Assert.assertTrue(parentFrameText.contains(data.parentFrameText()),
                "Text '%s' is not on page".formatted(data.parentFrameText()));

        String childFrameText = nestedFramesPage.getChildFrameText();
        Assert.assertTrue(childFrameText.contains(data.childFrameText()),
                "Text '%s' is not on page".formatted(data.childFrameText()));

        menuForm.openFramesPage();
        FramesPage framesPage = new FramesPage();
        Assert.assertTrue(framesPage.isIdentified(),
                "Frames page is not opened");
        Assert.assertTrue(framesPage.isTextInFramesTheSame(),
                "Texts in frames are not the same");

    }
}
