package com.school.management.service;

import com.school.management.security.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    
    public String getRedirectUrl(Authentication authentication) {
        if (authentication.getPrincipal() instanceof CustomUserDetails) {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            String role = userDetails.getRole();
            
            return switch (role) {
                case "STUDENT" -> "/student/dashboard";
                case "TEACHER" -> "/teacher/dashboard";
                case "PRINCIPAL" -> "/principal/dashboard";
                default -> "/login";
            };
        }
        return "/login";
    }
}
