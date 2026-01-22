package com.example.securitydemo.Service.carbon;

import com.example.securitydemo.model.entity.Survey;
import com.example.securitydemo.model.value.Frequency;
import com.example.securitydemo.model.value.FrequencyDetail;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarbonCalculationService {

    private double toYearlyMultiplier(String unit) {
        return switch (unit) {
            case "per_day" -> 365;
            case "per_week" -> 52;
            case "per_month" -> 12;
            case "per_year" -> 1;
            default -> throw new IllegalArgumentException("Invalid frequency unit: " + unit);
        };
    }

    public CarbonResult calculate(Survey survey) {

        double transportYearly = 0;
        double energyYearly = 0;
        double dietYearly = 0;



        Frequency frequency = survey.getFrequency();

        /* ---------------- TRANSPORT ---------------- */
        FrequencyDetail transportFreq = frequency.getTransport();
        if (transportFreq != null) {
            double multiplier = toYearlyMultiplier(transportFreq.getUnit().toLowerCase());

            // count = km per unit (day/week/month)
            double annualKm = transportFreq.getCount() * multiplier;

            transportYearly += annualKm * EmissionFactors.PUBLIC_TRANSPORT_KG_PER_KM;
        }

        /* ---------------- ENERGY ---------------- */
        // energyUsage = monthly kWh (blog assumption)
        energyYearly += survey.getEnergyUsage()
                * EmissionFactors.ELECTRICITY_KG_PER_KWH
                * 12;

        /* ---------------- FOOD ---------------- */
        // dietType is one of: meat_heavy, mixed, vegetarian, vegan
        dietYearly += EmissionFactors.DIET_YEARLY
                .getOrDefault(survey.getDietType(), 0.0);


        CarbonResult result = new CarbonResult();
        result.setTransportCO2(transportYearly);
        result.setEnergyCO2(energyYearly);
        result.setDietCO2(dietYearly);
        result.setTotalCO2(transportYearly + energyYearly + dietYearly);


        return result;
    }

}
