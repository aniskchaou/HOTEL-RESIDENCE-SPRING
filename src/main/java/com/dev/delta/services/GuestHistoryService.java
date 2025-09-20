package com.dev.delta.services;

import com.dev.delta.entities.GuestHistory;
import com.dev.delta.repositories.GuestHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestHistoryService {
    @Autowired
    GuestHistoryRepository guestHistoryRepository;

    public List<GuestHistory> findAll() {
        return guestHistoryRepository.findAll();
    }

    public GuestHistory save(GuestHistory entity) {
        return guestHistoryRepository.save(entity);
    }

    public void delete(Long id) {
        guestHistoryRepository.deleteById(id);
    }

    public GuestHistory findById(Long id) {
        return guestHistoryRepository.findById(id).orElse(null);
    }
}
