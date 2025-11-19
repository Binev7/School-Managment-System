package com.school.management.service;

import com.school.management.entity.*;
import com.school.management.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class DataInitializationService implements CommandLineRunner {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private TeacherRepository teacherRepository;
    
    @Autowired
    private PrincipalRepository principalRepository;
    
    @Autowired
    private GradeRepository gradeRepository;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("DataInitializationService starting...");
        System.out.println("Current student count: " + studentRepository.count());
        // Only initialize if no data exists
        if (studentRepository.count() == 0) {
            System.out.println("No data found, initializing sample data...");
            initializeData();
            System.out.println("Sample data initialization completed!");
        } else {
            System.out.println("Data already exists, skipping initialization.");
        }
    }
    
    private void initializeData() {
        // Create Principal
        Principal principal = new Principal();
        principal.setFirstName("Maria");
        principal.setLastName("Petrova");
        principalRepository.save(principal);
        
        // Create Teachers
        List<Teacher> teachers = Arrays.asList(
            createTeacher("Ivan", "Ivanov", "Mathematics"),
            createTeacher("Elena", "Dimitrova", "Physics"),
            createTeacher("Petar", "Stoyanov", "Chemistry"),
            createTeacher("Sofia", "Georgieva", "Biology"),
            createTeacher("Dimitar", "Nikolov", "English"),
            createTeacher("Anna", "Todorova", "History")
        );
        teacherRepository.saveAll(teachers);
        
        // Create Students
        List<Student> students = Arrays.asList(
            createStudent("1234567890", "Alex", "Johnson", "10A", "A"),
            createStudent("2345678901", "Sarah", "Williams", "10A", "A"),
            createStudent("3456789012", "Michael", "Brown", "10A", "B"),
            createStudent("4567890123", "Emily", "Davis", "10B", "A"),
            createStudent("5678901234", "David", "Miller", "10B", "B"),
            createStudent("6789012345", "Lisa", "Wilson", "11A", "A"),
            createStudent("7890123456", "James", "Moore", "11A", "B"),
            createStudent("8901234567", "Jessica", "Taylor", "11B", "A"),
            createStudent("9012345678", "Robert", "Anderson", "11B", "B"),
            createStudent("0123456789", "Amanda", "Thomas", "12A", "A")
        );
        studentRepository.saveAll(students);
        
        // Create Grades
        createSampleGrades(students, teachers);
    }
    
    private Teacher createTeacher(String firstName, String lastName, String subject) {
        Teacher teacher = new Teacher();
        teacher.setFirstName(firstName);
        teacher.setLastName(lastName);
        teacher.setSubject(subject);
        return teacher;
    }
    
    private Student createStudent(String egn, String firstName, String lastName, String className, String section) {
        Student student = new Student();
        student.setEgn(egn);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setClassName(className);
        student.setSection(section);
        return student;
    }
    
    private void createSampleGrades(List<Student> students, List<Teacher> teachers) {
        String[] subjects = {"Mathematics", "Physics", "Chemistry", "Biology", "English", "History"};
        Double[] gradeValues = {2.0, 3.0, 3.5, 4.0, 4.5, 5.0, 5.5, 6.0};
        
        for (Student student : students) {
            for (String subject : subjects) {
                // Create 3-5 random grades for each subject
                int numGrades = 3 + (int)(Math.random() * 3);
                for (int i = 0; i < numGrades; i++) {
                    Grade grade = new Grade();
                    grade.setValue(gradeValues[(int)(Math.random() * gradeValues.length)]);
                    grade.setSubject(subject);
                    grade.setStudent(student);
                    
                    // Find teacher for this subject
                    Teacher teacher = teachers.stream()
                        .filter(t -> t.getSubject().equals(subject))
                        .findFirst()
                        .orElse(teachers.get(0));
                    grade.setTeacher(teacher);
                    
                    gradeRepository.save(grade);
                }
            }
        }
    }
}
