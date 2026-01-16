package com.example.securitydemo.Service.carbon;

import java.util.Map;

public class EmissionFactors {

    public static final double ELECTRICITY_KG_PER_KWH = 0.7;

    public static final Map<String, Double> TRANSPORT_FACTORS = Map.of(
            "car", 0.192,
            "bike", 0.103,
            "bus", 0.082,
            "train", 0.041
    );

    public static final Map<String, Double> DIET_FACTORS = Map.of(
            "veg", 0.5,
            "egg", 1.0,
            "chicken", 2.0,
            "beef", 6.0
    );
}
