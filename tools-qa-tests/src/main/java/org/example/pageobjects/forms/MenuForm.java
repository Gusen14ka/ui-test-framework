package org.example.pageobjects.forms;

import org.example.elements.BaseElement;
import org.example.elements.TextElement;
import org.example.forms.BaseForm;

public class MenuForm extends BaseForm {
    private static final String ACCORDION_OPTION_TEMPLATE = "//a[contains(@href,'%s')]";
    private static final String ACCORDION_HEADER_TEMPLATE = "%s//ancestor::*[@class='element-group']//*[@class='group-header']".formatted(ACCORDION_OPTION_TEMPLATE);
    private static final String alertsFrameWindowsHeaderLocator = String.format(ACCORDION_HEADER_TEMPLATE, "alerts");

    private final TextElement alertsFrameWindowsHeader = new TextElement(alertsFrameWindowsHeaderLocator, "Alerts Frame and Windows Header");
    private final TextElement alertsButton = new TextElement(String.format(ACCORDION_OPTION_TEMPLATE, "alerts"), "Alerts button");
    private final TextElement nestedFramesButton = new TextElement(String.format(ACCORDION_OPTION_TEMPLATE, "nestedframes"), "Nested Frames button");
    private final TextElement framesButton = new TextElement(String.format(ACCORDION_OPTION_TEMPLATE, "frames"), "Frames button");
    private final TextElement browserWindowsButton = new TextElement(String.format(ACCORDION_OPTION_TEMPLATE, "browser"), "Browser Windows button");

    private final TextElement elementsHeader = new TextElement(String.format(ACCORDION_HEADER_TEMPLATE, "webtables"), "Elements Header");
    private final TextElement webTablesButton = new TextElement(String.format(ACCORDION_OPTION_TEMPLATE, "webtables"), "Web tables button");
    private final TextElement linksButton = new TextElement(String.format(ACCORDION_OPTION_TEMPLATE, "links"), "Links button");

    private final TextElement widgetsHeader = new TextElement(String.format(ACCORDION_HEADER_TEMPLATE, "slider"), "Widgets Header");
    private final TextElement sliderButton = new TextElement(String.format(ACCORDION_OPTION_TEMPLATE, "slider"), "Slider button");
    private final TextElement progressBarButton = new TextElement(String.format(ACCORDION_OPTION_TEMPLATE, "progress-bar"), "ProgressBar button");


    public MenuForm() {
        super(alertsFrameWindowsHeaderLocator, "Widget Page");
    }

    private void clickOption(BaseElement header, BaseElement option) {
        if (!option.isVisible()) {
            header.click();
        }
        option.click();
    }

    public void openAlertsPage() {
        clickOption(alertsFrameWindowsHeader, alertsButton);
    }

    public void openNestedFramesPage() {
        clickOption(alertsFrameWindowsHeader, nestedFramesButton);
    }

    public void openFramesPage() {
        clickOption(alertsFrameWindowsHeader, framesButton);
    }

    public void openWebTablesPage() {
        clickOption(elementsHeader, webTablesButton);
    }

    public void openBrowserWindowsPage() {
        clickOption(alertsFrameWindowsHeader, browserWindowsButton);
    }

    public void openLinksPage() {
        clickOption(elementsHeader, linksButton);
    }

    public void openSliderPage() {
        clickOption(widgetsHeader, sliderButton);
    }

    public void openProgressBarPage() {
        clickOption(widgetsHeader, progressBarButton);
    }
}
