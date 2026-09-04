package org.example.config;

import lombok.AccessLevel;
import lombok.Getter;
import org.example.config.schemas.ChromeSchema;
import org.example.config.schemas.FirefoxSchema;
import org.example.utils.JsonUtility;

@Getter
public class ConfigManager {
    @Getter(AccessLevel.NONE)
    private static final String CONFIG_FILE_PATH = "config.json";

    @Getter(AccessLevel.NONE)
    private static ConfigManager instance;

    private String baseUrl;
    private int timeout;
    private String browser;
    private int randomStringLength;
    private ChromeSchema chromeSchema;
    private FirefoxSchema firefoxSchema;

    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    private ConfigManager() {
        JsonUtility.readTo(this, CONFIG_FILE_PATH);
    }
}
