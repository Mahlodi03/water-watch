package com.mahlodi.waterwatch;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ReportStore {
    private final Path file;

    public ReportStore(String fileName) {
        this.file = Path.of(fileName);
    }

    public void save(List<OutageReport> reports) throws IOException{
        List<String> lines = new ArrayList<>();
        lines.add("area,problem,startedAt");
        for (OutageReport report : reports) {
            String area = report.area().replace(",", "");
            lines.add(area + "," + report.problem() + "," + report.startedAt());
        }
        Files.write(file, lines);
    }
    public List<OutageReport> load() throws IOException {
        List<OutageReport> reports = new ArrayList<>();
        if (Files.notExists(file)){
            return reports;
        }
        List<String>lines = Files.readAllLines(file);
        for(int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if(line.isBlank()){
                continue;
    }
            String[] parts = line.split(",");
            String area = parts[0];
            ProblemType problem = ProblemType.valueOf(parts[1]);
            LocalDateTime startedAt = LocalDateTime.parse(parts[2]);
            reports.add(new OutageReport(area, problem, startedAt));
        }
        return reports;
    }
    }

