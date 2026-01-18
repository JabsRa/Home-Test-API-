package com.automation.api.utils;

import org.hamcrest.Matcher;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidatorUtil {

    public static Matcher<?> personsSchema() {
        return matchesJsonSchemaInClasspath("schemas/persons_schema.json");
    }

    public static Matcher<?> addressSchema() {
        return matchesJsonSchemaInClasspath("schemas/addresses_schema.json");
    }
}
