package org.example.tests;

import org.example.data.TestData;
import org.example.data.schemas.RowTableTestSchema;
import org.example.dataproviders.TablesTestDataProvider;
import org.example.pageobjects.forms.MenuForm;
import org.example.pageobjects.forms.RegistrationForm;
import org.example.pageobjects.pages.MainPage;
import org.example.pageobjects.pages.MenuPage;
import org.example.pageobjects.pages.TablesPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class TablesTest implements BaseTest {
    @Test(dataProvider = "tablesTestData",
    dataProviderClass = TablesTestDataProvider.class)
    public void tablesTest(RowTableTestSchema data)
    {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isIdentified(),
                "Main page is not opened");

        mainPage.clickElementsButton();

        MenuPage menuPage = new MenuPage();
        Assert.assertTrue(menuPage.isIdentified(),
                "Menu page is not opened");

        MenuForm menuForm = menuPage.getMenuForm();
        Assert.assertTrue(menuForm.isIdentified(),
                "Menu form is not opened");

        menuForm.openWebTablesPage();
        TablesPage tablesPage = new TablesPage();
        Assert.assertTrue(tablesPage.isIdentified(),
                "Tables page is not opened");

        tablesPage.clickAddNewRecordButton();
        RegistrationForm registrationForm = new RegistrationForm();
        Assert.assertTrue(registrationForm.isIdentified(),
                "Registration page is not opened");

        registrationForm.setUserData(data);
        registrationForm.clickSubmitButton();
        Assert.assertTrue(registrationForm.isRegistrationFormClosed(),
                "Registration form is not closed");

        var tableAfterAdd = tablesPage.getRows(TestData.getInstance().getTablesTestSchemas().columns());
        Assert.assertTrue(tableAfterAdd.contains(data),
                "Added data is not in the table");

        int recordCountAfterAdd = tablesPage.getRecordCount();
        int numberOfAddedRow = tableAfterAdd.indexOf(data);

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
