package com.automation.api.tests.address;

import com.automation.api.assertions.AddressAssertion;
import com.automation.api.clients.AddressClient;
import com.automation.api.config.BaseTest;
import com.automation.api.models.response.AddressesResponse;
import com.automation.api.utils.SchemaValidatorUtil;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GetAddressesTest extends BaseTest {

    private final AddressClient addressClient = new AddressClient();

    @Test
    @DisplayName("Get list of addresses successfully")
    void shouldGetAddressesSuccessfully() {

        int quantity = 5;

        Response response = addressClient.getAddresses(quantity);

        response.then()
                .statusCode(200)
                .body(SchemaValidatorUtil.addressSchema());

        AddressesResponse addressesResponse =
                response.as(AddressesResponse.class);

        AddressAssertion.assertGetAddressesSuccess(addressesResponse, quantity);
    }
}
