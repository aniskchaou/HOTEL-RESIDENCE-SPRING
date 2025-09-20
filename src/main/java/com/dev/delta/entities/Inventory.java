package com.dev.delta.entities;

import javax.persistence.*;

@Entity
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String itemName;
    private int quantity;
    private String location;
    private String status;
    private String category;
    private String supplier;
    @Temporal(TemporalType.DATE)
    private java.util.Date expiryDate;
    private Double cost;
    private Integer stockLevel;
    private Boolean isExpired;
    private Boolean isDamaged;
    private Integer lowStockThreshold;
    // getters and setters


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
    public java.util.Date getExpiryDate() { return expiryDate; }
    public void setExpiryDate(java.util.Date expiryDate) { this.expiryDate = expiryDate; }
    public Double getCost() { return cost; }
    public void setCost(Double cost) { this.cost = cost; }
    public Integer getStockLevel() { return stockLevel; }
    public void setStockLevel(Integer stockLevel) { this.stockLevel = stockLevel; }
    public Boolean getIsExpired() { return isExpired; }
    public void setIsExpired(Boolean isExpired) { this.isExpired = isExpired; }
    public Boolean getIsDamaged() { return isDamaged; }
    public void setIsDamaged(Boolean isDamaged) { this.isDamaged = isDamaged; }
    public Integer getLowStockThreshold() { return lowStockThreshold; }
    public void setLowStockThreshold(Integer lowStockThreshold) { this.lowStockThreshold = lowStockThreshold; }
}
