package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Parking;
import com.dev.delta.repositories.ParkingRepository;

@Component
public class ParkingDTO implements DTO {
    @Autowired
    ParkingRepository parkingRepository;

    @Override
    public void populate() {
        Parking parking = new Parking();
        parking.setSpotNumber("P1");
        parking.setStatus("Occupied");
        //parking.setVehicle("ABC-123");
        parkingRepository.save(parking);
    }
}
