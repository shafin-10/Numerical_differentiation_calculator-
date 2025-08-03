package com.example.EazySchool.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StaticPageController {

    @GetMapping("/about")
    public String aboutPage() {
        return "about"; // returns templates/about.html
    }
}
