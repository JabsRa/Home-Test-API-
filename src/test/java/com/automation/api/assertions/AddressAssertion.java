package com.automation.api.assertions;

import com.automation.api.models.response.AddressData;
import com.automation.api.models.response.AddressesResponse;
import org.junit.jupiter.api.Assertions;

import java.util.List;

public class AddressAssertion {

    public static void assertGetAddressesSuccess(AddressesResponse response, int expectedQty) {

        Assertions.assertNotNull(response, "Response body should not be null");

        Assertions.assertEquals("OK", response.getStatus(),
                "Status should be OK");
        Assertions.assertEquals(200, response.getCode(),
                "Response code should be 200");

        Assertions.assertNotNull(response.getData(),
                "Address list should not be null");

        List<AddressData> addresses = response.getData();

        Assertions.assertFalse(addresses.isEmpty(),
                "Address list should not be empty");

        Assertions.assertTrue(
                addresses.size() <= expectedQty,
                String.format(
                        "Returned address size (%d) should be <= requested quantity (%d)",
                        addresses.size(), expectedQty
                )
        );

        addresses.forEach(AddressAssertion::assertValidAddress);
    }

    private static void assertValidAddress(AddressData address) {

        Assertions.assertNotNull(address, "Address object should not be null");

        Assertions.assertAll("Address basic fields",
                () -> Assertions.assertNotNull(address.getStreet(), "Street should not be null"),
                () -> Assertions.assertFalse(address.getStreet().isBlank(), "Street should not be blank"),

                () -> Assertions.assertNotNull(address.getCity(), "City should not be null"),
                () -> Assertions.assertFalse(address.getCity().isBlank(), "City should not be blank"),

                () -> Assertions.assertNotNull(address.getCountry(), "Country should not be null"),
                () -> Assertions.assertFalse(address.getCountry().isBlank(), "Country should not be blank")
        );
    }
}
