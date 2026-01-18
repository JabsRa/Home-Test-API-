package com.automation.api.assertions;

import com.automation.api.models.response.PersonData;
import com.automation.api.models.response.PersonsResponse;
import org.junit.jupiter.api.Assertions;

import java.util.List;

public class PersonAssertion {

    public static void assertGetPersonsSuccess(PersonsResponse response, int expectedQty) {

        Assertions.assertNotNull(response, "Response body should not be null");

        Assertions.assertNotNull(response.getStatus(), "Status field should not be null");
        Assertions.assertEquals("OK", response.getStatus(),
                "Unexpected status value");

        Assertions.assertEquals(200, response.getCode(),
                "Unexpected response code");


        Assertions.assertNotNull(response.getData(),
                "Data list should not be null");

        List<PersonData> persons = response.getData();

        Assertions.assertFalse(persons.isEmpty(),
                "Person list should not be empty");

        Assertions.assertTrue(
                persons.size() <= expectedQty,
                String.format(
                        "Returned data size (%d) should be less than or equal to requested quantity (%d)",
                        persons.size(), expectedQty
                )
        );

        persons.forEach(PersonAssertion::assertValidPerson);
    }

    private static void assertValidPerson(PersonData person) {

        Assertions.assertNotNull(person, "Person object should not be null");

        Assertions.assertAll("Person basic fields",
                () -> Assertions.assertNotNull(person.getFirstname(), "Firstname should not be null"),
                () -> Assertions.assertFalse(person.getFirstname().isBlank(), "Firstname should not be blank"),

                () -> Assertions.assertNotNull(person.getLastname(), "Lastname should not be null"),
                () -> Assertions.assertFalse(person.getLastname().isBlank(), "Lastname should not be blank"),

                () -> Assertions.assertNotNull(person.getEmail(), "Email should not be null"),
                () -> Assertions.assertTrue(person.getEmail().contains("@"), "Email should contain '@'")
        );
    }
}
