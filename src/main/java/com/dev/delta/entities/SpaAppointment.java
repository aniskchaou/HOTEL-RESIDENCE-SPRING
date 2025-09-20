package com.dev.delta.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SpaAppointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String serviceType;
    private LocalDateTime appointmentDate;
    private String status;
    @ManyToOne
    private Customer customer;
    // getters and setters
}
