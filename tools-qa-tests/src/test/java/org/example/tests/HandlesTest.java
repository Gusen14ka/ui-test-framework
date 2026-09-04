package org.example.tests;


import org.example.helpers.TabHelper;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HandlesTest implements BaseTest {
    @Test
    public void handlesTest()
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

        menuForm.openBrowserWindowsPage();
        BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage();
        Assert.assertTrue(browserWindowsPage.isIdentified(),
                "Browser windows page is not opened");

        TabHelper.captureHandles();
        browserWindowsPage.clickNewTabButton();
        TabHelper.switchToNewTab();

        SamplePage samplePage = new SamplePage();
        Assert.assertTrue(samplePage.isIdentified(),
                "Sample page is not opened");

        TabHelper.closeCurrentTab();
        TabHelper.switchToPreviousTab();
        Assert.assertTrue(browserWindowsPage.isIdentified(),
                "Browser windows page is not opened");

        menuForm.openLinksPage();
        LinksPage linksPage = new LinksPage();
        Assert.assertTrue(linksPage.isIdentified(),
                "Links page is not opened");

        TabHelper.captureHandles();
        linksPage.clickHomeLink();
        TabHelper.switchToNewTab();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        TabHelper.switchToPreviousTab();
        Assert.assertTrue(linksPage.isIdentified(),
                "Links page is not opened");
    }
}
