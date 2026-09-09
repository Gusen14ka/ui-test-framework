package org.example.elements;

import org.example.logger.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Table<R, C> extends BaseElement {
    public Table(String locator, String value) {
        super(locator, value);
    }

    public List<String> getHeaders() {
        Log.write(name, "Get headers");
        return getVisibleElement()
                .findElements(By.xpath(".//thead/tr/th"))
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    public List<R> getRows(C columns, RowMapper<R, C> rowMapper) {
        Log.write(name, "Get rows");
        List<String> headers = getHeaders();

        return getVisibleElement()
                .findElements(By.xpath(".//tbody/tr"))
                .stream()
                .filter(row -> !row.getText().isBlank())
                .map(row -> row.findElements(By.xpath("./td"))
                        .stream()
                        .map(WebElement::getText)
                        .toList())
                .filter(cells -> cells.stream()
                        .anyMatch(cell -> !cell.isBlank()))
                .map(cells -> toRowMap(headers, cells))
                .map(row -> rowMapper.from(row, columns))
                .toList();
    }

    private Map<String, String> toRowMap(List<String> headers, List<String> cells) {
        if (headers.size() != cells.size()) {
            throw new IllegalStateException(
                    "Number of headers and cells do not match"
            );
        }
        Map<String, String> row = new LinkedHashMap<>();
        for (int i = 0; i < headers.size(); i++) {
            row.put(headers.get(i), cells.get(i));
        }
        return row;
    }

    public int getRowCount() {
        Log.write(name, "Get row count");
        return getVisibleElement()
                .findElements(By.xpath(".//tbody/tr"))
                .size();
    }
}
