package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Integrations;
import com.dev.delta.repositories.IntegrationsRepository;

@Component
public class IntegrationsDTO implements DTO {
    @Autowired
    IntegrationsRepository integrationsRepository;

    @Override
    public void populate() {
        Integrations integration = new Integrations();
//        integration.setName("Booking.com");
//        integration.setType("Channel Manager");
        integration.setStatus("Connected");
        integrationsRepository.save(integration);
    }
}
