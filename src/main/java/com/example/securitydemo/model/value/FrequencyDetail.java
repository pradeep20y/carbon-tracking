package com.example.securitydemo.model.value;

public class FrequencyDetail  {
    private String unit;   // per_day, per_week
    private int count;

    public FrequencyDetail () {}
    public FrequencyDetail (String unit, int count) {
        this.unit = unit;
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;   // ✅ FIXED
    }}
