package com.mahlodi.waterwatch;

import java.time.Duration;
import java.time.LocalDateTime;

public record OutageReport(String area, ProblemType problem, LocalDateTime startedAt) {

    public long hoursSoFar() {
        return Duration.between(startedAt, LocalDateTime.now()).toHours();
    }

    public String severity() {
        long hours = hoursSoFar();
        if (problem == ProblemType.DIRTY_WATER || problem ==ProblemType.SEWAGE_SPILL || hours >= 48){
            return "CRITICAL";
       }
        if (hours>=24){
            return "HIGH";
        }
        return "MODERATE";
    }
    public boolean isCritical() {
        return severity().toString().equals("CRITICAL");
    }
    public String summary(){
        return area + " | " + problem + " | " + hoursSoFar() + " | " + severity();
     }
}
