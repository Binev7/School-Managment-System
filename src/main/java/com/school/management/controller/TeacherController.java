package com.school.management.controller;

import com.school.management.entity.Grade;
import com.school.management.entity.Student;
import com.school.management.entity.Teacher;
import com.school.management.repository.GradeRepository;
import com.school.management.repository.StudentRepository;
import com.school.management.repository.TeacherRepository;
import com.school.management.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/teacher")
public class TeacherController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private TeacherRepository teacherRepository;
    
    @Autowired
    private GradeRepository gradeRepository;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        // Get teacher from database based on username
        Teacher teacher = teacherRepository.findByFirstName(userDetails.getUsername()).orElse(null);
        if (teacher == null) {
            // Fallback to mock data if not found
            teacher = new Teacher();
            teacher.setFirstName("Ivan");
            teacher.setLastName("Ivanov");
            teacher.setSubject("Mathematics");
        }
        
        // Get real students from database
        List<Student> students = studentRepository.findAll();
        
        // Get real grades for this teacher's subject
        List<Grade> grades = gradeRepository.findBySubject(teacher.getSubject());
        
        model.addAttribute("teacher", teacher);
        model.addAttribute("students", students);
        model.addAttribute("grades", grades);
        
        return "teacher/dashboard";
    }
    
    @GetMapping("/students")
    public String viewStudents(Authentication authentication, Model model) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        // Get teacher from database based on username
        Teacher teacher = teacherRepository.findByFirstName(userDetails.getUsername()).orElse(null);
        if (teacher == null) {
            // Fallback to mock data if not found
            teacher = new Teacher();
            teacher.setFirstName("Ivan");
            teacher.setLastName("Ivanov");
            teacher.setSubject("Mathematics");
        }
        
        // Get real students from database
        List<Student> students = studentRepository.findAll();
        
        model.addAttribute("teacher", teacher);
        model.addAttribute("students", students);
        
        return "teacher/students";
    }
    
    @PostMapping("/add-grade")
    public String addGrade(@RequestParam String studentEgn, 
                          @RequestParam Double gradeValue,
                          Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        // Get teacher from database
        Teacher teacher = teacherRepository.findByFirstName(userDetails.getUsername()).orElse(null);
        if (teacher == null) {
            return "redirect:/teacher/students?error=teacher_not_found";
        }
        
        // Get student from database
        Student student = studentRepository.findById(studentEgn).orElse(null);
        if (student == null) {
            return "redirect:/teacher/students?error=student_not_found";
        }
        
        // Create and save grade
        Grade grade = new Grade();
        grade.setValue(gradeValue);
        grade.setSubject(teacher.getSubject());
        grade.setStudent(student);
        grade.setTeacher(teacher);
        
        gradeRepository.save(grade);
        
        System.out.println("Added grade " + gradeValue + " for student " + studentEgn + " in subject " + teacher.getSubject());
        
        return "redirect:/teacher/students?success=grade_added";
    }
    
    @PostMapping("/delete-grade")
    public String deleteGrade(@RequestParam Long gradeId) {
        gradeRepository.deleteById(gradeId);
        return "redirect:/teacher/students";
    }
}
