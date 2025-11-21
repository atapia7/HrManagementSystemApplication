package com.upc.hrsystem.application.UserActionHistory;

import com.upc.hrsystem.application.UserActionHistory.Command.DeleteUserActionHistoryCommand;
import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.repository.UserActionHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteUserActionHistoryCommandHandler {
    private final UserActionHistoryRepository repository;

    public void handle(DeleteUserActionHistoryCommand cmd) {
        UserActionHistory history = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("UserActionHistory not found"));

        repository.deleteById(cmd.getId());
    }
}

