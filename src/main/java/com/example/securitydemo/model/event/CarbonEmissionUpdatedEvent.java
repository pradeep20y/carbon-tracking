package com.example.securitydemo.model.event;

public class CarbonEmissionUpdatedEvent {
    private final Long userId;
    private final Double latestEmission;

    public CarbonEmissionUpdatedEvent(Long userId, Double latestEmission) {
        this.userId = userId;
        this.latestEmission = latestEmission;
    }

    public Long getUserId() {
        return userId;
    }

    public Double getlatestEmission() {
        return latestEmission;
    }
}
