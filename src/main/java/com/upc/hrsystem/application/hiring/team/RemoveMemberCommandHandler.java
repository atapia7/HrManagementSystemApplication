package com.upc.hrsystem.application.hiring.team;

import com.upc.hrsystem.application.hiring.team.Command.RemoveMemberCommand;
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
public class RemoveMemberCommandHandler {
    private final HiringTeamRepository repository;
    private final AppUserRepository userRepository;

    public void handle(RemoveMemberCommand cmd) {
        HiringTeam team = repository.findById(cmd.getTeamId())
                .orElseThrow(() -> new IllegalArgumentException("Hiring team not found with id: " + cmd.getTeamId()));

        AppUser user = userRepository.findById(cmd.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getUserId()));

        team.removeMember(user);

        repository.save(team);
    }
}
