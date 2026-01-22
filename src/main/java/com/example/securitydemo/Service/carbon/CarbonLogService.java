package com.example.securitydemo.Service.carbon;

import com.example.securitydemo.Repo.CarbonLogRepository;
import com.example.securitydemo.Service.GoalService;
import com.example.securitydemo.dto.CarbonResponse;
import com.example.securitydemo.model.entity.CarbonLog;
import com.example.securitydemo.model.entity.Survey;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CarbonLogService {

    @Autowired
    private CarbonLogRepository carbonLogRepository;

    @Autowired
    private CarbonCalculationService  carbonCalculationService;

    @Autowired
    @Lazy
    private GoalService goalService;

    public CarbonResponse saveCarbonLog(Survey survey, Long userId) {
        CarbonResult carbonResult = carbonCalculationService.calculate(survey);

        CarbonLog carbonLog = new CarbonLog();

        carbonLog.setTransportEmission(carbonResult.getTransportCO2());
        carbonLog.setEnergyEmission(carbonResult.getEnergyCO2());
        carbonLog.setFoodEmission(carbonResult.getDietCO2());
        carbonLog.setTotalEmission(carbonResult.getTotalCO2());
        carbonLog.setUserId(userId);

        carbonLog = carbonLogRepository.save(carbonLog);

        goalService.updateOnCarbonUpdate(
                userId,
                carbonLog.getTotalEmission()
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

    /**
     * Get the full latest CarbonLog (if you need breakdown values).
     */
    @Transactional(readOnly = true)
    public CarbonLog getLatestCarbonLog(Long userId) {

        return carbonLogRepository
                .findTopByUserIdOrderByCreatedAtDesc(userId)
                .orElse(null);
    }
}
