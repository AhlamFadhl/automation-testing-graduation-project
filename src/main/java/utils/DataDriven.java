package utils;


import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class JsonDataReader {
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final Map<String, JsonNode> cache = new ConcurrentHashMap<>();
    private static final String BASE_PATH = "testData/";

    private static JsonNode loadFile(String fileName) {
        return cache.computeIfAbsent(fileName, name -> {
            String fullPath = BASE_PATH + name;
            try (InputStream input = JsonDataReader.class.getClassLoader()
                    .getResourceAsStream(fullPath)) {
                if (input == null) {
                    throw new RuntimeException("Unable to find JSON file in classpath: " + fullPath);
                }
                return mapper.readTree(input);
            } catch (IOException e) {
                throw new RuntimeException("Failed to read JSON file: " + fullPath, e);
            }
        });
    }

    public static JsonNode getNode(String fileName, String fieldName) {
        JsonNode node = loadFile(fileName).path(fieldName);
        if (node.isMissingNode()) {
            throw new RuntimeException("Key '" + fieldName + "' not found in " + fileName);
        }
        return node;
    }

    public static List<String> getStringList(String fileName, String fieldName) {
        List<String> list = new ArrayList<>();
        JsonNode arrayNode = getNode(fileName, fieldName);
        if (arrayNode.isArray()) {
            for (JsonNode item : arrayNode) {
                list.add(item.asText());
            }
        }
        return list;
    }
}