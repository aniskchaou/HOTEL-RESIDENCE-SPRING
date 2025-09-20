package com.dev.delta.services;

import com.dev.delta.entities.Integrations;
import com.dev.delta.repositories.IntegrationsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IntegrationsService {
    @Autowired
    IntegrationsRepository integrationsRepository;

    public List<Integrations> findAll() {
        return integrationsRepository.findAll();
    }

    public Integrations save(Integrations entity) {
        return integrationsRepository.save(entity);
    }

    public void delete(Long id) {
        integrationsRepository.deleteById(id);
    }

    public Integrations findById(Long id) {
        return integrationsRepository.findById(id).orElse(null);
    }
}
