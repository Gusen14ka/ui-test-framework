package org.example.browser.factories;

import org.example.config.schemas.FirefoxSchema;
import org.example.logger.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxFactory implements BrowserFactory<FirefoxSchema> {
    private static final String LOG_NAME = "Firefox Factory";

    @Override
    public WebDriver create(FirefoxSchema config) {
        Log.write(LOG_NAME, "Creating Firefox Driver");
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments(config.arguments());
        config.preferences().forEach(options::addPreference);
        return new FirefoxDriver(options);
    }
}
