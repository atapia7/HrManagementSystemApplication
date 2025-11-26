package com.upc.hrsystem.infrastructure.service;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.enums.Role;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.service.AdminUserService;
import com.upc.hrsystem.domain.enums.UserActionType;
import com.upc.hrsystem.domain.service.UserActionHistoryService;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserFilter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    private final AppUserRepository appUserRepository;
    private final UserActionHistoryService userActionHistoryService;

    public AdminUserServiceImpl(AppUserRepository appUserRepository,
                                UserActionHistoryService userActionHistoryService) {
        this.appUserRepository = appUserRepository;
        this.userActionHistoryService = userActionHistoryService;
    }

    @Override
    public AppUser createUser(AppUser user) {
        // Equivalente a setCreateAt / setStatus, adaptado a los campos reales
        if (user.getCreatedAt() == null) {
            user.setCreatedAt(LocalDateTime.now());
        }
        user.setUpdatedAt(LocalDateTime.now());
        user.setEnabled(true);

        AppUser saved = appUserRepository.save(user);

        userActionHistoryService.registerAction(
                saved.getId(),
                UserActionType.CREATED_USER,
                "Creó usuario " + saved.getUsername(),
                "AppUser",
                saved.getId()
        );

        return saved;
    }

    @Override
    public AppUser updateUser(Long id, AppUser updated) {
        AppUser existing = appUserRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setPhoneNumber(updated.getPhoneNumber());

        // Equivalente a setRole(updated.getRole()):
        // dejamos al usuario con los mismos roles que trae "updated"
        if (updated.getRoles() != null && !updated.getRoles().isEmpty()) {
            existing.getRoles().clear();
            existing.getRoles().addAll(updated.getRoles());
        }

        existing.setUpdatedAt(LocalDateTime.now());

        AppUser saved = appUserRepository.save(existing);

        userActionHistoryService.registerAction(
                saved.getId(),
                UserActionType.UPDATED_USER,
                "Actualizó usuario " + saved.getUsername(),
                "AppUser",
                saved.getId()
        );

        return saved;
    }

    @Override
    public void changeUserRole(Long id, Role newRole) {
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        // Equivalente a setRole(newRole): dejamos solo ese rol
        user.getRoles().clear();
        user.getRoles().add(newRole);

        user.setUpdatedAt(LocalDateTime.now());
        appUserRepository.save(user);

        userActionHistoryService.registerAction(
                user.getId(),
                UserActionType.UPDATED_USER,
                "Cambió rol a " + newRole,
                "AppUser",
                user.getId()
        );
    }

    @Override
    public void activateUser(Long id) {
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        user.activate(); // ya marca enabled y updatedAt internamente
        appUserRepository.save(user);
    }

    @Override
    public void deactivateUser(Long id) {
        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        user.deactivate(); // idem
        appUserRepository.save(user);
    }

    @Override
    public List<AppUser> findAll() {
        // El repositorio exige un AppUserFilter, así que usamos uno vacío (misma lógica: traer todos)
        return appUserRepository.findAll(new AppUserFilter());
    }

    @Override
    public AppUser findById(Long id) {
        return appUserRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
    }
}
