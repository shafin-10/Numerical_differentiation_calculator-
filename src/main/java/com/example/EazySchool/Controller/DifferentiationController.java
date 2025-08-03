package com.example.EazySchool.Controller;

import com.example.EazySchool.Model.InputForm;
import com.example.EazySchool.Service.DifferentiationService;
import com.example.EazySchool.utils.MathParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.function.Function;

@Controller
@RequestMapping("/api")
public class DifferentiationController {

    @Autowired
    private DifferentiationService differentiationService;

    private static double round3(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }

    @GetMapping("/calculate")
    public String showForm() {
        return "index"; // your Thymeleaf or static index.html view
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculateDerivativeJson(@RequestBody InputForm input) {
        try {
            Function<Double, Double> f = MathParser.parse(input.getFunction());
            double x = input.getX();
            double h = input.getH();
            String method = input.getMethod();

            double estimatedDerivative = differentiationService.estimateDerivative(method, f, x, h);

            List<Double> xValues = new ArrayList<>();
            List<Double> yValues = new ArrayList<>();
            double start = x - 5.0, end = x + 5.0, step = 0.1;
            for (double xi = start; xi <= end + 1e-9; xi += step) {
                xValues.add(round3(xi));
                yValues.add(round3(f.apply(xi)));
            }

            Map<String, Object> response = new HashMap<>();
            response.put("estimatedDerivative", round3(estimatedDerivative));
            response.put("xValues", xValues);
            response.put("yValues", yValues);

            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid function expression or parameters."));
        }
    }
}
