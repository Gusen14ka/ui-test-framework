package org.example.pageobjects.forms;

import org.example.elements.BaseElement;
import org.example.elements.TextElement;
import org.example.forms.BaseForm;

public class MenuForm extends BaseForm {
    private static final String ACCORDION_OPTION_TEMPLATE = "//a[contains(@href,'%s')]";
    private static final String ACCORDION_CATEGORY_TEMPLATE = "%s//ancestor::*[@class='element-group']//*[@class='group-header']".formatted(ACCORDION_OPTION_TEMPLATE);
    private static final String alertsFrameWindowsCategoryLocator = String.format(ACCORDION_CATEGORY_TEMPLATE, "alerts");



    public MenuForm() {
        super(alertsFrameWindowsCategoryLocator, "Widget Page");
    }

    private void clickOption(BaseElement category, BaseElement option) {
        if (!option.isVisible()) {
            category.click();
        }
        option.click();
    }

    public void open(MenuOption option) {
        TextElement category = new TextElement(
                String.format(ACCORDION_CATEGORY_TEMPLATE, option.getHref()),
                option.getCategory().getName()
        );

        TextElement button = new TextElement(
                String.format(ACCORDION_OPTION_TEMPLATE, option.getHref()),
                option.getLogName()
        );

        clickOption(category, button);
    }
}
