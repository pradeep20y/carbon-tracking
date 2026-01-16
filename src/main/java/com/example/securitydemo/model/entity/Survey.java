package com.example.securitydemo.model.entity;

import com.example.securitydemo.model.value.Frequency;
import jakarta.persistence.*;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;


    @Entity
    public class Survey {
        @Id
        @GeneratedValue
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        private User user;

        private String transportMode;
        private String dietType;
        private Double energyUsage;

        @JdbcTypeCode(SqlTypes.JSON)
        @Column(columnDefinition = "json")
        private Frequency frequency;

        @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;


        @PrePersist
        protected void onCreate() {
            this.createdAt = LocalDateTime.now();
        }


        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
        }

        public String getDietType() {
            return dietType;
        }

        public void setDietType(String dietType) {
            this.dietType = dietType;
        }

        public Double getEnergyUsage() {
            return energyUsage;
        }

        public void setEnergyUsage(Double energyUsage) {
            this.energyUsage = energyUsage;
        }

        public Frequency getFrequency() {
            return frequency;
        }

        public void setFrequency(Frequency frequency) {
            this.frequency = frequency;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTransportMode() {
            return transportMode;
        }

        public void setTransportMode(String transportMode) {
            this.transportMode = transportMode;
        }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }
    }
