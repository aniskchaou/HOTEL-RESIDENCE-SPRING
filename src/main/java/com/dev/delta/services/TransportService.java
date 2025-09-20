package com.dev.delta.services;

import com.dev.delta.entities.Transport;
import com.dev.delta.repositories.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransportService {
    @Autowired
    TransportRepository transportRepository;

    public List<Transport> findAll() {
        return transportRepository.findAll();
    }

    public Transport save(Transport entity) {
        return transportRepository.save(entity);
    }

    public void delete(Long id) {
        transportRepository.deleteById(id);
    }

    public Transport findById(Long id) {
        return transportRepository.findById(id).orElse(null);
    }
}
