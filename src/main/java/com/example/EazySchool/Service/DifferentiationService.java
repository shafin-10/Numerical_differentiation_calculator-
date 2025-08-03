package com.example.EazySchool.Service;

import com.example.EazySchool.utils.NumericalMethods;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class DifferentiationService {
    public double estimateDerivative(String method, Function<Double, Double> f, double x, double h) {
        switch (method.toLowerCase()) {
            case "forward":
                return NumericalMethods.forwardDifference(f, x, h);
            case "backward":
                return NumericalMethods.backwardDifference(f, x, h);
            case "central":
                return NumericalMethods.centralDifference(f, x, h);
            default:
                throw new IllegalArgumentException("Unknown method: " + method);
        }
    }

    public Map<String, Object> compareMethods(Function<Double, Double> f, double x, double h, Function<Double, Double> exactDerivative) {
        double forward = NumericalMethods.forwardDifference(f, x, h);
        double backward = NumericalMethods.backwardDifference(f, x, h);
        double central = NumericalMethods.centralDifference(f, x, h);

        Map<String, Object> results = new HashMap<>();
        results.put("forward", forward);
        results.put("backward", backward);
        results.put("central", central);

        if (exactDerivative != null) {
            double exactVal = exactDerivative.apply(x);
            results.put("exact", exactVal);

            results.put("forwardError", NumericalMethods.calculateError(forward, exactVal));
            results.put("backwardError", NumericalMethods.calculateError(backward, exactVal));
            results.put("centralError", NumericalMethods.calculateError(central, exactVal));
        }
        return results;
    }

//    public double calculateError(double estimated, double exact) {
//        return NumericalMethods.calculateError(estimated, exact);
//    }
}
