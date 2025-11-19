package com.upc.hrsystem.infrastructure.persistence.repository; // O .persistence

import com.upc.hrsystem.domain.entity.Location;
import com.upc.hrsystem.domain.repository.LocationRepository; // 1. Implementa la interfaz de DOMINIO
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaLocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LocationRepositoryImpl implements LocationRepository {

    private final JpaLocationRepository jpaRepository;

    @Override
    public Location save(Location location) {
        return jpaRepository.save(location);
    }

    @Override
    public Optional<Location> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Location> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
    @Override
    public boolean existsByPostalCode(String postalCode) {
        return jpaRepository.existsByPostalCode(postalCode);
    }

    @Override
    public boolean existsByCountry(String country) {
        var valid =jpaRepository.findByCountry(country);
        if(valid != null){
            return true;
        }
        return false;
    }

    @Override
    public boolean existsByCityAndCountryAndAddress(String city, String country, String address) {
        boolean valid = jpaRepository.existsByCityAndCountryAndAddress(city, country,address);
        if(valid){
            return true;
        }
        return false;
    }

    @Override
    public List<Location> findByCountry(String country) {
        return jpaRepository.findByCountry(country);
    }

    @Override
    public List<Location> findByCityAndCountry(String city, String country) {
        return jpaRepository.findByCityAndCountry(city, country);
    }

    @Override
    public Optional<Location> findByPostalCode(String postalCode) {
        return jpaRepository.findByPostalCode(postalCode);
    }
}