package org.example.config.schemas;

import java.util.List;
import java.util.Map;

public record FirefoxSchema(
        List<String> arguments,
        Map<String, String> preferences
) implements BrowserSchema {
}
