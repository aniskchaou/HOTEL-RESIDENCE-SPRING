package com.dev.delta.services;

import com.dev.delta.entities.Spa;
import com.dev.delta.repositories.SpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpaService {
    @Autowired
    SpaRepository spaRepository;

    public List<Spa> findAll() {
        return spaRepository.findAll();
    }

    public Spa save(Spa entity) {
        return spaRepository.save(entity);
    }

    public void delete(Long id) {
        spaRepository.deleteById(id);
    }

    public Spa findById(Long id) {
        return spaRepository.findById(id).orElse(null);
    }
}
