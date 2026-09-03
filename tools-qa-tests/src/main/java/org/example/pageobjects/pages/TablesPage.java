package org.example.pageobjects.pages;

import org.example.data.schemas.ColumnTableTestSchema;
import org.example.data.schemas.RowTableTestSchema;
import org.example.elements.Table;
import org.example.elements.TextElement;
import org.example.forms.BaseForm;

import java.util.List;
import java.util.stream.IntStream;

public class TablesPage extends BaseForm {
    private static final String addButtonLocator = "//button[@id='addNewRecordButton']";
    private final String deleteButtonLocatorTemplate = "(//*[@class=\"action-buttons\"]//*[contains(@id, 'delete')])[%d]";
    private final TextElement addButton = new TextElement(addButtonLocator, "Add New Record button");
    private final Table table = new Table("//table", "Table");

    public TablesPage() {
        super(addButtonLocator, "Tables Page");
    }

    public void clickAddNewRecordButton() {
        addButton.click();
    }

    public List<RowTableTestSchema> getRows(ColumnTableTestSchema columns) {
        List<String> headers = table.getHeaders();

        int firstName = getColumnIndex(headers, columns.firstName());
        int lastName = getColumnIndex(headers, columns.lastName());
        int email = getColumnIndex(headers, columns.email());
        int age = getColumnIndex(headers, columns.age());
        int salary = getColumnIndex(headers, columns.salary());
        int department = getColumnIndex(headers, columns.department());

        return table.getRows()
                .stream()
                .map(row -> new RowTableTestSchema(
                        row.get(firstName),
                        row.get(lastName),
                        row.get(email),
                        Integer.parseInt(row.get(age)),
                        Integer.parseInt(row.get(salary)),
                        row.get(department)
                ))
                .toList();
    }

    public int getRecordCount() {
        return table.getRowCount();
    }

    public void deleteRow(int rowNumber) {
        TextElement deleteButton = new TextElement(deleteButtonLocatorTemplate.formatted(rowNumber + 1), "Delete row button");
        deleteButton.click();
    }

    private int getColumnIndex(List<String> headers, String columnName) {
        return IntStream.range(0, headers.size())
                .filter(i -> {
                    var text = headers.get(i).replaceAll("\\s+", " ").trim();
                    return text.equalsIgnoreCase(columnName);
                })
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(String.format("Column '%s' not found", columnName)));
    }
}