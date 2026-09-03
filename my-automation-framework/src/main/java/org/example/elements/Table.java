package org.example.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Table extends BaseElement {
    public Table(String locator, String value) {
        super(locator, value);
    }

    public List<String> getHeaders() {
        return getVisibleElement()
                .findElements(By.xpath(".//thead/tr/th"))
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    public List<List<String>> getRows() {
        return getVisibleElement()
                .findElements(By.xpath(".//tbody/tr"))
                .stream()
                .map(row -> row.findElements(By.xpath("./td"))
                        .stream()
                        .map(WebElement::getText)
                        .toList())
                .toList();
    }

    public int getRowCount() {
        return getVisibleElement()
                .findElements(By.xpath(".//tbody/tr"))
                .size();
    }
}
