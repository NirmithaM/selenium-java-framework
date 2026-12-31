package com.nimmi.utils;

import java.util.Map;

//It retrieves the requested value from login-data.yaml through our shared YamlReader.

//Its purpose is to avoid repeating YAML navigation logic inside step definitions.


public final class LoginDataReader {

    private static final String RESOURCE =
            "/testdata/login-data.yaml";

     // Prevent object creation
    private LoginDataReader() {
        
    }

    public static String getValue(String userType, String key) {

        Map<String, Object> root = YamlReader.read(RESOURCE);

        Map<String, Object> login =
                YamlReader.getMap(root, "login");

        Map<String, Object> userData =
                YamlReader.getMap(login, userType);

        return YamlReader.getString(userData, key);
    }
}