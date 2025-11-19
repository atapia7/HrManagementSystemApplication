package com.upc.hrsystem.application.Location.Query;

import com.upc.hrsystem.domain.entity.Location;
import com.upc.hrsystem.domain.repository.LocationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional()
@RequiredArgsConstructor
public class GetLocationQueryHandler {
    private final LocationRepository repository;

    public Optional<Location> findById(Long id) {
        return repository.findById(id);
    }

    public List<Location> findByCountry(String country) {
        return repository.findByCountry(country);
    }

    public List<Location> findByCityAndCountry(String city, String country){
        return repository.findByCityAndCountry(city, country);
    }
    public Optional<Location> findByPostalCode(String postalCode){
        return repository.findByPostalCode(postalCode);
    }
    public List<Location> findAll() {
        return repository.findAll();
    }
}
