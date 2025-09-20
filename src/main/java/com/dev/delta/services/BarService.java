package com.dev.delta.services;

import com.dev.delta.entities.Bar;
import com.dev.delta.repositories.BarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarService {
    @Autowired
    BarRepository barRepository;

    public List<Bar> findAll() {
        return barRepository.findAll();
    }

    public Bar save(Bar entity) {
        return barRepository.save(entity);
    }

    public void delete(Long id) {
        barRepository.deleteById(id);
    }

    public Bar findById(Long id) {
        return barRepository.findById(id).orElse(null);
    }
}
