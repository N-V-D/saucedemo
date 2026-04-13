package com.saucedemo.utils;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for reading and parsing JSON files using Gson.
 * Supports reading JSON data files for data-driven testing.
 */
public class JsonUtils {

    private static final Logger logger = LogManager.getLogger(JsonUtils.class);
    private static final Gson gson = new Gson();

    /**
     * Reads a JSON file and returns it as a Map.
     *
     * @param filePath the path to the JSON file
     * @return Map representation of the JSON object
     */
    public static Map<String, Object> readJsonAsMap(String filePath) {
        logger.debug("Reading JSON file as Map: " + filePath);

        try {
            File file = new File(filePath);
            FileReader reader = new FileReader(file);
            JsonObject jsonObject = gson.fromJson(reader, JsonObject.class);
            reader.close();

            Map<String, Object> resultMap = gson.fromJson(jsonObject, Map.class);
            logger.info("JSON file read successfully: " + filePath);
            return resultMap;

        } catch (IOException e) {
            logger.error("Error reading JSON file: " + e.getMessage(), e);
            throw new RuntimeException("Failed to read JSON file: " + e.getMessage());
        }
    }

    /**
     * Reads a JSON file containing an array of objects.
     *
     * @param filePath the path to the JSON file
     * @return List of Maps where each map represents a JSON object
     */
    public static List<Map<String, String>> readJsonAsListOfMaps(String filePath) {
        logger.debug("Reading JSON file as List of Maps: " + filePath);
        List<Map<String, String>> dataList = new ArrayList<>();

        try {
            File file = new File(filePath);
            FileReader reader = new FileReader(file);
            JsonArray jsonArray = gson.fromJson(reader, JsonArray.class);
            reader.close();

            if (jsonArray != null) {
                for (JsonElement element : jsonArray) {
                    JsonObject jsonObject = element.getAsJsonObject();
                    Map<String, String> map = new HashMap<>();

                    for (String key : jsonObject.keySet()) {
                        String value = jsonObject.get(key).getAsString();
                        map.put(key, value);
                    }

                    dataList.add(map);
                }
            }

            logger.info("JSON array read successfully. Total objects: " + dataList.size());
            return dataList;

        } catch (IOException e) {
            logger.error("Error reading JSON file: " + e.getMessage(), e);
            throw new RuntimeException("Failed to read JSON file: " + e.getMessage());
        }
    }

    /**
     * Reads a JSON file and returns it as a typed object.
     *
     * @param filePath the path to the JSON file
     * @param classType the class to deserialize to
     * @return Object of the specified type
     */
    public static <T> T readJsonAsObject(String filePath, Class<T> classType) {
        logger.debug("Reading JSON file as object type: " + classType.getSimpleName());

        try {
            File file = new File(filePath);
            FileReader reader = new FileReader(file);
            T obj = gson.fromJson(reader, classType);
            reader.close();

            logger.info("JSON file read successfully as " + classType.getSimpleName());
            return obj;

        } catch (IOException e) {
            logger.error("Error reading JSON file: " + e.getMessage(), e);
            throw new RuntimeException("Failed to read JSON file: " + e.getMessage());
        }
    }

    /**
     * Gets a specific value from JSON file using a key path.
     * Supports nested keys using dot notation (e.g., "user.name").
     *
     * @param filePath the path to the JSON file
     * @param keyPath the key path (can be nested with dots)
     * @return the value as String, or null if not found
     */
    public static String getJsonValue(String filePath, String keyPath) {
        try {
            Map<String, Object> jsonMap = readJsonAsMap(filePath);
            String[] keys = keyPath.split("\\.");
            Object value = jsonMap;

            for (String key : keys) {
                if (value instanceof Map) {
                    value = ((Map<?, ?>) value).get(key);
                } else {
                    return null;
                }
            }

            return value != null ? value.toString() : null;

        } catch (Exception e) {
            logger.error("Error getting JSON value: " + e.getMessage(), e);
            return null;
        }
    }
}
