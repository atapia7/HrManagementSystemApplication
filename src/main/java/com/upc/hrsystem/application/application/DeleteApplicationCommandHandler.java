package com.upc.hrsystem.application.application;

import com.upc.hrsystem.application.application.Command.DeleteApplicationCommand;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteApplicationCommandHandler {
    private final ApplicationRepository repository;

    public void handle(DeleteApplicationCommand cmd) {
        if (!repository.findById(cmd.getApplicationId()).isPresent()) {
            throw new IllegalArgumentException("Application not found with id: " + cmd.getApplicationId());
        }

        repository.deleteById(cmd.getApplicationId());
    }
}
