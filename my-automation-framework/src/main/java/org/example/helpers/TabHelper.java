package org.example.helpers;

import org.example.driver.DriverManager;
import org.openqa.selenium.NoSuchWindowException;

import java.util.*;

public final class TabHelper {

    private static final List<String> HISTORY = new ArrayList<>();
    private static int currentIndex = -1;
    private static Set<String> handlesBeforeOpen = Set.of();

    private TabHelper() {}

    public static void captureHandles() {
        handlesBeforeOpen = DriverManager.getDriver().getWindowHandles();
    }

    public static void switchToNewTab() {
        String currentHandle = DriverManager.getDriver().getWindowHandle();
        String newHandle = waitForNewHandle(handlesBeforeOpen);

        recordVisit(currentHandle);
        recordVisit(newHandle);

        DriverManager.getDriver().switchTo().window(newHandle);
    }

    public static void closeCurrentTab() {
        DriverManager.getDriver().close();
    }

    public static void switchToPreviousTab() {
        if (currentIndex <= 0) {
            throw new NoSuchWindowException("Tab history is empty");
        }
        currentIndex--;
        DriverManager.getDriver().switchTo().window(HISTORY.get(currentIndex));
    }

    public static void reset() {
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
        });
    }
}
