package com.dev.delta.services;

import com.dev.delta.entities.Support;
import com.dev.delta.repositories.SupportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupportService {
    @Autowired
    SupportRepository supportRepository;

    public List<Support> findAll() {
        return supportRepository.findAll();
    }

    public Support save(Support entity) {
        return supportRepository.save(entity);
    }

    public void delete(Long id) {
        supportRepository.deleteById(id);
    }

    public Support findById(Long id) {
        return supportRepository.findById(id).orElse(null);
    }
}
