package com.dev.delta.entities;

import javax.persistence.*;

@Entity
public class WeatherAlert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String alertType;
    private String description;
    private String severity;
    private String status;
    // getters and setters
}
