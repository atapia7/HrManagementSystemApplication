package com.upc.hrsystem.application.HiringTeam.Query;

import com.upc.hrsystem.domain.entity.HiringTeam;
import com.upc.hrsystem.domain.repository.HiringTeamRepository;
import com.upc.hrsystem.infrastructure.DTOs.HiringTeam.HiringTeamFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetHiringTeamQueryHandler {
    private final HiringTeamRepository repository;

    @Transactional(readOnly = true)
    public Optional<HiringTeam> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<HiringTeam> findByName(String name) {
        return repository.findByName(name);
    }

    @Transactional(readOnly = true)
    public List<HiringTeam> findByIsActive(boolean isActive) {
        return repository.findByIsActive(isActive);
    }

    @Transactional(readOnly = true)
    public List<HiringTeam> findAll(HiringTeamFilter filter) {
        if (filter.getName() != null && filter.getName().equals("string")) {
            filter.setName("");
        }
        return repository.findAll(filter);
    }
}
