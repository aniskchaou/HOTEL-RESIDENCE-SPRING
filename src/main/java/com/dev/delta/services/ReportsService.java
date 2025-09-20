package com.dev.delta.services;

import com.dev.delta.entities.Reports;
import com.dev.delta.repositories.ReportsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportsService {
    @Autowired
    ReportsRepository reportsRepository;

    public List<Reports> findAll() {
        return reportsRepository.findAll();
    }

    public Reports save(Reports entity) {
        return reportsRepository.save(entity);
    }

    public void delete(Long id) {
        reportsRepository.deleteById(id);
    }

    public Reports findById(Long id) {
        return reportsRepository.findById(id).orElse(null);
    }
}
