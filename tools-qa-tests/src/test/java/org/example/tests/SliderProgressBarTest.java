package org.example.tests;

import org.example.data.TestData;
import org.example.logger.Log;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.forms.MenuOption;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.MenuPage;
import org.example.pageobjects.pages.ProgressBarPage;
import org.example.pageobjects.pages.SliderPage;
import org.example.utils.RandomUtility;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SliderProgressBarTest extends BaseTest {
    private static final String LOG_NAME = "Slider, Progress Bar Test";

    @Test
    public void sliderProgressBarTest() {
        Log.write(LOG_NAME, "0. Start testing");

        Log.write(LOG_NAME, "1. Opening Main page");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        Log.write(LOG_NAME, "2. Opening Slider page");
        mainPage.clickWidgetsButton();

        MenuPage menuPage = new MenuPage();
        Assert.assertTrue(menuPage.isIdentified(),
                "Menu page is not opened");

        MenuForm menuform = menuPage.getMenuForm();
        Assert.assertTrue(menuform.isIdentified(),
                "Menu form is not opened");

        menuform.open(MenuOption.SLIDER);
        SliderPage sliderPage = new SliderPage();
        Assert.assertTrue(sliderPage.isIdentified(),
                "Slider page is not opened");

        var data = TestData.getInstance().getSliderProgressBarTestSchema();

        Log.write(LOG_NAME, "3. Testing slider");
        int targetVal = RandomUtility.getRandomInt();
        sliderPage.setSliderValue(targetVal);
        Assert.assertEquals(
                targetVal,
                sliderPage.getSliderValue(),
                "Displayed slider value is not correct");

        Log.write(LOG_NAME, "4. Opening progress bar page");
        menuform.open(MenuOption.PROGRESS_BAR);
        ProgressBarPage progressBarPage = new ProgressBarPage();
        Assert.assertTrue(progressBarPage.isIdentified(),
                "ProgressBar page is not opened");

        Log.write(LOG_NAME, "5-6. Testing progress bar");
        progressBarPage.clickStartStopButton();
        progressBarPage.stopAtValue(data.progressBarTargetValue());
        int actualValue = progressBarPage.getProgressValue();
        double error = Math.abs(actualValue - data.progressBarTargetValue())
                / (double) data.progressBarTargetValue();
        Assert.assertTrue(error <= 0.2,
                "Progress bar value is not correct");

    }
}
