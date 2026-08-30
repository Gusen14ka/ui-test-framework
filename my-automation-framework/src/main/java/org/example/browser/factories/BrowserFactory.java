package org.example.browser.factories;

import org.example.config.schemas.BrowserSchema;
import org.openqa.selenium.WebDriver;

public interface BrowserFactory<T extends BrowserSchema> {
    WebDriver create(T config);
}
