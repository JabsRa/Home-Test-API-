package com.automation.api.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PersonData {

    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private String birthday;
    private String gender;
}
