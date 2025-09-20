package com.dev.delta.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Chat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String message;
    private LocalDateTime sentAt;
    @ManyToOne
    private Customer sender;
    @ManyToOne
    private Employee receiver;
    // getters and setters
}
