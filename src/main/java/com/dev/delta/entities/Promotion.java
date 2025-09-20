package com.dev.delta.entities;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class Promotion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code;
    private String description;
    private double discount;
    private LocalDate startDate;
    private LocalDate endDate;
    // getters and setters
}
