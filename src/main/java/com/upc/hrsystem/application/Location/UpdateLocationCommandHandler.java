package com.upc.hrsystem.application.Location;

import com.upc.hrsystem.application.Location.Command.UpdateLocationCommand;
import com.upc.hrsystem.domain.entity.Location;
import com.upc.hrsystem.domain.repository.LocationRepository;
import com.upc.hrsystem.domain.service.LocationDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateLocationCommandHandler {
    private final LocationRepository repository;
    private final LocationDomainService domainService;

    public void handle(UpdateLocationCommand cmd) {
        Location location = repository.findById(cmd.getLocationId())
                .orElseThrow(() -> new IllegalArgumentException("Location not found"));

        domainService.validateLocationUniqueness(cmd.getCity(),cmd.getCountry(),cmd.getAddress(),cmd.getPostalCode());

        location.update(
                cmd.getCity(),
                cmd.getState(),
                cmd.getCountry(),
                cmd.getAddress(),
                cmd.getPostalCode()
        );

        repository.save(location);
    }
}
