package com.automation.api.config;

public class EnvironmentConfig {

    public static String getBaseUrl() {
        return System.getProperty("baseUrl", "https://fakerapi.it/api/v1");
    }
}
