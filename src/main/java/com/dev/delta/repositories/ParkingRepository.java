package com.dev.delta.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dev.delta.entities.Parking;

public interface ParkingRepository extends JpaRepository<Parking, Long> {
}
