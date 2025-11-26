package com.upc.hrsystem.infrastructure.service;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.enums.UserActionType;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.UserActionHistoryRepository;
import com.upc.hrsystem.domain.service.UserActionHistoryService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserActionHistoryServiceImpl implements UserActionHistoryService {

    private final UserActionHistoryRepository historyRepository;
    private final AppUserRepository appUserRepository;

    public UserActionHistoryServiceImpl(UserActionHistoryRepository historyRepository,
                                        AppUserRepository appUserRepository) {
        this.historyRepository = historyRepository;
        this.appUserRepository = appUserRepository;
    }

    @Override
    public void registerAction(Long userId,
                               UserActionType actionType,
                               String description,
                               String entityType,
                               Long entityId) {

        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + userId));

        UserActionHistory history = UserActionHistory.builder()
                .user(user)
                .actionType(actionType)
                .entityType(entityType)
                .entityId(entityId)
                .description(description)
                .actionDate(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .build();

        historyRepository.save(history);
    }

    @Override
    public List<UserActionHistory> findByUserId(Long userId) {
        return historyRepository.findByUserId(userId);
    }

    @Override
    public List<UserActionHistory> findAll() {
        return historyRepository.findAll();
    }
}

