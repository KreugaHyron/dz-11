package org.example;

public final class Calculator {
    private Calculator() {}
    public static double add(double a, double b) {
        return a + b;
    }
    public static double subtract(double a, double b) {
        return a - b;
    }
    public static double multiply(double a, double b) {
        return a * b;
    }
    public static double divide(double a, double b) {
        if (b == 0.0) throw new IllegalArgumentException("Division by zero");
        return a / b;
    }
    public static double max(double... values) {
        if (values == null || values.length == 0) throw new IllegalArgumentException("At least one value is required");
        double m = values[0];
        for (double v : values) if (v > m) m = v;
        return m;
    }
    public static double min(double... values) {
        if (values == null || values.length == 0) throw new IllegalArgumentException("At least one value is required");
        double m = values[0];
        for (double v : values) if (v < m) m = v;
        return m;
    }
    public static double percent(double total, double part) {
        if (total == 0.0) throw new IllegalArgumentException("Total cannot be zero");
        return (part / total) * 100.0;
    }
    public static double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }
}

