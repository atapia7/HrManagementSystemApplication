package com.upc.hrsystem.application.AppUser;

import com.upc.hrsystem.application.AppUser.Command.UpdateAppUserCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.utility.Email;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class UpdateAppUserCommandHandler {
    private final AppUserRepository repository;

    public void handle(UpdateAppUserCommand cmd) {
        AppUser user = repository.findById(cmd.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getUserId()));

        log.debug("Updating user id={} currentUsername={} currentEmail={}", user.getId(), user.getUsername(), user.getEmail());

        String newUsernameToApply = null;

        // Actualizar campos básicos
        if (cmd.getFirstName() != null) {
            user.setFirstName(cmd.getFirstName());
        }
        if (cmd.getLastName() != null) {
            user.setLastName(cmd.getLastName());
        }
        if (cmd.getPhoneNumber() != null) {
            user.setPhoneNumber(cmd.getPhoneNumber());
        }
        if (cmd.getGender() != null) {
            user.setGender(cmd.getGender());
        }
        if (cmd.getBirthDate() != null) {
            user.setBirthDate(cmd.getBirthDate());
        }
        if (cmd.getAddress() != null) {
            user.setAddress(cmd.getAddress());
        }
        if (cmd.getIdentificationNumber() != null) {
            user.setIdentificationNumber(cmd.getIdentificationNumber());
        }
        if (cmd.getBio() != null) {
            user.setBio(cmd.getBio());
        }
        if (cmd.getProfilePicturePath() != null) {
            user.setProfilePicturePath(cmd.getProfilePicturePath());
        }

        // Actualizar email y sincronizar username con el email (username = email)
        if (cmd.getEmail() != null && !cmd.getEmail().isBlank()) {
            String newEmail = cmd.getEmail();
            log.debug("Updating email for user id={} from={} to={}", user.getId(), user.getEmail(), newEmail);

            // Validar unicidad del email como username
            repository.findByUsername(newEmail).ifPresent(existing -> {
                if (!existing.getId().equals(user.getId())) {
                    throw new IllegalArgumentException("Username derived from email already in use");
                }
            });

            user.setEmail(Email.validate(newEmail));
            // Sincronizar username = email
            newUsernameToApply = newEmail;
            log.debug("Will sync username to email for user id={}", user.getId());
        }

        // Actualizar roles si se proporcionan
        if (cmd.getRoles() != null && !cmd.getRoles().isEmpty()) {
            user.setRoles(cmd.getRoles());
        }

        // Activar/desactivar usuario
        if (cmd.getEnabled() != null) {
            user.setEnabled(cmd.getEnabled());
        }

        user.setUpdatedAt(LocalDateTime.now());
        repository.save(user);

        // Siempre forzamos update del username si hubo cambio de email
        if (newUsernameToApply != null) {
            log.debug("Forcing update of username to {} for user id={}", newUsernameToApply, user.getId());
            int updated = repository.updateUsernameById(user.getId(), newUsernameToApply);
            log.debug("updateUsernameById result={} for user id={}", updated, user.getId());
        }

        // Log final para verificar cambios
        repository.findById(user.getId()).ifPresent(updated ->
                log.debug("After save user id={} username={} email={}", updated.getId(), updated.getUsername(), updated.getEmail())
        );
    }
}
