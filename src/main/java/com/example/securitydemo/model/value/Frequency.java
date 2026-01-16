package com.example.securitydemo.model.value;

public class Frequency {
    private FrequencyDetail transport;
    private FrequencyDetail diet;

    public FrequencyDetail getTransport() {
        return transport;
    }

    public void setTransport(FrequencyDetail transport) {
        this.transport = transport;
    }

    public FrequencyDetail getDiet() {
        return diet;
    }

    public void setDiet(FrequencyDetail diet) {
        this.diet = diet;
    }
}