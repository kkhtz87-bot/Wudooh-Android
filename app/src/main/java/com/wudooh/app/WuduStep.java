package com.wudooh.app;

public class WuduStep {
    private final int stepNumber;
    private final String title;
    private final String description;
    private final String dhikr;

    public WuduStep(int stepNumber, String title, String description, String dhikr) {
        this.stepNumber = stepNumber;
        this.title = title;
        this.description = description;
        this.dhikr = dhikr;
    }

    public int getStepNumber() {
        return stepNumber;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDhikr() {
        return dhikr;
    }
}
