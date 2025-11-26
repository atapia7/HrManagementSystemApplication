package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.repository.UserActionHistoryRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaUserActionHistoryRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserActionHistoryRepositoryImpl implements UserActionHistoryRepository {

    private final JpaUserActionHistoryRepository jpaRepository;


    @Override
    public UserActionHistory save(UserActionHistory userActionHistory) {
        return jpaRepository.save(userActionHistory);
    }

    @Override
    public Optional<UserActionHistory> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<UserActionHistory> findAll() {
        return jpaRepository.findAll();
    }


    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<UserActionHistory> findByUserId(Long userId) {
        return jpaRepository.findByUserId(userId);
    }

    @Override
    public List<UserActionHistory> findByActionType(com.upc.hrsystem.domain.enums.UserActionType actionType) {
        return jpaRepository.findByActionType(actionType);
    }

    @Override
    public List<UserActionHistory> findByEntityType(String entityType) {
        return jpaRepository.findByEntityType(entityType);
    }
}

