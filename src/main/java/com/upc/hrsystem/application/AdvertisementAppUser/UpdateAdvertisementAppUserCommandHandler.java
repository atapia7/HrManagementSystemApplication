package com.upc.hrsystem.application.AdvertisementAppUser;

import com.upc.hrsystem.application.AdvertisementAppUser.Command.UpdateAdvertisementAppUserCommand;
import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import com.upc.hrsystem.domain.repository.AdvertisementAppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateAdvertisementAppUserCommandHandler {
    private final AdvertisementAppUserRepository repository;

    public void handle(UpdateAdvertisementAppUserCommand cmd) {
        AdvertisementAppUser advertisementAppUser = repository.findById(cmd.getAdvertisementAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("AdvertisementAppUser not found"));

        advertisementAppUser.update(
                cmd.getStatus(),
                cmd.getMilitaryStatus(),
                cmd.getEndDate(),
                cmd.getWorkExperience(),
                cmd.getCvPath()
        );

        repository.save(advertisementAppUser);
    }
}

