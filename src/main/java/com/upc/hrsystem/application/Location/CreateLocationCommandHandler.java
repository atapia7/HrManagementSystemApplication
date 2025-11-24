package com.upc.hrsystem.application.Location;

import com.upc.hrsystem.application.Location.Command.CreateLocationCommand;
import com.upc.hrsystem.domain.entity.Location;
import com.upc.hrsystem.domain.repository.LocationRepository;
import com.upc.hrsystem.domain.validator.LocationValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateLocationCommandHandler {
    private final LocationRepository repository;
    private final LocationValidator domainService;

    public Long handle(CreateLocationCommand cmd) {

        domainService.validateLocationUniqueness(cmd.getCity(),cmd.getCountry(),cmd.getAddress(),cmd.getPostalCode());

        Location location = Location.create(
                cmd.getCity(),
                cmd.getState(),
                cmd.getCountry(),
                cmd.getAddress(),
                cmd.getPostalCode()
        );

        repository.save(location);

        return location.getId();
    }
}