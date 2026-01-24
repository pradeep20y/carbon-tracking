package com.example.securitydemo.Service.carbon;

import com.example.securitydemo.Repo.CarbonLogRepository;
import com.example.securitydemo.Repo.SurveyRepository;
import com.example.securitydemo.Service.GoalService;
import com.example.securitydemo.dto.CarbonResponse;
import com.example.securitydemo.model.entity.CarbonLog;
import com.example.securitydemo.model.entity.Survey;
import com.example.securitydemo.model.event.CarbonEmissionUpdatedEvent;
import com.example.securitydemo.model.event.SurveyCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.event.EventListener;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CarbonLogService {

    private final SurveyRepository surveyRepository;
    private final CarbonCalculationService carbonCalculationService;
    private final CarbonLogRepository carbonLogRepository;
    private final ApplicationEventPublisher eventPublisher;

    public CarbonLogService(
            SurveyRepository surveyRepository,
            CarbonCalculationService carbonCalculationService,
            CarbonLogRepository carbonLogRepository,
            ApplicationEventPublisher eventPublisher
    ) {
        this.surveyRepository = surveyRepository;
        this.carbonCalculationService = carbonCalculationService;
        this.carbonLogRepository = carbonLogRepository;
        this.eventPublisher = eventPublisher;
    }


    @EventListener
    public CarbonResponse saveCarbonLog(SurveyCreatedEvent event) {

        Survey survey = surveyRepository.findById(event.getSurveyId())
                .orElseThrow(() -> new IllegalStateException("Survey not found"));
        CarbonResult carbonResult = carbonCalculationService.calculate(survey);

        CarbonLog carbonLog = new CarbonLog();

        carbonLog.setTransportEmission(carbonResult.getTransportCO2());
        carbonLog.setEnergyEmission(carbonResult.getEnergyCO2());
        carbonLog.setFoodEmission(carbonResult.getDietCO2());
        carbonLog.setTotalEmission(carbonResult.getTotalCO2());
        carbonLog.setUserId(event.getUserId());

        carbonLogRepository.save(carbonLog);

        // HC
        eventPublisher.publishEvent(
                new CarbonEmissionUpdatedEvent(
                        event.getUserId(),
                        carbonResult.getTotalCO2()
                )
        );

        CarbonResponse carbonResponse = new CarbonResponse();
        carbonResponse.setTransportCO2(carbonLog.getTransportEmission() + "per year");
        carbonResponse.setEnergyCO2(carbonLog.getEnergyEmission() + "per year");
        carbonResponse.setDietCO2(carbonLog.getFoodEmission() + "per year");
        carbonResponse.setTotalCO2(carbonLog.getTotalEmission() + "per year");

        return carbonResponse;
    }

    @Transactional(readOnly = true)
    public Double getLatestTotalCO2(Long userId) {

        Optional<CarbonLog> latestLog =
                carbonLogRepository.findTopByUserIdOrderByCreatedAtDesc(userId);

        return latestLog
                .map(CarbonLog::getTotalEmission)
                .orElse(null);
    }


    @Transactional(readOnly = true)
    public CarbonLog getLatestCarbonLog(Long userId) {

        return carbonLogRepository
                .findTopByUserIdOrderByCreatedAtDesc(userId)
                .orElse(null);
    }
}
