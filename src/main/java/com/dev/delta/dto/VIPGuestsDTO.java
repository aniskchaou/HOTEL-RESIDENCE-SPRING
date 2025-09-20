package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.VIPGuest;
import com.dev.delta.repositories.VIPGuestRepository;

@Component
public class VIPGuestsDTO implements DTO {
    @Autowired
    VIPGuestRepository vipGuestRepository;

    @Override
    public void populate() {
        VIPGuest guest = new VIPGuest();
        guest.setName("VIP John");
        guest.setRoom("301");
        guest.setStatus("Active");
        vipGuestRepository.save(guest);
    }
}
