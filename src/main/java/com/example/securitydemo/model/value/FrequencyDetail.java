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

    public String getType() {
        return unit;
    }

    public void setType(String unit) {
        this.unit = this.unit;
    }
}
