package org.example.data.schemas;

public record AlertsTestSchema(
        String alertText,
        String confirmAlertText,
        String confirmAlertResultText,
        String promptAlertText,
        int promptLength
) { }