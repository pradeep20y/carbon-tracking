package com.example.securitydemo.Service;

import com.example.securitydemo.Repo.CarbonLogRepository;
import com.example.securitydemo.Repo.SurveyRepository;
import com.example.securitydemo.Repo.UserRepository;
import com.example.securitydemo.Service.carbon.CarbonCalculationService;
import com.example.securitydemo.Service.carbon.CarbonLogService;
import com.example.securitydemo.Service.carbon.CarbonResult;
import com.example.securitydemo.dto.CarbonResponse;
import com.example.securitydemo.dto.SurveyRequest;
import com.example.securitydemo.dto.SurveyResponse;
import com.example.securitydemo.model.entity.CarbonLog;
import com.example.securitydemo.model.entity.Survey;

import com.example.securitydemo.model.entity.User;
import com.example.securitydemo.model.event.SurveyCreatedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SurveyService {


    private final UserRepository userRepository;
    private final SurveyRepository surveyRepository;
    private final ApplicationEventPublisher eventPublisher;

    public SurveyService(UserRepository userRepository,
                         SurveyRepository surveyRepository,
                         ApplicationEventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.surveyRepository = surveyRepository;
        this.eventPublisher = eventPublisher;
    }

    public SurveyResponse createsurvey(SurveyRequest surveyRequest, long userId) {

        User user = userRepository.findById(userId).get();
        Survey survey = new Survey();
        survey.setUser(user);
        survey.setTransportMode(surveyRequest.getTransportMode());
        survey.setDietType(surveyRequest.getDietType());
        survey.setEnergyUsage(surveyRequest.getEnergyUsage());
        survey.setFrequency(surveyRequest.getFrequency());
        survey = surveyRepository.save(survey);
        eventPublisher.publishEvent(
                new SurveyCreatedEvent(survey.getId(), userId)
        );
        // response mapping
        SurveyResponse surveyResponse = new SurveyResponse();
        surveyResponse.setId(survey.getId());
        surveyResponse.setTransportMode(survey.getTransportMode());
        surveyResponse.setDietType(survey.getDietType());
        surveyResponse.setEnergyUsage(survey.getEnergyUsage());
        surveyResponse.setFrequency(survey.getFrequency());

        return surveyResponse;
    }

    public List<SurveyResponse> getSurveys(Long userId) {


        List<Survey> surveys = surveyRepository.findAllByUserId(userId);

        return surveys.stream().map(survey -> {
            SurveyResponse response = new SurveyResponse();
            response.setId(survey.getId());
            response.setTransportMode(survey.getTransportMode());
            response.setDietType(survey.getDietType());
            response.setEnergyUsage(survey.getEnergyUsage());
            response.setFrequency(survey.getFrequency());
            response.setCreatedAt(survey.getCreatedAt());
            return response;
        }).toList();
    }




}

