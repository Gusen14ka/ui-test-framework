package org.example.tests;

import org.example.data.TestData;
import org.example.pageobjects.pages.AlertsPage;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.forms.MenuForm;
import org.example.helpers.AlertHelper;
import org.example.utils.RandomUtility;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest implements BaseTest {
    @Test
    public void alertsTest() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        mainPage.clickAlertsFrameAndWindowsButton();

        MenuForm widgetPage = new MenuForm();
        Assert.assertTrue(widgetPage.isIdentified(),
                "Widget form is not opened");

        widgetPage.openAlertsForm();
        AlertsPage alertsPage =  new AlertsPage();
        Assert.assertTrue(alertsPage.isIdentified(),
                "Alerts page is not opened");

        var data = TestData.getInstance().getAlertsTestSchema();

        alertsPage.clickAlertButton();
        Assert.assertTrue(AlertHelper.isAlertPresent(),
                "Alert is not present");
        Assert.assertEquals(AlertHelper.getAlertText(),
                data.alertText(), "Alerts text is incorrect");

        AlertHelper.clickAcceptAlertButton();
        Assert.assertFalse(AlertHelper.isAlertPresent(),
                "Alert is still present");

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

        alertsPage.clickPromptAlertButton();
        Assert.assertTrue(AlertHelper.isAlertPresent(),
                "Prompt alert is not present");
        Assert.assertEquals(AlertHelper.getAlertText(),
                data.promptAlertText(), "Prompt alert's text is incorrect");

        String prompt = RandomUtility.getRandomString(data.promptLength());
        AlertHelper.enterTextToAlert(prompt);
        AlertHelper.clickAcceptAlertButton();
        Assert.assertFalse(AlertHelper.isAlertPresent(),
                "Prompt alert is still present");
        Assert.assertEquals(alertsPage.getPromptResult(),
                "You entered %s".formatted(prompt), "Prompt result is incorrect");
    }
}
