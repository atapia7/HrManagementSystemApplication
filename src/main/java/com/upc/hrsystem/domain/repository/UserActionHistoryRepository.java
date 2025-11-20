package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.UserActionHistory;

import java.util.List;

public interface UserActionHistoryRepository {

    UserActionHistory save(UserActionHistory history);

    List<UserActionHistory> findByUserId(Long userId);

    List<UserActionHistory> findAll();
}
