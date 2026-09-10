package org.example.helpers;

import org.example.driver.DriverManager;
import org.example.logger.Log;
import org.openqa.selenium.NoSuchWindowException;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class TabHelper {
    private static final String LOG_NAME = "Tab Helper";

    private static final List<String> HISTORY = new ArrayList<>();
    private static int currentIndex = -1;
    private static Set<String> handlesBeforeOpen = Set.of();

    private TabHelper() {
    }

    public static void actionWithTabChange(Runnable action) {
        captureHandles();
        action.run();
        switchToNewTab();
    }

    public static void closeTabAndSwitchToPrevious() {
        Log.write(LOG_NAME, "Closing current tab and switching to previous");
        String handle = DriverManager.getDriver().getWindowHandle();
        DriverManager.getDriver().close();
        HISTORY.removeIf(handle::equals);

        if (HISTORY.isEmpty()) {
            throw new NoSuchWindowException("Tab history is empty");
        }

        currentIndex = HISTORY.size() - 1;
        DriverManager.getDriver().switchTo().window(HISTORY.get(currentIndex));
    }

    public static void switchToPreviousTab() {
        Log.write(LOG_NAME, "Switching to previous tab");
        if (currentIndex <= 0) {
            throw new NoSuchWindowException("Tab history is empty");
        }
        currentIndex--;
        DriverManager.getDriver().switchTo().window(HISTORY.get(currentIndex));
    }

    private static void captureHandles() {
        Log.write(LOG_NAME, "Capturing handles");
        handlesBeforeOpen = DriverManager.getDriver().getWindowHandles();
    }

    private static void switchToNewTab() {
        Log.write(LOG_NAME, "Switching to new tab");
        String currentHandle = DriverManager.getDriver().getWindowHandle();
        String newHandle = waitForNewHandle(handlesBeforeOpen);

        recordVisit(currentHandle);
        recordVisit(newHandle);

        DriverManager.getDriver().switchTo().window(newHandle);
    }

    private static void recordVisit(String handle) {
        if (currentIndex >= 0 && HISTORY.get(currentIndex).equals(handle)) {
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