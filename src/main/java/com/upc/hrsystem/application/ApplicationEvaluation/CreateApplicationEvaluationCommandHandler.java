package com.upc.hrsystem.application.ApplicationEvaluation;

import com.upc.hrsystem.application.ApplicationEvaluation.Command.CreateApplicationEvaluationCommand;
import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import com.upc.hrsystem.domain.repository.AdvertisementAppUserRepository;
import com.upc.hrsystem.domain.repository.ApplicationEvaluationRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateApplicationEvaluationCommandHandler {
    private final ApplicationEvaluationRepository repository;
    private final AdvertisementAppUserRepository advertisementAppUserRepository;
    private final AppUserRepository appUserRepository;

    public Long handle(CreateApplicationEvaluationCommand cmd) {
        AdvertisementAppUser advertisementAppUser = advertisementAppUserRepository.findById(cmd.getAdvertisementAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("AdvertisementAppUser not found with id: " + cmd.getAdvertisementAppUserId()));

        AppUser evaluator = appUserRepository.findById(cmd.getEvaluatorId())
                .orElseThrow(() -> new IllegalArgumentException("Evaluator not found with id: " + cmd.getEvaluatorId()));

        ApplicationEvaluation evaluation = ApplicationEvaluation.create(
                advertisementAppUser,
                evaluator,
                cmd.getRating(),
                cmd.getComments(),
                cmd.getEvaluationDate(),
                cmd.getEvaluationType()
        );

        repository.save(evaluation);

        return evaluation.getId();
    }
}

