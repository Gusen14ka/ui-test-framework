package org.example.tests;

import org.example.data.TestData;
import org.example.helpers.AlertHelper;
import org.example.logger.Log;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.forms.MenuOption;
import org.example.pageobjects.pages.AlertsPage;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.MenuPage;
import org.example.utils.RandomUtility;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {
    private static final String LOG_NAME = "Alerts Test";

    @Test
    public void alertsTest() {
        Log.write(LOG_NAME, "0. Start testing");

        Log.write(LOG_NAME, "1. Opening Main page");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        Log.write(LOG_NAME, "2. Opening Alerts page");
        mainPage.clickAlertsFrameAndWindowsButton();

        MenuPage menuPage = new MenuPage();
        Assert.assertTrue(menuPage.isIdentified(),
                "Menu page is not opened");

        MenuForm menuForm = menuPage.getMenuForm();
        Assert.assertTrue(menuForm.isIdentified(),
                "Menu form is not opened");

        menuForm.open(MenuOption.ALERTS);
        AlertsPage alertsPage = new AlertsPage();
        Assert.assertTrue(alertsPage.isIdentified(),
                "Alerts page is not opened");

        var data = TestData.getInstance().getAlertsTestSchema();

        Log.write(LOG_NAME, "3-4. Testing common alert");
        alertsPage.clickAlertButton();
        Assert.assertTrue(AlertHelper.isAlertPresent(),
                "Alert is not present");
        Assert.assertEquals(AlertHelper.getAlertText(),
                data.alertText(), "Alerts text is incorrect");

        AlertHelper.clickAcceptAlertButton();
        Assert.assertFalse(AlertHelper.isAlertPresent(),
                "Alert is still present");

        Log.write(LOG_NAME, "5-6. Testing confirm alert");
        alertsPage.clickConfirmAlertButton();
        Assert.assertTrue(AlertHelper.isAlertPresent(),
                "Confirm alert is not present");
        Assert.assertEquals(AlertHelper.getAlertText(),
                data.confirmAlertText(), "Confirm alert's text is incorrect");

        AlertHelper.clickAcceptAlertButton();
        Assert.assertFalse(AlertHelper.isAlertPresent(),
                "Confirm alert is still present");

        Assert.assertEquals(alertsPage.getConfirmResult(),
                data.confirmAlertResultText(), "Confirm alert result's text is incorrect");

        Log.write(LOG_NAME, "7-8. Testing prompt alert");
        alertsPage.clickPromptAlertButton();
        Assert.assertTrue(AlertHelper.isAlertPresent(),
                "Prompt alert is not present");
        Assert.assertEquals(AlertHelper.getAlertText(),
                data.promptAlertText(), "Prompt alert's text is incorrect");

        String prompt = RandomUtility.getRandomString();
        AlertHelper.enterTextToAlert(prompt);
        AlertHelper.clickAcceptAlertButton();
        Assert.assertFalse(AlertHelper.isAlertPresent(),
                "Prompt alert is still present");
        Assert.assertEquals(alertsPage.getPromptResult(),
                "You entered %s".formatted(prompt), "Prompt result is incorrect");
    }
}
