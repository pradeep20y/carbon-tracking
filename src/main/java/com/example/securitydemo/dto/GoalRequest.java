package com.example.securitydemo.dto;

public class GoalRequest {

    private Long userId;
    private String goalTitle;
    private Double targetEmission;

    // getters and setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getGoalTitle() {
        return goalTitle;
    }

    public void setGoalTitle(String goalTitle) {
        this.goalTitle = goalTitle;
    }

    public Double getTargetEmission() {
        return targetEmission;
    }

    public void setTargetEmission(Double targetEmission) {
        this.targetEmission = targetEmission;
    }
}

