package com.school.management.repository;

import com.school.management.entity.Principal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PrincipalRepository extends JpaRepository<Principal, Long> {
    
    Optional<Principal> findByFirstNameAndLastName(String firstName, String lastName);
    
    Optional<Principal> findByFirstName(String firstName);
}

