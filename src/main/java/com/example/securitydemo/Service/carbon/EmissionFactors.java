package com.example.securitydemo.Service.carbon;

import java.util.Map;

public class EmissionFactors {

    // India grid average (blog-based)
    public static final double ELECTRICITY_KG_PER_KWH = 0.82;

    // Transport (kg CO2 per km)
    public static final double PUBLIC_TRANSPORT_KG_PER_KM = 0.05;

    // Food (kg CO2 per year)
    public static final Map<String, Double> DIET_YEARLY = Map.of(
            "meat_heavy", 3300.0,
            "mixed", 2500.0,
            "vegetarian", 1700.0,
            "vegan", 1500.0
    );
}

