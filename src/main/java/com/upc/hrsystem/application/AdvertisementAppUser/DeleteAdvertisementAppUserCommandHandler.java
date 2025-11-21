package com.upc.hrsystem.application.AdvertisementAppUser;

import com.upc.hrsystem.application.AdvertisementAppUser.Command.DeleteAdvertisementAppUserCommand;
import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import com.upc.hrsystem.domain.repository.AdvertisementAppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteAdvertisementAppUserCommandHandler {
    private final AdvertisementAppUserRepository repository;

    public void handle(DeleteAdvertisementAppUserCommand cmd) {
        Application Application = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found"));

        repository.deleteById(cmd.getId());
    }
}

