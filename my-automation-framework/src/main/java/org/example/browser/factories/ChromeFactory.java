package org.example.browser.factories;

import org.example.config.schemas.ChromeSchema;
import org.example.logger.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeFactory implements BrowserFactory<ChromeSchema> {
    private static final String LOG_NAME = "Chrome Factory";

    @Override
    public WebDriver create(ChromeSchema config) {
        Log.write(LOG_NAME, "Creating Chrome Driver");
        ChromeOptions options = new ChromeOptions();
        options.addArguments(config.arguments());
        return new ChromeDriver(options);
    }
}
