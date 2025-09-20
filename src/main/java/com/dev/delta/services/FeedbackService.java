package com.dev.delta.services;

import com.dev.delta.entities.Feedback;
import com.dev.delta.repositories.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {
    @Autowired
    FeedbackRepository feedbackRepository;

    public List<Feedback> findAll() {
        return feedbackRepository.findAll();
    }

    public Feedback save(Feedback entity) {
        return feedbackRepository.save(entity);
    }

    public void delete(Long id) {
        feedbackRepository.deleteById(id);
    }

    public Feedback findById(Long id) {
        return feedbackRepository.findById(id).orElse(null);
    }
}
