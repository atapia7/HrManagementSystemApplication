package com.upc.hrsystem.application.Location.Command;

import lombok.Builder;
import lombok.Value;


@Value
@Builder
public class CreateLocationCommand {
    String city;
    String state;
    String country;
    String address;
    String postalCode;
}