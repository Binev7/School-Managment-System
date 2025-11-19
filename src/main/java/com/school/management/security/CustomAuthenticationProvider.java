package com.school.management.security;

import com.school.management.entity.Principal;
import com.school.management.entity.Student;
import com.school.management.entity.Teacher;
import com.school.management.repository.PrincipalRepository;
import com.school.management.repository.StudentRepository;
import com.school.management.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private TeacherRepository teacherRepository;
    
    @Autowired
    private PrincipalRepository principalRepository;
    
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        try {
            String username = authentication.getName();
            String password = authentication.getCredentials().toString();
            
            System.out.println("Attempting authentication for username: " + username + ", password: " + password);
            
            // Try to find as student first
            try {
                var students = studentRepository.findAll();
                System.out.println("Found " + students.size() + " students");
                for (Student student : students) {
                    System.out.println("Checking student: " + student.getFirstName() + " with EGN: " + student.getEgn());
                    if (student.getFirstName().equals(username) && student.getEgn().equals(password)) {
                        System.out.println("Student authentication successful!");
                        CustomUserDetails userDetails = new CustomUserDetails(student.getFirstName(), student.getEgn(), "STUDENT", "Student");
                        return new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());
                    }
                }
            } catch (Exception e) {
                System.out.println("Error checking students: " + e.getMessage());
            }
            
            // Try to find as teacher
            try {
                var teachers = teacherRepository.findAll();
                System.out.println("Found " + teachers.size() + " teachers");
                for (Teacher teacher : teachers) {
                    System.out.println("Checking teacher: " + teacher.getFirstName() + " with subject: " + teacher.getSubject());
                    if (teacher.getFirstName().equals(username) && teacher.getSubject().equals(password)) {
                        System.out.println("Teacher authentication successful!");
                        CustomUserDetails userDetails = new CustomUserDetails(teacher.getFirstName(), teacher.getSubject(), "TEACHER", "Teacher");
                        return new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());
                    }
                }
            } catch (Exception e) {
                System.out.println("Error checking teachers: " + e.getMessage());
            }
            
            // Try to find as principal
            try {
                var principals = principalRepository.findAll();
                System.out.println("Found " + principals.size() + " principals");
                for (Principal principal : principals) {
                    System.out.println("Checking principal: " + principal.getFirstName() + " with last name: " + principal.getLastName());
                    if (principal.getFirstName().equals(username) && principal.getLastName().equals(password)) {
                        System.out.println("Principal authentication successful!");
                        CustomUserDetails userDetails = new CustomUserDetails(principal.getFirstName(), principal.getLastName(), "PRINCIPAL", "Principal");
                        return new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());
                    }
                }
            } catch (Exception e) {
                System.out.println("Error checking principals: " + e.getMessage());
            }
            
            System.out.println("Authentication failed for username: " + username);
            throw new BadCredentialsException("Invalid username or password");
        } catch (Exception e) {
            System.out.println("Authentication error: " + e.getMessage());
            e.printStackTrace();
            throw new BadCredentialsException("Authentication failed: " + e.getMessage());
        }
    }
    
    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
