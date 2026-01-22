package com.example.securitydemo.dto;

public class CarbonResponse {

    private String transportCO2;
    private String energyCO2;
    private String dietCO2;
    private String totalCO2;

    public String getDietCO2() {
        return dietCO2;
    }

    public void setDietCO2(String dietCO2) {
        this.dietCO2 = dietCO2;
    }

    public String getEnergyCO2() {
        return energyCO2;
    }

    public void setEnergyCO2(String energyCO2) {
        this.energyCO2 = energyCO2;
    }

    public String getTotalCO2() {
        return totalCO2;
    }

    public void setTotalCO2(String totalCO2) {
        this.totalCO2 = totalCO2;
    }

    public String getTransportCO2() {
        return transportCO2;
    }

    public void setTransportCO2(String transportCO2) {
        this.transportCO2 = transportCO2;
    }
}
