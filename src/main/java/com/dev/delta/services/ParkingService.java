package com.dev.delta.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ParkingService {
    @Autowired
    private com.dev.delta.repositories.ParkingRepository parkingRepository;

    public java.util.List<com.dev.delta.entities.Parking> findAll() {
        return parkingRepository.findAll();
    }

    public com.dev.delta.entities.Parking findById(Long id) {
        return parkingRepository.findById(id).orElse(null);
    }

    public com.dev.delta.entities.Parking save(com.dev.delta.entities.Parking parking) {
        return parkingRepository.save(parking);
    }

    public com.dev.delta.entities.Parking update(Long id, com.dev.delta.entities.Parking parking) {
        parking.setId(id);
        return parkingRepository.save(parking);
    }

    public void delete(Long id) {
        parkingRepository.deleteById(id);
    }
}
