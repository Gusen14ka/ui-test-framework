package org.example.utils;

import org.example.exceptions.JsonUtilityException;
import org.example.logger.Log;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class JsonUtility {
    private static final String LOG_NAME = "Json Utility";
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonUtility() {
    }

    public static void readTo(Object obj, String path) {
        Log.write(LOG_NAME, "Reading %s from file %s".formatted(obj.getClass().getSimpleName(), path));
        try (var input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path)) {
            OBJECT_MAPPER.readerForUpdating(obj).readValue(input);
        } catch (IOException e) {
            throw new JsonUtilityException("Failed to populate object from JSON resource: %s".formatted(path), e);
        }
    }
}
