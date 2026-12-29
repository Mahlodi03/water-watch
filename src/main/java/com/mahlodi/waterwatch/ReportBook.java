package com.mahlodi.waterwatch;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportBook {
    private final List<OutageReport> reports = new ArrayList<>();

    public void add(OutageReport report) {
        reports.add(report);
    }
    public List<OutageReport> all() {
        return List.copyOf(reports);
    }

    public int size() {
        return reports.size();
    }

    public int countCritical(){
        return (int) reports.stream()
                .filter(OutageReport::isCritical)
                .count();
    }

    public List<OutageReport> critical(){
        return reports.stream()
                .filter(OutageReport::isCritical)
                .toList();
    }

    public List<Map.Entry<String,Long>>worstHitAreas(int limit){
        Map<String,Long> countsByArea = reports.stream()
                .collect(Collectors.groupingBy(OutageReport::area,Collectors.counting()));

        return countsByArea.entrySet().stream()
                .sorted((a,b) ->Long.compare(b.getValue(), a.getValue()))
                .limit(limit)
                .toList();

    }



}
