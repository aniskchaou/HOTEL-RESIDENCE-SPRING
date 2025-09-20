package com.dev.delta.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class MaintenanceRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String issue;
    private String status;
    private LocalDateTime reportedAt;
    @ManyToOne
    private Room room;
    @ManyToOne
    private Employee assignedTo;
    // getters and setters
}
