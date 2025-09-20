package com.dev.delta.services;

import com.dev.delta.entities.LateCheckout;
import com.dev.delta.repositories.LateCheckoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LateCheckoutService {
    @Autowired
    LateCheckoutRepository lateCheckoutRepository;

    public List<LateCheckout> findAll() {
        return lateCheckoutRepository.findAll();
    }

    public LateCheckout save(LateCheckout entity) {
        return lateCheckoutRepository.save(entity);
    }

    public void delete(Long id) {
        lateCheckoutRepository.deleteById(id);
    }

    public LateCheckout findById(Long id) {
        return lateCheckoutRepository.findById(id).orElse(null);
    }
}
