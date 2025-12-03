package com.upc.hrsystem.application.app.user;

import com.upc.hrsystem.application.app.user.Command.DeleteAppUserCommand;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteAppUserCommandHandler {
    private final AppUserRepository repository;

    public void handle(DeleteAppUserCommand cmd) {
        if (!repository.findById(cmd.getUserId()).isPresent()) {
            throw new IllegalArgumentException("User not found with id: " + cmd.getUserId());
        }

        repository.deleteById(cmd.getUserId());
    }
}
