package com.dev.delta.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TransportBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String transportType;
    private String provider;
    private LocalDateTime pickupDateTime;
    private String status;
    @ManyToOne
    private Customer customer;
    // getters and setters
}
