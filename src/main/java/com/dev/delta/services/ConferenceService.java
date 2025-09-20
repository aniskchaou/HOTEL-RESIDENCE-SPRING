package com.dev.delta.services;

import com.dev.delta.entities.Conference;
import com.dev.delta.repositories.ConferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferenceService {
    @Autowired
    ConferenceRepository conferenceRepository;

    public List<Conference> findAll() {
        return conferenceRepository.findAll();
    }

    public Conference save(Conference entity) {
        return conferenceRepository.save(entity);
    }

    public void delete(Long id) {
        conferenceRepository.deleteById(id);
    }

    public Conference findById(Long id) {
        return conferenceRepository.findById(id).orElse(null);
    }
}
