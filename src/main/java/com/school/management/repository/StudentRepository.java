package com.school.management.repository;

import com.school.management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    
    Optional<Student> findByFirstNameAndEgn(String firstName, String egn);
    
    Optional<Student> findByFirstName(String firstName);
    
    List<Student> findByClassNameAndSection(String className, String section);
    
    List<Student> findByClassName(String className);
    
    @Query("SELECT DISTINCT s.className FROM Student s ORDER BY s.className")
    List<String> findDistinctClassNames();
    
    @Query("SELECT DISTINCT s.section FROM Student s WHERE s.className = :className ORDER BY s.section")
    List<String> findDistinctSectionsByClassName(@Param("className") String className);
}

