package org.example.browser.factories;

import org.example.config.schemas.ChromeSchema;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeFactory implements BrowserFactory<ChromeSchema> {
    @Override
    public WebDriver create(ChromeSchema config) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(config.arguments());
        return new ChromeDriver(options);
    }
}
