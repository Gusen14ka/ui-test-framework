package org.example.utils;

import org.example.exceptions.JsonUtilityException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class JsonUtility {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonUtility() {}

    public static void readTo(Object obj, String path){
        try (var input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path)) {
            OBJECT_MAPPER.readerForUpdating(obj).readValue(input);
        } catch (IOException e) {
            throw new JsonUtilityException("Failed to populate object from JSON resource: %s".formatted(path), e);
        }
    }
}
