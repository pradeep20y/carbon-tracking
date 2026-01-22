package com.example.securitydemo.model.entity;

import com.example.securitydemo.enums.Status;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "goals")
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "goal_title", nullable = false)
    private String goalTitle;

    @Column(name = "target_emission", nullable = false)
    private Double targetEmission;

    @Column(name = "current_emission", nullable = false)
    private Double currentEmission;

    @Column(name = "initial_emission", nullable = false)
    private Double initialEmission;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;


    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Double getInitialEmission() {
        return initialEmission;
    }

    public void setInitialEmission(Double initialEmission) {
        this.initialEmission = initialEmission;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Double getCurrentEmission() {
        return currentEmission;
    }

    public void setCurrentEmission(Double currentEmission) {
        this.currentEmission = currentEmission;
    }

    public String getGoalTitle() {
        return goalTitle;
    }

    public void setGoalTitle(String goalTitle) {
        this.goalTitle = goalTitle;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Double getTargetEmission() {
        return targetEmission;
    }

    public void setTargetEmission(Double targetEmission) {
        this.targetEmission = targetEmission;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

}