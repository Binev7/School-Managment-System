package com.school.management.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    
    @Id
    @Column(name = "egn", length = 10)
    private String egn;
    
    @Column(name = "first_name", nullable = false)
    private String firstName;
    
    @Column(name = "last_name", nullable = false)
    private String lastName;
    
    @Column(name = "class_name", nullable = false)
    private String className;
    
    @Column(name = "section", nullable = false)
    private String section;
    
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<Grade> grades = new ArrayList<>();
    
    // Helper method to get average grade for a specific subject
    public double getAverageGradeForSubject(String subject) {
        return grades.stream()
                .filter(grade -> grade.getSubject().equals(subject))
                .mapToDouble(Grade::getValue)
                .average()
                .orElse(0.0);
    }
    
    // Helper method to get all subjects for this student
    public List<String> getAllSubjects() {
        return grades.stream()
                .map(Grade::getSubject)
                .distinct()
                .toList();
    }
}
