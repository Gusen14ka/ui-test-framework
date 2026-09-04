package org.example.pageobjects.pages;

import org.example.elements.TextElement;
import org.example.forms.BaseForm;

public class LinksPage extends BaseForm {
    private final TextElement homeLink = new TextElement("//a[@id = 'simpleLink']", "Home link");

    public LinksPage() {
        super("//*[@id = 'linkWrapper']", "Links page");
    }

    public void clickHomeLink() {
        homeLink.click();
    }
}
