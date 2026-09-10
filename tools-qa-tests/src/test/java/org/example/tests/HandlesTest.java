package org.example.tests;

import org.example.helpers.TabHelper;
import org.example.logger.Log;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.forms.MenuOption;
import org.example.pageobjects.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HandlesTest extends BaseTest {
    private static final String LOG_NAME = "Handles Test";

    @Test
    public void handlesTest() {
        Log.write(LOG_NAME, "0. Start testing");

        Log.write(LOG_NAME, "1. Opening Main page");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        Log.write(LOG_NAME, "2. Opening Browser Windows page");
        mainPage.clickAlertsFrameAndWindowsButton();

        MenuPage menuPage = new MenuPage();
        Assert.assertTrue(menuPage.isIdentified(),
                "Menu page is not opened");

        MenuForm menuForm = menuPage.getMenuForm();
        Assert.assertTrue(menuForm.isIdentified(),
                "Menu form is not opened");

        menuForm.open(MenuOption.BROWSER_WINDOWS);
        BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage();
        Assert.assertTrue(browserWindowsPage.isIdentified(),
                "Browser windows page is not opened");

        Log.write(LOG_NAME, "3. Opening new Tab");
        TabHelper.captureHandles();
        browserWindowsPage.clickNewTabButton();
        TabHelper.switchToNewTab();

        SamplePage samplePage = new SamplePage();
        Assert.assertTrue(samplePage.isIdentified(),
                "Sample page is not opened");

        Log.write(LOG_NAME, "4. Closing new Tab");
        TabHelper.closeCurrentTab();
        TabHelper.switchToPreviousTab();
        Assert.assertTrue(browserWindowsPage.isIdentified(),
                "Browser windows page is not opened");

        Log.write(LOG_NAME, "5. Opening Links page");
        menuForm.open(MenuOption.LINKS);
        LinksPage linksPage = new LinksPage();
        Assert.assertTrue(linksPage.isIdentified(),
                "Links page is not opened");

        Log.write(LOG_NAME, "6. Clicking Home link");
        TabHelper.captureHandles();
        linksPage.clickHomeLink();
        TabHelper.switchToNewTab();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        Log.write(LOG_NAME, "Returning to previous tab");
        TabHelper.switchToPreviousTab();
        Assert.assertTrue(linksPage.isIdentified(),
                "Links page is not opened");
    }
}
