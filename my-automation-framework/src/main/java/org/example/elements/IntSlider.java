package org.example.elements;

import org.example.logger.Log;
import org.openqa.selenium.Keys;

public class IntSlider extends BaseElement {
    public IntSlider(String locator, String name) {
        super(locator, name);
    }

    public void setValue(int targetValue) {
        Log.write(name, "Setting value");
        int min = Integer.parseInt(getVisibleElement()
                .getDomProperty(AttributesAndDomProperties.MIN.getName()));
        int max = Integer.parseInt(getVisibleElement()
                .getDomProperty(AttributesAndDomProperties.MAX.getName()));

        if (targetValue < min || targetValue > max) {
            throw new IllegalArgumentException(
                    "targetValue=%d is out of [%d, %d]".formatted(targetValue, min, max));
        }

        click();
        sendKeys(Keys.HOME);
        for (int i = 0; i < targetValue - min; i++) {
            sendKeys(Keys.ARROW_RIGHT);
        }
    }
}
