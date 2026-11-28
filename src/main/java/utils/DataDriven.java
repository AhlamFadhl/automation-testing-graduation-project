package utils;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;


import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DataDriven {
    public static final ObjectMapper mapper = new ObjectMapper();
    public static final Map<String, JsonNode> cache = new ConcurrentHashMap<>();

    // Thread-safe helper: loads each JSON file once from src/test/resources/testData/
    public static JsonNode readTree(String filePath) {
        return cache.computeIfAbsent(filePath, path -> {
            File file = new File(path);
            if (!file.exists()) {
                throw new RuntimeException("File not found: " + file.getAbsolutePath());
            }
            return mapper.readTree(file);
        });
    }

    // Generic helper to convert any JSON key into a POJO
    public static <T> T readObject(String resourcePath, String key, Class<T> clazz) {
        JsonNode node = readTree(resourcePath).get(key);
        if (node == null) {
            throw new RuntimeException("Key '" + key + "' not found in " + resourcePath);
        }
        return mapper.treeToValue(node, clazz);
    }

}