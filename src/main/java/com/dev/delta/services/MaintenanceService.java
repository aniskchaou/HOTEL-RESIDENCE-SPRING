package com.dev.delta.services;

import com.dev.delta.entities.Maintenance;
import com.dev.delta.repositories.MaintenanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintenanceService {
    @Autowired
    MaintenanceRepository maintenanceRepository;

    public List<Maintenance> findAll() {
        return maintenanceRepository.findAll();
    }

    public Maintenance save(Maintenance entity) {
        return maintenanceRepository.save(entity);
    }

    public void delete(Long id) {
        maintenanceRepository.deleteById(id);
    }

    public Maintenance findById(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }
}
