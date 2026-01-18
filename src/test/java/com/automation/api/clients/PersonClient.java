package com.automation.api.clients;

import com.automation.api.utils.RequestSpecFactory;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PersonClient {

    private static final String PERSONS_ENDPOINT = "/persons";

    @Step("Get persons with quantity: {quantity}")
    public Response getPersons(int quantity) {
        return given()
                .spec(RequestSpecFactory.getDefaultSpec())
                .queryParam("_quantity", quantity)
                .when()
                .get(PERSONS_ENDPOINT);
    }

}
