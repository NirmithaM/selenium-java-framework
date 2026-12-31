package com.nimmi.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.LinkedHashMap;
import java.util.Map;

import java.util.ArrayList;
import java.util.List;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.SafeConstructor;

import org.jspecify.annotations.NonNull;

public final class YamlReader {

    private YamlReader() {
        // Prevent object creation
    }

    public static Map<String, Object> read(String resourcePath) {

        if (resourcePath == null || resourcePath.isBlank()) {
            throw new IllegalArgumentException(
                    "YAML resource path cannot be empty");
        }

        try (InputStream inputStream =
                     YamlReader.class.getResourceAsStream(resourcePath)) {

            if (inputStream == null) {
                throw new IllegalArgumentException(
                        "YAML file not found: " + resourcePath);
            }

            Yaml yaml = new Yaml(
                    new SafeConstructor(new LoaderOptions()));

            Object loadedData = yaml.load(inputStream);

            if (!(loadedData instanceof Map<?, ?> rawMap)) {
                throw new IllegalArgumentException(
                        "YAML root must contain key-value pairs: "
                                + resourcePath);
            }

            return convertToStringKeyMap(rawMap);

        } catch (IOException e) {
            throw new UncheckedIOException(
                    "Failed to read YAML file: " + resourcePath, e);
        }
    }

    public static Map<String, Object> getMap(
            Map<String, Object> source, String key) {

        Object value = source.get(key);

        if (!(value instanceof Map<?, ?> rawMap)) {
            throw new IllegalArgumentException(
                    "Missing or invalid YAML section: " + key);
        }

        return convertToStringKeyMap(rawMap);
    }

    public static @NonNull String getString(
            Map<String, Object> source, String key) {

        Object value = source.get(key);

        if (!(value instanceof String text) || text.isBlank()) {
            throw new IllegalArgumentException(
                    "Missing or invalid YAML string: " + key);
        }

        return text.trim();
    }

    public static boolean getBoolean(
            Map<String, Object> source, String key) {

        Object value = source.get(key);

        if (!(value instanceof Boolean result)) {
            throw new IllegalArgumentException(
                    "Missing or invalid YAML boolean: " + key);
        }

        return result;
    }

    public static int getInt(
            Map<String, Object> source, String key) {

        Object value = source.get(key);

        if (!(value instanceof Number number)
                || number.doubleValue() != number.intValue()) {
            throw new IllegalArgumentException(
                    "Missing or invalid YAML integer: " + key);
        }

        return number.intValue();
    }

    private static Map<String, Object> convertToStringKeyMap(
            Map<?, ?> rawMap) {

        Map<String, Object> result = new LinkedHashMap<>();

        for (Map.Entry<?, ?> entry : rawMap.entrySet()) {

            if (!(entry.getKey() instanceof String key)) {
                throw new IllegalArgumentException(
                        "YAML keys must be strings");
            }

            result.put(key, entry.getValue());
        }

        return result;
    }

    //drop-down
    public static @NonNull List<@NonNull String> getStringList(
        Map<String, Object> source, String key) {

    Object value = source.get(key);

    if (!(value instanceof List<?> items)) {
        throw new IllegalArgumentException(
                "Missing or invalid YAML list: " + key);
    }

    List<@NonNull String> result = new ArrayList<>();

    for (Object item : items) {

        if (!(item instanceof String text) || text.isBlank()) {
            throw new IllegalArgumentException(
                    "Invalid string value in YAML list: " + key);
        }

        result.add(text.trim());
    }

    return List.copyOf(result);
}
}