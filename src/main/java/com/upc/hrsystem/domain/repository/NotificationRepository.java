package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Notification;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository {

    void save(Notification notification);
    void delete(Notification notification);
}