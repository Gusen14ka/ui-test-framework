package org.example.pageobjects.forms;

import lombok.Getter;

@Getter
public enum MenuOption {
    ALERTS("alerts", MenuCategory.ALERTS_FRAME_WINDOWS, "Alerts button"),
    NESTED_FRAMES("nestedframes", MenuCategory.ALERTS_FRAME_WINDOWS, "Nested Frames button"),
    FRAMES("frames", MenuCategory.ALERTS_FRAME_WINDOWS, "Frames button"),
    BROWSER_WINDOWS("browser", MenuCategory.ALERTS_FRAME_WINDOWS, "Browser Windows button"),

    WEB_TABLES("webtables", MenuCategory.ELEMENTS, "Web tables button"),
    LINKS("links", MenuCategory.ELEMENTS, "Links button"),

    SLIDER("slider", MenuCategory.WIDGETS, "Slider button"),
    PROGRESS_BAR("progress-bar", MenuCategory.WIDGETS, "ProgressBar button");


    private final String href;
    private final MenuCategory category;
    private final String logName;

    MenuOption(String href, MenuCategory category, String logName) {
        this.href = href;
        this.category = category;
        this.logName = logName;
    }
}