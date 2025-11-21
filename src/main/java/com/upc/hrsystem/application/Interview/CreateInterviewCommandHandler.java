package com.upc.hrsystem.application.Interview;

import com.upc.hrsystem.application.Interview.Command.CreateInterviewCommand;
import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.repository.AdvertisementAppUserRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.InterviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateInterviewCommandHandler {
    private final InterviewRepository repository;
    private final AdvertisementAppUserRepository advertisementAppUserRepository;
    private final AppUserRepository appUserRepository;

    public Long handle(CreateInterviewCommand cmd) {
        AdvertisementAppUser advertisementAppUser = advertisementAppUserRepository.findById(cmd.getAdvertisementAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("AdvertisementAppUser not found with id: " + cmd.getAdvertisementAppUserId()));

        AppUser interviewer = appUserRepository.findById(cmd.getInterviewerId())
                .orElseThrow(() -> new IllegalArgumentException("Interviewer not found with id: " + cmd.getInterviewerId()));

        Interview interview = Interview.create(
                advertisementAppUser,
                cmd.getScheduledDate(),
                interviewer,
                cmd.getLocation(),
                cmd.getInterviewType(),
                cmd.getNotes()
        );

        repository.save(interview);

        return interview.getId();
    }
}

