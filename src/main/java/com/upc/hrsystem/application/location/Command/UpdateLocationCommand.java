package com.upc.hrsystem.application.location.Command;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UpdateLocationCommand {
    Long locationId;
    String city;
    String state;
    String country;
    String address;
    String postalCode;
}
