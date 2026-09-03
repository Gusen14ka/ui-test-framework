package org.example.tests;

import org.example.data.TestData;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.pages.FramesPage;
import org.example.pageobjects.pages.MainPage;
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

        MenuForm menuForm = new MenuForm();
        Assert.assertTrue(menuForm.isIdentified(),
                "Menu form is not opened");

        menuForm.openNestedFramesPage();
        NestedFramesPage nestedFramesPage = new NestedFramesPage();
        Assert.assertTrue(nestedFramesPage.isIdentified(),
                "Nested frames page is not opened");

        var data = TestData.getInstance().getIframeTestSchema();

        Assert.assertTrue(nestedFramesPage.isTextOnPage(data.parentFrameText()),
                "Parent frame text is not on page");
        Assert.assertTrue(nestedFramesPage.isTextOnPage(data.childFrameText()),
                "Child frame text is not on page");

        menuForm.openFramesPage();
        FramesPage framesPage = new FramesPage();
        Assert.assertTrue(framesPage.isIdentified(),
                "Frames page is not opened");
        Assert.assertTrue(framesPage.isTextInFramesTheSame(),
                "Texts in frames are not the same");

    }
}
