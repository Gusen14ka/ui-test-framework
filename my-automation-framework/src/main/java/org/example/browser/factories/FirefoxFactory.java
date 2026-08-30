package org.example.browser.factories;

import org.example.config.schemas.FirefoxSchema;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxFactory implements BrowserFactory<FirefoxSchema> {
    @Override
    public WebDriver create(FirefoxSchema config) {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments(config.arguments());
        config.preferences().forEach(options::addPreference);
        return new FirefoxDriver(options);
    }
}
