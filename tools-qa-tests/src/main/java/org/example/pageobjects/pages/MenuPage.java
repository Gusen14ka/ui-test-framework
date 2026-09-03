package org.example.pageobjects.pages;

import lombok.Getter;
import org.example.forms.BaseForm;
import org.example.pageobjects.forms.MenuForm;

@Getter
public class MenuPage extends BaseForm {
    private final MenuForm menuForm =  new MenuForm();

    public MenuPage() {
        super("//*[contains(text(), 'select')]", "Menu page");
    }

}
