package com.automation.api.clients;

import com.automation.api.utils.RequestSpecFactory;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AddressClient {

    private static final String ADDRESSES_ENDPOINT = "/addresses";

    public Response getAddresses(int quantity) {
        return given()
                .spec(RequestSpecFactory.getDefaultSpec())
                .queryParam("_quantity", quantity)
                .when()
                .get(ADDRESSES_ENDPOINT);
    }
}
