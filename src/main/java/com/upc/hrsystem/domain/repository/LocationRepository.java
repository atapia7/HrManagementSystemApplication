package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Location;

import java.util.List;
import java.util.Optional;

public interface LocationRepository {

        Location save(Location location);
        Optional<Location> findById(Long id);
        List<Location> findAll();
        void deleteById(Long id);

        List<Location> findByCountry(String country);

        List<Location> findByCityAndCountry(String city, String country);

        Optional<Location> findByPostalCode(String postalCode);
        Boolean existsByPostalCode(String postalCode);
        Boolean existsByCountry(String country);
        Boolean existsByCityAndCountryAndAddress(String city, String country, String address);
}
