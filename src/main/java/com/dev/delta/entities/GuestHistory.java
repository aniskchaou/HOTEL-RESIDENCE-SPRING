package com.dev.delta.entities;

import javax.persistence.*;

@Entity
public class GuestHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    private String historyDetails;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public String getHistoryDetails() { return historyDetails; }
    public void setHistoryDetails(String historyDetails) { this.historyDetails = historyDetails; }
}
