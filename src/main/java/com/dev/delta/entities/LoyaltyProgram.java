package com.dev.delta.entities;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
public class LoyaltyProgram {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String programName;
    private int points;
    private BigDecimal rewardsValue;
    @ManyToOne
    private Customer customer;
    // getters and setters
}
