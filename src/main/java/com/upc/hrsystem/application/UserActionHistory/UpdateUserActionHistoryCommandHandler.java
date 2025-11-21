package com.upc.hrsystem.application.UserActionHistory;

import com.upc.hrsystem.application.UserActionHistory.Command.UpdateUserActionHistoryCommand;
import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.repository.UserActionHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateUserActionHistoryCommandHandler {
    private final UserActionHistoryRepository repository;

    public void handle(UpdateUserActionHistoryCommand cmd) {
        UserActionHistory history = repository.findById(cmd.getUserActionHistoryId())
                .orElseThrow(() -> new IllegalArgumentException("UserActionHistory not found"));

        history.update(
                cmd.getDescription(),
                cmd.getOldValues(),
                cmd.getNewValues(),
                cmd.getIpAddress()
        );

        repository.save(history);
    }
}

