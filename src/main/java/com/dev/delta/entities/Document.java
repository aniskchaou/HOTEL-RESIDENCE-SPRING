package com.dev.delta.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;
    private String filePath;
    private LocalDateTime uploadedAt;
    @ManyToOne
    private Customer customer;
    // getters and setters
}
