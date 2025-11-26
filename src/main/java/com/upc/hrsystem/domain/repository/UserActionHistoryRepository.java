package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.UserActionHistory;

import java.util.List;
import java.util.Optional;

public interface UserActionHistoryRepository {
    UserActionHistory save(UserActionHistory userActionHistory);
    Optional<UserActionHistory> findById(Long id);
    List<UserActionHistory> findAll();
    void deleteById(Long id);
    List<UserActionHistory> findByUserId(Long userId);
    List<UserActionHistory> findByActionType(com.upc.hrsystem.domain.enums.UserActionType actionType);
    List<UserActionHistory> findByEntityType(String entityType);
}

