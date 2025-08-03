package com.example.EazySchool.utils;

import java.util.function.Function;

public class NumericalMethods {

    public static double forwardDifference(Function<Double, Double> f, double x, double h) {
        return (f.apply(x + h) - f.apply(x)) / h;
    }

    public static double backwardDifference(Function<Double, Double> f, double x, double h) {
        return (f.apply(x) - f.apply(x - h)) / h;
    }

    public static double centralDifference(Function<Double, Double> f, double x, double h) {
        return (f.apply(x + h) - f.apply(x - h)) / (2 * h);
    }

    public static double exactDerivative(Function<Double, Double> f, Function<Double, Double> df, double x) {
        return df.apply(x); // Only used for error analysis if symbolic derivative is available
    }

    public static double calculateError(double estimated, double exact) {
        return Math.abs((estimated - exact) / exact) * 100;
    }
}
