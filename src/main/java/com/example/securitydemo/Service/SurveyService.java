package com.example.securitydemo.Service;

import com.example.securitydemo.Repo.SurveyRepository;
import com.example.securitydemo.Repo.UserRepository;
import com.example.securitydemo.Service.carbon.CarbonCalculationService;
import com.example.securitydemo.Service.carbon.CarbonResult;
import com.example.securitydemo.dto.CarbonResponse;
import com.example.securitydemo.dto.SurveyRequest;
import com.example.securitydemo.dto.SurveyResponse;
import com.example.securitydemo.model.entity.Survey;

import com.example.securitydemo.model.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SurveyService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SurveyRepository surveyRepository;

    @Autowired
    private CarbonCalculationService  carbonCalculationService;

    public Survey createsurvey(SurveyRequest surveyRequest, long userId) {

        User user = userRepository.findById(userId).get();
        Survey survey = new Survey();
        survey.setUser(user);
        survey.setTransportMode(surveyRequest.getTransportMode());
        survey.setDietType(surveyRequest.getDietType());
        survey.setEnergyUsage(surveyRequest.getEnergyUsage());
        survey.setFrequency(surveyRequest.getFrequency());
        survey = surveyRepository.save(survey);
        return survey;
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

    public CarbonResponse getUserCarbon(Long userId) {
        List<Survey> surveys = surveyRepository.findAllByUserId(userId);
        CarbonResult carbonResult = carbonCalculationService.calculate(surveys);
        CarbonResponse response = new CarbonResponse();

        response.setDietCO2(carbonResult.getDietCO2());
        response.setTransportCO2(carbonResult.getTransportCO2());
        response.setEnergyCO2(carbonResult.getEnergyCO2());
        response.setTotalCO2(carbonResult.getTotalCO2());

        return response;
    }



}

