package com.dev.delta.entities;

import javax.persistence.*;

@Entity
public class ParkingSpot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String spotNumber;
    private String status;
    @ManyToOne
    private Customer reservedBy;
    // getters and setters
}
