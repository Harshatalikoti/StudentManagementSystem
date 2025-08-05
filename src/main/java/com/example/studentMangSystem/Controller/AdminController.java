package com.example.studentMangSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.studentMangSystem.Repositories.StudentRepository;



@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "admin";
    }
}
