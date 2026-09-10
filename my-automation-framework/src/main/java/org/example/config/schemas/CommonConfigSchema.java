package org.example.config.schemas;

public record CommonConfigSchema(
        String baseUrl,
        int commonTimeout,
        int fastProgressBarTimeout,
        int fastProgressBarPollPeriod,
        String browser,
        boolean maximizeWindow,
        int randomStringLength,
        int randomIntMin,
        int randomIntMax
) {
}
