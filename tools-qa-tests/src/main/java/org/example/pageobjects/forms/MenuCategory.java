package org.example.pageobjects.forms;

import lombok.Getter;

public enum MenuCategory {
    ALERTS_FRAME_WINDOWS("Alerts Frame and Windows Category"),
    ELEMENTS("Elements Category"),
    WIDGETS("Widgets Category");

    @Getter
    private final String name;

    MenuCategory(String name) {
        this.name = name;
    }
}
