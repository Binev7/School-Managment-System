package com.school.management.repository;

import com.school.management.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    
    List<Grade> findByStudentEgn(String studentEgn);
    
    List<Grade> findByStudentEgnAndSubject(String studentEgn, String subject);
    
    List<Grade> findByTeacherId(Long teacherId);
    
    List<Grade> findBySubject(String subject);
    
    @Query("SELECT DISTINCT g.subject FROM Grade g ORDER BY g.subject")
    List<String> findDistinctSubjects();
    
    @Query("SELECT g FROM Grade g WHERE g.student.egn = :studentEgn AND g.subject = :subject ORDER BY g.createdAt DESC")
    List<Grade> findByStudentEgnAndSubjectOrderByCreatedAtDesc(@Param("studentEgn") String studentEgn, @Param("subject") String subject);
}


