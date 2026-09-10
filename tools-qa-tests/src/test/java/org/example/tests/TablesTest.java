package org.example.tests;

import org.example.data.TestData;
import org.example.data.schemas.RowTableTestSchema;
import org.example.dataproviders.TablesTestDataProvider;
import org.example.logger.Log;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.forms.MenuOption;
import org.example.pageobjects.forms.RegistrationForm;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.MenuPage;
import org.example.pageobjects.pages.TablesPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class TablesTest extends BaseTest {
    private static final String LOG_NAME = "Tables Test";

    @Test(dataProvider = "tablesTestData",
            dataProviderClass = TablesTestDataProvider.class)
    public void tablesTest(RowTableTestSchema data) {
        Log.write(LOG_NAME, "0. Start testing");

        Log.write(LOG_NAME, "1. Opening Main page");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        Log.write(LOG_NAME, "2. Opening Web Tables page");
        mainPage.clickElementsButton();

        MenuPage menuPage = new MenuPage();
        Assert.assertTrue(menuPage.isIdentified(),
                "Menu page is not opened");

        MenuForm menuForm = menuPage.getMenuForm();
        Assert.assertTrue(menuForm.isIdentified(),
                "Menu form is not opened");

        menuForm.open(MenuOption.WEB_TABLES);
        TablesPage tablesPage = new TablesPage();
        Assert.assertTrue(tablesPage.isIdentified(),
                "Tables page is not opened");

        Log.write(LOG_NAME, "3-4. Adding test data");
        tablesPage.clickAddNewRecordButton();
        RegistrationForm registrationForm = new RegistrationForm();
        Assert.assertTrue(registrationForm.isIdentified(),
                "Registration page is not opened");

        registrationForm.setUserData(data);
        registrationForm.clickSubmitButton();
        Assert.assertTrue(registrationForm.isRegistrationFormClosed(),
                "Registration form is not closed");

        Log.write(LOG_NAME, "4. Checking added test data");
        var tableAfterAdd = tablesPage.getRows(TestData.getInstance().getTablesTestSchemas().columns());
        Assert.assertTrue(tableAfterAdd.contains(data),
                "Added data is not in the table");

        int recordCountAfterAdd = tablesPage.getRecordCount();
        int numberOfAddedRow = tableAfterAdd.indexOf(data);

        Log.write(LOG_NAME, "5. Deleting test data");
        tablesPage.deleteRow(numberOfAddedRow);
        var tableAfterDelete = tablesPage.getRows(TestData.getInstance().getTablesTestSchemas().columns());
        Assert.assertFalse(tableAfterDelete.contains(data),
                "Deleted data is still in the table");

        int recordCountAfterDelete = tablesPage.getRecordCount();
        Assert.assertEquals(recordCountAfterDelete,
                recordCountAfterAdd - 1,
                "Records count did not change after deletion");


    }
}
