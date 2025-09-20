package com.dev.delta.entities;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
public class RatePlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String season;
    private String packageType;
    // getters and setters
}
