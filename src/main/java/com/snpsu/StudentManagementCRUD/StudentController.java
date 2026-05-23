package com.snpsu.StudentManagementCRUD;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service = service; // This helps to access methods
    }

    // All the HTML Files are shown by String methods
    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("students", service.getAll());
        model.addAttribute("student", new Student());
        return "index"; // We should have a file caleed index.html
    }
    @PostMapping("/save")
    public String save(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/";
    }
}