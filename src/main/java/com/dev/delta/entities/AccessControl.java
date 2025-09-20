package com.dev.delta.entities;

import javax.persistence.*;

@Entity
public class AccessControl {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String keycardNumber;
    private String status;
    @ManyToOne
    private Room room;
    @ManyToOne
    private Customer customer;
    // getters and setters
}
