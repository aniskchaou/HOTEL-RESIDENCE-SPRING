package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Transport;
import com.dev.delta.repositories.TransportRepository;

@Component
public class TransportDTO implements DTO {
    @Autowired
    TransportRepository transportRepository;

    @Override
    public void populate() {
        Transport transport = new Transport();
        transport.setType("Shuttle");
        transport.setStatus("Available");
        //transport.setDriver("Alex");
        transportRepository.save(transport);
    }
}
