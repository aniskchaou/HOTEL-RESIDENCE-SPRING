package com.dev.delta.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.dev.delta.entities.Bar;
import com.dev.delta.repositories.BarRepository;

@Component
public class BarDTO implements DTO {
    @Autowired
    BarRepository barRepository;

    @Override
    public void populate() {
        Bar bar = new Bar();
        bar.setName("Lobby Bar");
        bar.setStatus("Open");
        //bar.setManager("Anna");
        barRepository.save(bar);
    }
}
