package com.example.securitydemo.Service.carbon;

import com.example.securitydemo.model.entity.Survey;
import com.example.securitydemo.model.value.Frequency;
import com.example.securitydemo.model.value.FrequencyDetail;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarbonCalculationService {

    public CarbonResult calculate(List<Survey> surveys) {

        double transport = 0;
        double energy = 0;
        double diet = 0;

        for (Survey survey : surveys) {

            Frequency frequency = survey.getFrequency();

            // Transport
            FrequencyDetail transportFreq = frequency.getTransport();
            if (transportFreq != null) {
                double factor = EmissionFactors.TRANSPORT_FACTORS
                        .getOrDefault(survey.getTransportMode(), 0.0);
                transport += transportFreq.getCount() * factor;
            }

            // Energy
            energy += survey.getEnergyUsage() * EmissionFactors.ELECTRICITY_KG_PER_KWH;

            // Diet
            FrequencyDetail dietFreq = frequency.getDiet();
            if (dietFreq != null) {
                double factor = EmissionFactors.DIET_FACTORS
                        .getOrDefault(survey.getDietType(), 0.0);
                diet += dietFreq.getCount() * factor;
            }
        }

        CarbonResult result = new CarbonResult();
        result.setTransportCO2(transport);
        result.setEnergyCO2(energy);
        result.setDietCO2(diet);
        result.setTotalCO2(transport + energy + diet);

        return result;
    }
}
