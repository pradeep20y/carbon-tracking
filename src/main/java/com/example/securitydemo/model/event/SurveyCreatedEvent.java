package com.example.securitydemo.model.event;

public class SurveyCreatedEvent {
    private final Long surveyId;
    private final Long userId;

    public SurveyCreatedEvent(Long surveyId, Long userId) {
        this.surveyId = surveyId;
        this.userId = userId;
    }

    public Long getSurveyId() {
        return surveyId;
    }

    public Long getUserId() {
        return userId;
    }
}
