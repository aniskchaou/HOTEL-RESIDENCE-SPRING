package com.dev.delta.services;

import com.dev.delta.entities.Analytics;
import com.dev.delta.repositories.AnalyticsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {
    @Autowired
    AnalyticsRepository analyticsRepository;

    public List<Analytics> findAll() {
        return analyticsRepository.findAll();
    }

    public Analytics save(Analytics entity) {
        return analyticsRepository.save(entity);
    }

    public void delete(Long id) {
        analyticsRepository.deleteById(id);
    }

    public Analytics findById(Long id) {
        return analyticsRepository.findById(id).orElse(null);
    }
}
