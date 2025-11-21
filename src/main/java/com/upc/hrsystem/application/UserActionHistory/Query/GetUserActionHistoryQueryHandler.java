package com.upc.hrsystem.application.UserActionHistory.Query;

import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.repository.UserActionHistoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetUserActionHistoryQueryHandler {
    private final UserActionHistoryRepository repository;

    public Optional<UserActionHistory> findById(Long id) {
        return repository.findById(id);
    }

    public List<UserActionHistory> findAll() {
        return repository.findAll();
    }

    public List<UserActionHistory> findByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    public List<UserActionHistory> findByActionType(com.upc.hrsystem.domain.enums.UserActionType actionType) {
        return repository.findByActionType(actionType);
    }

    public List<UserActionHistory> findByEntityType(String entityType) {
        return repository.findByEntityType(entityType);
    }
}

