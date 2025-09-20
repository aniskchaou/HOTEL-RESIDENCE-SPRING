package com.dev.delta.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class RoomServiceRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String requestType;
    private String status;
    private LocalDateTime requestedAt;
    @ManyToOne
    private Room room;
    @ManyToOne
    private Customer customer;
    // getters and setters
}
