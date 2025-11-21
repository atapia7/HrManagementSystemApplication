package com.upc.hrsystem.application.Advertisement;

import com.upc.hrsystem.application.Advertisement.Command.DeleteAdvertisementCommand;
import com.upc.hrsystem.domain.entity.Advertisement;
import com.upc.hrsystem.domain.repository.AdvertisementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteAdvertisementCommandHandler {
    private final AdvertisementRepository repository;

    public void handle(DeleteAdvertisementCommand cmd) {
        Advertisement advertisement = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("Advertisement not found"));

        if (advertisement.hasApplications()) {
            throw new IllegalStateException("Cannot delete advertisement with associated applications");
        }

        repository.deleteById(cmd.getId());
    }
}

