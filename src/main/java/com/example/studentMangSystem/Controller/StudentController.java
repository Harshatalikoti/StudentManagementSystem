package com.example.studentMangSystem.Controller;

import com.example.studentMangSystem.Entity.Student;
import com.example.studentMangSystem.Entity.User;
import com.example.studentMangSystem.Repositories.StudentRepository;
import com.example.studentMangSystem.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.core.context.SecurityContextHolder;

import java.security.Principal;
import java.util.Optional;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String listStudents(Model model, @ModelAttribute("errorMessage") String errorMessage) {
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("errorMessage", errorMessage); // Show flash if exists
        return "student-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model, Principal principal, RedirectAttributes redirectAttributes) {
        if (!isAdmin(principal)) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Only admins can access the Add Student page.");
            return "redirect:/students";
        }
        model.addAttribute("student", new Student());
        return "student-form";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student, Principal principal, RedirectAttributes redirectAttributes) {
        if (!isAdmin(principal)) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Only admins can save student data.");
            return "redirect:/students";
        }
        studentRepository.save(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, Principal principal, RedirectAttributes redirectAttributes) {
        if (!isAdmin(principal)) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Only admins can edit student details.");
            return "redirect:/students";
        }
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id:" + id));
        model.addAttribute("student", student);
        return "student-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, Principal principal, RedirectAttributes redirectAttributes) {
        if (!isAdmin(principal)) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Only admins can delete students.");
            return "redirect:/students";
        }
        studentRepository.deleteById(id);
        return "redirect:/students";
    }

    // 🔐 Helper method to check if logged-in user is ADMIN
    private boolean isAdmin(Principal principal) {
        if (principal == null) return false;
        return SecurityContextHolder.getContext().getAuthentication()
                .getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));
    }
}
