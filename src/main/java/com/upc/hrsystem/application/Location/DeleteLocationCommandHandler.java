package com.upc.hrsystem.application.Location;

import com.upc.hrsystem.application.Location.Command.DeleteLocationCommand;
import com.upc.hrsystem.application.Location.Command.UpdateLocationCommand;
import com.upc.hrsystem.domain.entity.Location;
import com.upc.hrsystem.domain.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteLocationCommandHandler {
    private final LocationRepository repository;

    public void handle(DeleteLocationCommand cmd) {
        Location location = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("Location not found"));

        if (location.hasAdvertisements()) {
            throw new IllegalStateException("Cannot delete location with associated advertisements");
        }

        repository.deleteById(cmd.getId());
    }
}