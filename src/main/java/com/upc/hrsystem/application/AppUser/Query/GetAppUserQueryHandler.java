package com.upc.hrsystem.application.AppUser.Query;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetAppUserQueryHandler {
    private final AppUserRepository repository;

    @Transactional(readOnly = true)
    public Optional<AppUser> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<AppUser> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Transactional(readOnly = true)
    public Optional<AppUser> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    @Transactional(readOnly = true)
    public List<AppUser> findAll(AppUserFilter filter) {
        if (filter.getEmail() != null && filter.getEmail().equals("string")) {
            filter.setEmail("");
        }
        if (filter.getUsername() != null && filter.getUsername().equals("string")) {
            filter.setUsername("");
        }
        return repository.findAll(filter);
    }
}
