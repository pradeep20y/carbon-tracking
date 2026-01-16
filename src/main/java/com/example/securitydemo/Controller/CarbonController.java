package com.example.securitydemo.Controller;

import com.example.securitydemo.Service.SurveyService;
import com.example.securitydemo.Service.carbon.CarbonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.securitydemo.dto.CarbonResponse;

@RestController
public class CarbonController {

    @Autowired
    private SurveyService surveyService;


    @GetMapping("/carbon/{userId}")
    public ResponseEntity<CarbonResponse> getCarbon(@PathVariable Long userId) {

        CarbonResponse result = surveyService.getUserCarbon(userId);

        return ResponseEntity.ok(result);
    }
}
