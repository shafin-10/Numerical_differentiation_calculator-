package com.example.EazySchool.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller // you can choose to remove this or change it
public class TheoryController {

    @GetMapping("/theory")
    public String theoryPage() {
        // This will be resolved by Spring MVC to src/main/resources/templates/tutorials.html (Thymeleaf)
        return "tutorials";  // Return template name WITHOUT .html extension
    }
}
