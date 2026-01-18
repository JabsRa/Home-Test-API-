package com.automation.api.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddressesResponse {

    private String status;
    private int code;
    private int total;
    private List<AddressData> data;
}
