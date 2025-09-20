package com.dev.delta.services;

import com.dev.delta.entities.VIPGuest;
import com.dev.delta.repositories.VIPGuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VIPGuestService {
    @Autowired
    VIPGuestRepository vipGuestRepository;

    public List<VIPGuest> findAll() {
        return vipGuestRepository.findAll();
    }

    public VIPGuest save(VIPGuest entity) {
        return vipGuestRepository.save(entity);
    }

    public void delete(Long id) {
        vipGuestRepository.deleteById(id);
    }

    public VIPGuest findById(Long id) {
        return vipGuestRepository.findById(id).orElse(null);
    }
}
