package com.school.management.controller;

import com.school.management.entity.Grade;
import com.school.management.entity.Student;
import com.school.management.repository.StudentRepository;
import com.school.management.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        // Get student from database based on username
        Student student = studentRepository.findByFirstName(userDetails.getUsername()).orElse(null);
        if (student == null) {
            // Fallback to mock data if not found
            student = new Student();
            student.setEgn("1234567890");
            student.setFirstName("Alex");
            student.setLastName("Johnson");
            student.setClassName("10A");
            student.setSection("A");
            
            // Add some mock grades for demo
            Grade grade1 = new Grade();
            grade1.setValue(5.5);
            grade1.setSubject("Mathematics");
            grade1.setStudent(student);
            
            Grade grade2 = new Grade();
            grade2.setValue(4.0);
            grade2.setSubject("Mathematics");
            grade2.setStudent(student);
            
            Grade grade3 = new Grade();
            grade3.setValue(6.0);
            grade3.setSubject("Physics");
            grade3.setStudent(student);
            
            student.getGrades().add(grade1);
            student.getGrades().add(grade2);
            student.getGrades().add(grade3);
        }
        
        model.addAttribute("student", student);
        model.addAttribute("subjects", student.getAllSubjects());
        
        return "student/dashboard";
    }
    
    @GetMapping("/grades")
    public String viewGrades(Authentication authentication, Model model) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        // Get student from database based on username
        Student student = studentRepository.findByFirstName(userDetails.getUsername()).orElse(null);
        if (student == null) {
            // Fallback to mock data if not found
            student = new Student();
            student.setEgn("1234567890");
            student.setFirstName("Alex");
            student.setLastName("Johnson");
            student.setClassName("10A");
            student.setSection("A");
            
            // Add some mock grades for demo
            Grade grade1 = new Grade();
            grade1.setValue(5.5);
            grade1.setSubject("Mathematics");
            grade1.setStudent(student);
            
            Grade grade2 = new Grade();
            grade2.setValue(4.0);
            grade2.setSubject("Mathematics");
            grade2.setStudent(student);
            
            Grade grade3 = new Grade();
            grade3.setValue(6.0);
            grade3.setSubject("Physics");
            grade3.setStudent(student);
            
            student.getGrades().add(grade1);
            student.getGrades().add(grade2);
            student.getGrades().add(grade3);
        }
        
        model.addAttribute("student", student);
        model.addAttribute("subjects", student.getAllSubjects());
        
        return "student/grades";
    }
}
