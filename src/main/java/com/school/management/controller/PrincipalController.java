package com.school.management.controller;

import com.school.management.entity.Principal;
import com.school.management.entity.Student;
import com.school.management.repository.PrincipalRepository;
import com.school.management.repository.StudentRepository;
import com.school.management.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/principal")
public class PrincipalController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private PrincipalRepository principalRepository;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        // Get principal from database based on username
        Principal principal = principalRepository.findByFirstName(userDetails.getUsername()).orElse(null);
        if (principal == null) {
            // Fallback to mock data if not found
            principal = new Principal();
            principal.setFirstName("Maria");
            principal.setLastName("Petrova");
        }
        
        // Get real students from database
        List<Student> students = studentRepository.findAll();
        
        // Get real class names from database
        List<String> classNames = studentRepository.findDistinctClassNames();
        
        model.addAttribute("principal", principal);
        model.addAttribute("students", students);
        model.addAttribute("classNames", classNames);
        
        return "principal/dashboard";
    }
    
    @GetMapping("/students")
    public String manageStudents(Authentication authentication, Model model) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        // Get principal from database based on username
        Principal principal = principalRepository.findByFirstName(userDetails.getUsername()).orElse(null);
        if (principal == null) {
            // Fallback to mock data if not found
            principal = new Principal();
            principal.setFirstName("Maria");
            principal.setLastName("Petrova");
        }
        
        // Get real students from database
        List<Student> students = studentRepository.findAll();
        
        // Get real class names from database
        List<String> classNames = studentRepository.findDistinctClassNames();
        
        model.addAttribute("principal", principal);
        model.addAttribute("students", students);
        model.addAttribute("classNames", classNames);
        
        return "principal/students";
    }
    
    @PostMapping("/add-student")
    public String addStudent(@RequestParam String egn,
                           @RequestParam String firstName,
                           @RequestParam String lastName,
                           @RequestParam String className,
                           @RequestParam String section) {
        // Check if student already exists
        if (studentRepository.existsById(egn)) {
            return "redirect:/principal/students?error=student_exists";
        }
        
        Student student = new Student();
        student.setEgn(egn);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setClassName(className);
        student.setSection(section);
        
        studentRepository.save(student);
        
        System.out.println("Added student: " + firstName + " " + lastName + " (EGN: " + egn + ")");
        
        return "redirect:/principal/students?success=student_added";
    }
    
    @PostMapping("/update-student")
    public String updateStudent(@RequestParam String egn,
                              @RequestParam String firstName,
                              @RequestParam String lastName,
                              @RequestParam String className,
                              @RequestParam String section) {
        Student student = studentRepository.findById(egn).orElse(null);
        if (student == null) {
            return "redirect:/principal/students?error=student_not_found";
        }
        
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setClassName(className);
        student.setSection(section);
        studentRepository.save(student);
        
        System.out.println("Updated student: " + firstName + " " + lastName + " (EGN: " + egn + ")");
        
        return "redirect:/principal/students?success=student_updated";
    }
    
    @PostMapping("/delete-student")
    public String deleteStudent(@RequestParam String egn) {
        Student student = studentRepository.findById(egn).orElse(null);
        if (student == null) {
            return "redirect:/principal/students?error=student_not_found";
        }
        
        studentRepository.deleteById(egn);
        
        System.out.println("Deleted student with EGN: " + egn);
        
        return "redirect:/principal/students?success=student_deleted";
    }
}
