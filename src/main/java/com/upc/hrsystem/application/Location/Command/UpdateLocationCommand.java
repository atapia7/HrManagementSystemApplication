package com.upc.hrsystem.application.Location.Command;

import com.upc.hrsystem.domain.enums.Gender;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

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
