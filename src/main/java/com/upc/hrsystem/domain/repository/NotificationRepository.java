package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Notification;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository {
    Notification save(Notification notification);
    Optional<Notification> findById(Long id);
    List<Notification> findAll();
    void deleteById(Long id);
    List<Notification> findByUserId(Long userId);
    List<Notification> findByIsRead(Boolean isRead);
    List<Notification> findByNotificationType(com.upc.hrsystem.domain.enums.NotificationType notificationType);
}