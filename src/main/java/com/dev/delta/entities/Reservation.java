package com.dev.delta.entities;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String reservationCode;
    private LocalDate startDate;
    private LocalDate endDate;
    private int guests;
    private String status;
    @ManyToOne
    private Customer customer;
    @ManyToOne
    private Room room;
    // getters and setters
}
