package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Conference;
import com.dev.delta.repositories.ConferenceRepository;

@Component
public class ConferenceDTO implements DTO {
    @Autowired
    ConferenceRepository conferenceRepository;

    @Override
    public void populate() {
        Conference conference = new Conference();
        conference.setName("Business Summit");
        conference.setStatus("Scheduled");
        //conference.setRoom("A1");
        conferenceRepository.save(conference);
    }
}
