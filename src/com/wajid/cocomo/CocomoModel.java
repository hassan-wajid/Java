package com.wajid.cocomo;

import java.util.Locale;
import java.util.Objects;

/**
 * Pure Basic COCOMO (Constructive Cost Model) software effort, schedule, and staffing model.
 */
public final class CocomoModel {

    public enum ProjectMode {
        ORGANIC(2.4, 1.05, 2.5, 0.38, "Organic"),
        SEMI_DETACHED(3.0, 1.12, 2.5, 0.35, "Semi-Detached"),
        EMBEDDED(3.6, 1.20, 2.5, 0.32, "Embedded");

        private final double a;
        private final double b;
        private final double c;
        private final double d;
        private final String label;

        ProjectMode(double a, double b, double c, double d, String label) {
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.label = label;
        }

        public String getLabel() {
            return label;
        }

        public static ProjectMode fromLabel(String raw) {
            Objects.requireNonNull(raw, "Project mode label must not be null");
            String norm = raw.trim().toLowerCase(Locale.ROOT).replace('_', '-').replace(' ', '-');
            switch (norm) {
                case "organic":
                    return ORGANIC;
                case "semi-detached":
                case "semidetached":
                    return SEMI_DETACHED;
                case "embedded":
                    return EMBEDDED;
                default:
                    throw new IllegalArgumentException("Unsupported COCOMO project mode: " + raw);
            }
        }

        @Override
        public String toString() {
            return label;
        }
    }

    public static final class Estimate {
        private final double effortPersonMonths;
        private final double developmentMonths;
        private final double averageStaff;

        public Estimate(double effortPersonMonths, double developmentMonths, double averageStaff) {
            this.effortPersonMonths = effortPersonMonths;
            this.developmentMonths = developmentMonths;
            this.averageStaff = averageStaff;
        }

        public double getEffortPersonMonths() {
            return effortPersonMonths;
        }

        public double getDevelopmentMonths() {
            return developmentMonths;
        }

        public double getAverageStaff() {
            return averageStaff;
        }

        @Override
        public String toString() {
            return String.format(
                    Locale.ROOT,
                    "Effort=%.2f person-months, Time=%.2f months, Staff=%.2f persons",
                    effortPersonMonths,
                    developmentMonths,
                    averageStaff
            );
        }
    }

    private CocomoModel() {
    }

    public static Estimate estimate(double kloc, ProjectMode mode) {
        Objects.requireNonNull(mode, "ProjectMode must not be null");
        if (Double.isNaN(kloc) || Double.isInfinite(kloc) || kloc <= 0.0) {
            throw new IllegalArgumentException("Project size (KLOC) must be a positive finite number.");
        }

        double effort = mode.a * Math.pow(kloc, mode.b);
        double devTime = mode.c * Math.pow(effort, mode.d);
        double avgStaff = effort / devTime;
        return new Estimate(effort, devTime, avgStaff);
    }
}
