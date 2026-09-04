package org.example.pageobjects.pages;

import org.example.forms.BaseForm;

public class SamplePage extends BaseForm {
    public SamplePage() {
        super("//*[@id = 'sampleHeading']", "Sample page");
    }
}
