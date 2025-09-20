package com.dev.delta.entities;

import javax.persistence.*;

@Entity
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String deviceType;
    private String serialNumber;
    private String status;
    @ManyToOne
    private Room room;
    // getters and setters
}
