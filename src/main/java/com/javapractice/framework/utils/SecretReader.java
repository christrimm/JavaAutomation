package com.javapractice.framework.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SecretReader {
    private static final Properties properties = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream("src/test/resources/config/secret.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Could not read secret.properties file.", e);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing or empty property: " + key);
        }
        return value;
    }
}