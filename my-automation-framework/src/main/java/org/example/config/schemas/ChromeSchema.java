package org.example.config.schemas;

import java.util.List;

public record ChromeSchema(
        List<String> arguments
) implements BrowserSchema {
}
