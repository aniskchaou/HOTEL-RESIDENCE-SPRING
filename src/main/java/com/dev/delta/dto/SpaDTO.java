package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Spa;
import com.dev.delta.repositories.SpaRepository;

@Component
public class SpaDTO implements DTO {
    @Autowired
    SpaRepository spaRepository;

    @Override
    public void populate() {
        Spa spa = new Spa();
        //spa.setService("Massage");
        spa.setStatus("Available");
        spa.setStaff("Linda");
        spaRepository.save(spa);
    }
}
