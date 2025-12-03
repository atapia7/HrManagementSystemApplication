package com.upc.hrsystem.application.hiring.team;

import com.upc.hrsystem.application.hiring.team.Command.UpdateHiringTeamCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.HiringTeam;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.HiringTeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateHiringTeamCommandHandler {
    private final HiringTeamRepository repository;
    private final AppUserRepository userRepository;

    public void handle(UpdateHiringTeamCommand cmd) {
        HiringTeam team = repository.findById(cmd.getTeamId())
                .orElseThrow(() -> new IllegalArgumentException("Hiring team not found with id: " + cmd.getTeamId()));

        // Actualizar información básica
        team.update(
                cmd.getName(),
                cmd.getDescription(),
                cmd.getMaxMembers(),
                cmd.getContactEmail()
        );

        // Actualizar team lead si se proporciona
        if (cmd.getTeamLeadId() != null) {
            AppUser newLead = userRepository.findById(cmd.getTeamLeadId())
                    .orElseThrow(() -> new IllegalArgumentException("Team lead not found with id: " + cmd.getTeamLeadId()));
            team.setTeamLead(newLead);
        }

        // Activar/desactivar equipo
        if (cmd.getIsActive() != null) {
            if (cmd.getIsActive()) {
                team.activate();
            } else {
                team.deactivate();
            }
        }

        repository.save(team);
    }
}
