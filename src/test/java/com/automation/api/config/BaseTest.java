package com.automation.api.config;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = EnvironmentConfig.getBaseUrl();
        RestAssured.filters(new AllureRestAssured());
    }
}

