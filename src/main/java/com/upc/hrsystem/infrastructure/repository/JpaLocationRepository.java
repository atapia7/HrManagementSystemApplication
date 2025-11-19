package com.upc.hrsystem.infrastructure.repository;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaLocationRepository extends JpaRepository<Location, Long> {

        List<Location> findByCountry(String country);

        List<Location> findByCityAndCountry(String city, String country);

        Optional<Location> findByPostalCode(String postalCode);

        boolean existsByPostalCode(String postalCode);

//        @Query("SELECT loc From Location  loc where loc.city = :city and loc.country = :country and loc.address = :address ")
        @Query("SELECT CASE WHEN COUNT(loc) > 0 THEN TRUE ELSE FALSE END FROM Location loc WHERE loc.city = :city AND loc.country = :country AND loc.address = :address")
        boolean existsByCityAndCountryAndAddress(@Param("city") String city,
                                                 @Param("country") String country,
                                                 @Param("address") String address);
}
