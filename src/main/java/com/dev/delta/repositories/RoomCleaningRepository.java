package com.dev.delta.repositories;

import com.dev.delta.entities.RoomCleaning;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomCleaningRepository extends JpaRepository<RoomCleaning, Long> {
}
