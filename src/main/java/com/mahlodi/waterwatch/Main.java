package com.mahlodi.waterwatch;

import java.io.IOException;                // ⭐ NEW
import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ReportBook book = new ReportBook();
    private static final ReportStore store = new ReportStore("reports.csv");

    public static void main(String[] args) {
        loadReports();

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("=== Joburg Water Watch (" + book.countCritical() + " critical) ===");
            System.out.println("1. Report an outage");
            System.out.println("2. View all reports");
            System.out.println("3. Quit");
            System.out.println("4. View critical reports only");
            int choice = readNumber("Choose an option:", 1, 4);

            switch (choice) {
                case 1 -> addReport();
                case 2 -> showReports();
                case 3 -> running = false;
                case 4 -> showCriticalReports();
            }
        }
        System.out.println("Goodbye! Stay safe and save water.");
    }

    private static void addReport() {
        String area = readText("Which area?");

        ProblemType[] types = ProblemType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }
        int typeNumber = readNumber("What is the problem?", 1, types.length);
        ProblemType problem = types[typeNumber - 1];

        int hoursAgo = readNumber("How many hours ago did it start?", 0, 720);

        OutageReport report = new OutageReport(area, problem, LocalDateTime.now().minusHours(hoursAgo));
        book.add(report);
        saveReports();
        System.out.println("Saved. Severity: " + report.severity());
    }

    private static void showReports() {
        if (book.size() == 0) {
            System.out.println("No reports yet.");
            return;
        }
        for (OutageReport report : book.all()) {
            System.out.println(report.area() + " | " + report.problem()
                    + " | " + report.hoursSoFar() + "h | " + report.severity());
        }
    }

    private static void showCriticalReports() {
        boolean found = false;
        for (OutageReport report : book.all()) {
            if (report.isCritical()) {
                System.out.println(report.area() + " | " + report.problem()
                        + " | " + report.hoursSoFar() + "h | " + report.severity());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No critical reports.");
        }
    }


    private static void loadReports() {
        try {
            for (OutageReport report : store.load()) {
                book.add(report);
            }
            System.out.println("Loaded " + book.size() + " saved report(s).");
        } catch (IOException e) {
            System.out.println("Could not read saved reports: " + e.getMessage());
        }
    }


    private static void saveReports() {
        try {
            store.save(book.all());
        } catch (IOException e) {
            System.out.println("Warning: could not save reports: " + e.getMessage());
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Please type something.");
        }
    }

    private static int readNumber(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt + " ");
            String input = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That is not a number. Please try again.");
            }
        }
    }
}