package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.RoomCleaning;
import com.dev.delta.repositories.RoomCleaningRepository;

@Component
public class RoomCleaningDTO implements DTO {
    @Autowired
    RoomCleaningRepository roomCleaningRepository;

    @Override
    public void populate() {
        RoomCleaning cleaning = new RoomCleaning();
        //cleaning.setRoomNumber("101");
        cleaning.setStatus("Pending");
        //cleaning.setAssignedTo("John Doe");
        //cleaning.setDate("2025-08-17");
        roomCleaningRepository.save(cleaning);
    }
}
