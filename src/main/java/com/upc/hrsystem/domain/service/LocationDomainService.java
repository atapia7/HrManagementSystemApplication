package com.upc.hrsystem.domain.service;

import com.upc.hrsystem.domain.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationDomainService {

    private final LocationRepository repository;

    public void validateUniqueness(String postalCode) {
        // Si el código postal no es nulo y no está vacío, validamos
        if (postalCode != null && !postalCode.trim().isEmpty()) {
            if (repository.existsByPostalCode(postalCode)) {
                throw new IllegalArgumentException("Postal code already exists: " + postalCode);
            }
        }
    }

    public void validateAddressUniqueness(String city, String country, String address) {
        if (city == null || country == null || address == null) {
            return;
        }

        if (repository.existsByCityAndCountryAndAddress(city, country, address)) {
            throw new IllegalArgumentException("This exact address is already registered.");
        }
    }

    public void validateLocationUniqueness(String city, String country, String address, String postalCode) {
        validateUniqueness(postalCode);
        validateAddressUniqueness(city, country, address);
    }
}