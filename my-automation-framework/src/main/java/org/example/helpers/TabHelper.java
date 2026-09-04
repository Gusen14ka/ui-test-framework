package org.example.helpers;

import org.example.driver.DriverManager;
import org.example.logger.Log;
import org.openqa.selenium.NoSuchWindowException;

import java.util.*;

public final class TabHelper {
    private static final String LOG_NAME = "Tab Helper";

    private static final List<String> HISTORY = new ArrayList<>();
    private static int currentIndex = -1;
    private static Set<String> handlesBeforeOpen = Set.of();

    private TabHelper() {
    }

    public static void captureHandles() {
        Log.write(LOG_NAME, "Capturing handles");
        handlesBeforeOpen = DriverManager.getDriver().getWindowHandles();
    }

    public static void switchToNewTab() {
        Log.write(LOG_NAME, "Switching to new tab");
        String currentHandle = DriverManager.getDriver().getWindowHandle();
        String newHandle = waitForNewHandle(handlesBeforeOpen);

        recordVisit(currentHandle);
        recordVisit(newHandle);

        DriverManager.getDriver().switchTo().window(newHandle);
    }

    public static void closeCurrentTab() {
        Log.write(LOG_NAME, "Closing current tab");
        DriverManager.getDriver().close();
    }

    public static void switchToPreviousTab() {
        Log.write(LOG_NAME, "Switching to previous tab");
        if (currentIndex <= 0) {
            throw new NoSuchWindowException("Tab history is empty");
        }
        currentIndex--;
        DriverManager.getDriver().switchTo().window(HISTORY.get(currentIndex));
    }

    public static void reset() {
        Log.write(LOG_NAME, "Resetting tab history");
        HISTORY.clear();
        currentIndex = -1;
        handlesBeforeOpen = Set.of();
    }

    private static void recordVisit(String handle) {
        if (currentIndex == HISTORY.size() - 1 && !HISTORY.isEmpty()
                && HISTORY.get(currentIndex).equals(handle)) {
            return;
        }
        HISTORY.add(handle);
        currentIndex = HISTORY.size() - 1;
    }

    private static String waitForNewHandle(Set<String> handlesBefore) {
        return WaitHelper.until(d -> {
            Set<String> current = d.getWindowHandles();
            current.removeAll(handlesBefore);
            return current.stream()
                    .findFirst()
                    .orElse(null);
        }, "new handle");
    }
}
