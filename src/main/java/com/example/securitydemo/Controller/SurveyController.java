package com.example.securitydemo.Controller;

import com.example.securitydemo.Service.SurveyService;
import com.example.securitydemo.Service.security.CustomUserDetails;
import com.example.securitydemo.dto.CarbonResponse;
import com.example.securitydemo.dto.SurveyRequest;
import com.example.securitydemo.dto.SurveyResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/survey")
public class SurveyController {


    @Autowired
    private SurveyService surveyService;

    @GetMapping("surping")
    public String ping ()
    {
        return "surveypong";
    }
    @PostMapping("submitsurvey")
    public SurveyResponse submitSurvey(@RequestBody SurveyRequest surveyRequest, @AuthenticationPrincipal CustomUserDetails userDetails) {
        return surveyService.createsurvey(surveyRequest,userDetails.getUserId());
    }

    @GetMapping
    public List<SurveyResponse> getSurvey(
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        return surveyService.getSurveys(userDetails.getUserId());
    }

}
