package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Maintenance;
import com.dev.delta.repositories.MaintenanceRepository;

@Component
public class MaintenanceDTO implements DTO {
    @Autowired
    MaintenanceRepository maintenanceRepository;

    @Override
    public void populate() {
        Maintenance maintenance = new Maintenance();
        //maintenance.setTask("Fix AC");
        maintenance.setStatus("Pending");
        //maintenance.setAssignedTo("Technician Mike");
        maintenanceRepository.save(maintenance);
    }
}
