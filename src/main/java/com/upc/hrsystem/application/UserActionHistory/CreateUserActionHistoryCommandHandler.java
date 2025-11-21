package com.upc.hrsystem.application.UserActionHistory;

import com.upc.hrsystem.application.UserActionHistory.Command.CreateUserActionHistoryCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.UserActionHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateUserActionHistoryCommandHandler {
    private final UserActionHistoryRepository repository;
    private final AppUserRepository appUserRepository;

    public Long handle(CreateUserActionHistoryCommand cmd) {
        AppUser user = appUserRepository.findById(cmd.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getUserId()));

        UserActionHistory history = UserActionHistory.create(
                user,
                cmd.getActionType(),
                cmd.getEntityType(),
                cmd.getEntityId(),
                cmd.getDescription(),
                cmd.getOldValues(),
                cmd.getNewValues(),
                cmd.getActionDate(),
                cmd.getIpAddress()
        );

        repository.save(history);

        return history.getId();
    }
}

