package com.dev.delta.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @Autowired
    private com.dev.delta.repositories.NotificationRepository notificationRepository;

    public java.util.List<com.dev.delta.entities.Notification> findAll() {
        return notificationRepository.findAll();
    }

    public com.dev.delta.entities.Notification findById(Long id) {
        return notificationRepository.findById(id).orElse(null);
    }

    public com.dev.delta.entities.Notification save(com.dev.delta.entities.Notification notification) {
        return notificationRepository.save(notification);
    }

    public com.dev.delta.entities.Notification update(Long id, com.dev.delta.entities.Notification notification) {
        notification.setId(id);
        return notificationRepository.save(notification);
    }

    public void delete(Long id) {
        notificationRepository.deleteById(id);
    }
}
