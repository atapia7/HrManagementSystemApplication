package com.upc.hrsystem.infrastructure.DTOs.Location;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.Location;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class LocationResponse {
    Long id;
    String city;
    String state;
    String country;
    String address;
    String postalCode;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updateAt;
    public static LocationResponse from(Location location) {
        return LocationResponse.builder()
                .id(location.getId())
                .city(location.getCity())
                .state(location.getState())
                .country(location.getCountry())
                .address(location.getAddress())
                .postalCode(location.getPostalCode())
                .createAt(location.getCreatedAt())
                .updateAt(location.getUpdatedAt())
                .build();
    }
}