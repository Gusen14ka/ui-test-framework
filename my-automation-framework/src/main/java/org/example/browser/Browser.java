package org.example.browser;

import org.example.browser.factories.BrowserFactory;
import org.example.browser.factories.ChromeFactory;
import org.example.browser.factories.FirefoxFactory;
import org.example.config.ConfigManager;
import org.example.config.schemas.BrowserSchema;
import org.openqa.selenium.WebDriver;

import java.util.function.Function;

public enum Browser {
    CHROME(ConfigManager::getChromeSchema, new ChromeFactory()),
    FIREFOX(ConfigManager::getFirefoxSchema, new FirefoxFactory());

    private final Function<ConfigManager, WebDriver> driverFactory;

    <T extends BrowserSchema> Browser(Function<ConfigManager, T> configExtractor,
                                      BrowserFactory<T> factory) {
        this.driverFactory = config -> factory.create(configExtractor.apply(config));
    }

    public WebDriver createDriver(ConfigManager config) {
        var driver = driverFactory.apply(config);
        if (config.getCommonConfigSchema().maximizeWindow()) {
            driver.manage().window().maximize();
        }
        return driver;
    }
}
