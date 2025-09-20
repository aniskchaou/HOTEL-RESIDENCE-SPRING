package com.dev.delta.services;

import com.dev.delta.entities.RoomCleaning;
import com.dev.delta.repositories.RoomCleaningRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomCleaningService {
    @Autowired
    RoomCleaningRepository roomCleaningRepository;

    public List<RoomCleaning> findAll() {
        return roomCleaningRepository.findAll();
    }

    public RoomCleaning save(RoomCleaning entity) {
        return roomCleaningRepository.save(entity);
    }

    public void delete(Long id) {
        roomCleaningRepository.deleteById(id);
    }

    public RoomCleaning findById(Long id) {
        return roomCleaningRepository.findById(id).orElse(null);
    }
}
