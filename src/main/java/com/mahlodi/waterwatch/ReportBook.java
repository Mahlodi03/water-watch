package com.mahlodi.waterwatch;

import java.util.ArrayList;
import java.util.List;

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
    public int countCritical() {
        int count = 0;
        for (OutageReport report : reports) {
            if (report.isCritical()) {
                count++;
            }
        }
        return count;
    }
}
