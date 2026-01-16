package com.example.securitydemo.Controller;

import com.example.securitydemo.Service.SurveyService;
import com.example.securitydemo.dto.SurveyRequest;
import com.example.securitydemo.dto.SurveyResponse;
import com.example.securitydemo.model.entity.Survey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/surveys")
public class SurveyController {


    @Autowired
    private SurveyService surveyService;

    @GetMapping("surping")
    public String ping ()
    {
        return "surveypong";
    }
    @PostMapping("submitsurvey")
    public Survey submitSurvey(@RequestBody SurveyRequest surveyRequest, @PathVariable Long userId) {
        return surveyService.createsurvey(surveyRequest,userId);
    }

    @GetMapping
    public List<SurveyResponse> getSurvey(
            @PathVariable Long userId) {

        return surveyService.getSurveys(userId);
    }

}
