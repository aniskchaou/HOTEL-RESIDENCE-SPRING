package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.LateCheckout;
import com.dev.delta.repositories.LateCheckoutRepository;

@Component
public class LateCheckoutDTO implements DTO {
    @Autowired
    LateCheckoutRepository lateCheckoutRepository;

    @Override
    public void populate() {
        LateCheckout checkout = new LateCheckout();
//        checkout.setRoomNumber("202");
//        checkout.setGuestName("Jane Smith");
//        checkout.setCheckoutTime("18:00");
//
       checkout.setStatus("Approved");
        lateCheckoutRepository.save(checkout);
    }
}
