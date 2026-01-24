package com.example.securitydemo.model.event;

public class GoalCompletedEvent {

    private final Long goalId;
    private final Long userId;
    private final String goalDescription;

    public GoalCompletedEvent(Long goalId, Long userId, String  goalDescription) {
        this.goalId = goalId;
        this.userId = userId;
        this.goalDescription = goalDescription;
    }

    public Long getGoalId() {
        return goalId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getGoalDescription() {
        return goalDescription;
    }

}