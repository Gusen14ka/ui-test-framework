package org.example.pageobjects.pages;

import org.example.data.schemas.ColumnTableTestSchema;
import org.example.data.schemas.RowTableTestSchema;
import org.example.elements.Table;
import org.example.elements.TextElement;
import org.example.forms.BaseForm;

import java.util.List;

public class TablesPage extends BaseForm {
    private static final String addButtonLocator = "//button[@id='addNewRecordButton']";
    private final String deleteButtonLocatorTemplate = "(//*[@class=\"action-buttons\"]//*[contains(@id,'delete')])[%d]";
    private final TextElement addButton = new TextElement(addButtonLocator, "Add New Record button");
    private final Table<RowTableTestSchema, ColumnTableTestSchema> table = new Table<>("//table", "Table");

    public TablesPage() {
        super(addButtonLocator, "Tables Page");
    }

    public void clickAddNewRecordButton() {
        addButton.click();
    }

    public List<RowTableTestSchema> getRows(ColumnTableTestSchema columns) {
        return table.getRows(columns, RowTableTestSchema::from);
    }

    public int getRecordCount() {
        return table.getRowCount();
    }

    public void deleteRow(int rowNumber) {
        TextElement deleteButton = new TextElement(deleteButtonLocatorTemplate.formatted(rowNumber + 1), "Delete row button");
        deleteButton.click();
    }
}