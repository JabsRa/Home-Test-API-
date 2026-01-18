package com.automation.api.tests.person;

import com.automation.api.assertions.PersonAssertion;
import com.automation.api.clients.PersonClient;
import com.automation.api.models.response.PersonsResponse;
import com.automation.api.config.BaseTest;
import com.automation.api.utils.SchemaValidatorUtil;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GetPersonsTest extends BaseTest {

    private final PersonClient personClient = new PersonClient();

    @Test
    @DisplayName("Get list of persons successfully")
    void shouldGetPersonsSuccessfully() {

        int quantity = 5;

        Response response = personClient.getPersons(quantity);

        response.then()
                .statusCode(200)
                .body(SchemaValidatorUtil.personsSchema());

        PersonsResponse personsResponse =
                response.as(PersonsResponse.class);

        PersonAssertion.assertGetPersonsSuccess(personsResponse, quantity);
    }
}
