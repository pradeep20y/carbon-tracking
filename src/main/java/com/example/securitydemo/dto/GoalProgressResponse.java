package com.example.securitydemo.dto;

public class GoalProgressResponse {

    private String goalTitle;
    private double initialEmission;
    private double currentEmission;
    private double targetEmission;
    private double progressPercentage;

    public GoalProgressResponse(String goalTitle,
                                double initialEmission,
                                double currentEmission,
                                double targetEmission,
                                double progressPercentage) {
        this.goalTitle = goalTitle;
        this.initialEmission = initialEmission;
        this.currentEmission = currentEmission;
        this.targetEmission = targetEmission;
        this.progressPercentage = progressPercentage;
    }

    public double getCurrentEmission() {
        return currentEmission;
    }

    public String getGoalTitle() {
        return goalTitle;
    }

    public double getInitialEmission() {
        return initialEmission;
    }

    public double getProgressPercentage() {
        return progressPercentage;
    }

    public double getTargetEmission() {
        return targetEmission;
    }
}
