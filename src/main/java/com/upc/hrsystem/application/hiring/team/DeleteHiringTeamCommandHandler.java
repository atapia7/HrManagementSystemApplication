package com.upc.hrsystem.application.hiring.team;

import com.upc.hrsystem.application.hiring.team.Command.DeleteHiringTeamCommand;
import com.upc.hrsystem.domain.repository.HiringTeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteHiringTeamCommandHandler {
    private final HiringTeamRepository repository;

    public void handle(DeleteHiringTeamCommand cmd) {
        if (!repository.findById(cmd.getTeamId()).isPresent()) {
            throw new IllegalArgumentException("Hiring team not found with id: " + cmd.getTeamId());
        }

        repository.deleteById(cmd.getTeamId());
    }
}
