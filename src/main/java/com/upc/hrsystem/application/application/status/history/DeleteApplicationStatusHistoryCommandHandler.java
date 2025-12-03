package com.upc.hrsystem.application.application.status.history;

import com.upc.hrsystem.application.application.status.history.Command.DeleteApplicationStatusHistoryCommand;
import com.upc.hrsystem.domain.repository.ApplicationStatusHistoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteApplicationStatusHistoryCommandHandler {

    private final ApplicationStatusHistoryRepository statusHistoryRepository;

    @Transactional
    public void handle(DeleteApplicationStatusHistoryCommand command) {
        if (!statusHistoryRepository.existsById(command.getId())) {
            throw new IllegalArgumentException(
                    "ApplicationStatusHistory with id " + command.getId() + " not found");
        }
        statusHistoryRepository.deleteById(command.getId());
    }
}
