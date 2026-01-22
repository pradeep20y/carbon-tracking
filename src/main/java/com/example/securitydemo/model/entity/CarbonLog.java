package com.example.securitydemo.model.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "carbon_logs")
public class CarbonLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Who generated this carbon footprint
    @Column(name = "user_id", nullable = false)
    private Long userId;


    @Column(name = "transport_emission", nullable = false)
    private Double transportEmission;

    @Column(name = "food_emission", nullable = false)
    private Double foodEmission;

    @Column(name = "energy_emission", nullable = false)
    private Double energyEmission;

    @Column(name = "total_emission", nullable = false)
    private Double totalEmission;

    // Exact timestamp when record was created
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // ---- Constructors ----

    public CarbonLog() {
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }


    // ---- Getters & Setters ----

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Double getTransportEmission() {
        return transportEmission;
    }

    public Double getFoodEmission() {
        return foodEmission;
    }

    public Double getEnergyEmission() {
        return energyEmission;
    }

    public Double getTotalEmission() {
        return totalEmission;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setTotalEmission(Double totalEmission) {
        this.totalEmission = totalEmission;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setTransportEmission(Double transportEmission) {
        this.transportEmission = transportEmission;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFoodEmission(Double foodEmission) {
        this.foodEmission = foodEmission;
    }

    public void setEnergyEmission(Double energyEmission) {
        this.energyEmission = energyEmission;
    }



}
