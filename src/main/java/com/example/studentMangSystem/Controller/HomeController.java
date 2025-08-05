package com.example.studentMangSystem.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage() {
        return "home"; // This loads home.html from templates/
    }
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied"; // refers to access-denied.html
    }

}
