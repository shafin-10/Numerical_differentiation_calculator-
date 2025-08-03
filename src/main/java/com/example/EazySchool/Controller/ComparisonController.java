package com.example.EazySchool.Controller;

import com.example.EazySchool.Model.InputForm;
import com.example.EazySchool.Service.DifferentiationService;
import com.example.EazySchool.utils.MathParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Controller
public class ComparisonController {

    @Autowired
    private DifferentiationService differentiationService;

    @GetMapping("/compare")
    public String comparePage(Model model) {
        model.addAttribute("inputForm", new InputForm());
        return "compare";
    }

    @PostMapping("/compare")
    public String compareResults(@ModelAttribute InputForm inputForm, Model model) {
        try {
            Function<Double, Double> f = MathParser.parse(inputForm.getFunction());

            // If you want to support exact derivative input, add exactDerivative field in InputForm
            Function<Double, Double> df = null;
            if (inputForm.getExactDerivative() != null && !inputForm.getExactDerivative().isEmpty()) {
                df = MathParser.parse(inputForm.getExactDerivative());
            }

            Map<String, Object> results = differentiationService.compareMethods(f, inputForm.getX(), inputForm.getH(), df);

            model.addAttribute("inputForm", inputForm);
            model.addAttribute("results", results);

        } catch (Exception e) {
            model.addAttribute("error", "Invalid function or parameters");
        }
        return "compare";
    }
}