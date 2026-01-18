package com.automation.api.utils;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.http.ContentType.JSON;
import static io.restassured.filter.log.LogDetail.ALL;

public class RequestSpecFactory {

    private static RequestSpecification requestSpec;

    public static RequestSpecification getDefaultSpec() {

        if (requestSpec == null) {
            requestSpec = new RequestSpecBuilder()
                    .setContentType(JSON)
                    .log(ALL)
                    .addFilter(new AllureRestAssured())
                    .build();
        }
        return requestSpec;
    }
}
