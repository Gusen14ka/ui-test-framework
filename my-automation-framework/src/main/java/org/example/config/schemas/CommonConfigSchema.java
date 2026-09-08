package org.example.config.schemas;

public record CommonConfigSchema(
        String baseUrl,
        int timeout,
        String browser,
        boolean maximizeWindow,
        int randomStringLength,
        int randomIntMin,
        int randomIntMax
) {
}
