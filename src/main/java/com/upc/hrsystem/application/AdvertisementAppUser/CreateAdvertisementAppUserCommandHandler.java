package com.upc.hrsystem.application.AdvertisementAppUser;

import com.upc.hrsystem.application.AdvertisementAppUser.Command.CreateAdvertisementAppUserCommand;
import com.upc.hrsystem.domain.entity.Advertisement;
import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AdvertisementAppUserRepository;
import com.upc.hrsystem.domain.repository.AdvertisementRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateAdvertisementAppUserCommandHandler {
    private final AdvertisementAppUserRepository repository;
    private final AdvertisementRepository advertisementRepository;
    private final AppUserRepository appUserRepository;

    public Long handle(CreateAdvertisementAppUserCommand cmd) {
        Advertisement advertisement = advertisementRepository.findById(cmd.getAdvertisementId())
                .orElseThrow(() -> new IllegalArgumentException("Advertisement not found with id: " + cmd.getAdvertisementId()));

        AppUser appUser = appUserRepository.findById(cmd.getAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("AppUser not found with id: " + cmd.getAppUserId()));

        AdvertisementAppUser advertisementAppUser = AdvertisementAppUser.create(
                advertisement,
                appUser,
                cmd.getStatus(),
                cmd.getMilitaryStatus(),
                cmd.getEndDate(),
                cmd.getWorkExperience(),
                cmd.getCvPath()
        );

        repository.save(advertisementAppUser);

        return advertisementAppUser.getId();
    }
}

