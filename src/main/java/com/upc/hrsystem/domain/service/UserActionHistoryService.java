package com.upc.hrsystem.domain.service;

import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.enums.UserActionType;

import java.util.List;

public interface UserActionHistoryService {

    void registerAction(Long userId,
                        UserActionType actionType,
                        String description,
                        String entityType,
                        Long entityId);

    List<UserActionHistory> findByUserId(Long userId);

    List<UserActionHistory> findAll();
}

