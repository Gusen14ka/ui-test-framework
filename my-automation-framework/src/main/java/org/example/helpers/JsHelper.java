package org.example.helpers;

import org.example.driver.DriverManager;
import org.example.logger.Log;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public final class JsHelper {
    private static final String LOG_NAME = "Js Helper";

    private JsHelper() {
    }

    public static void scrollToElement(WebElement element) {
        Log.write(LOG_NAME, "Scrolling to element");
        ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript(
                        "arguments[0].scrollIntoView({block: 'center', inline: 'nearest', behavior: 'instant'});",
                        element);
    }
}
