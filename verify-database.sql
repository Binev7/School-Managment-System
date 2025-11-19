-- Verify that the database has been set up correctly
USE school_management;

-- Check if tables exist
SHOW TABLES;

-- Check data counts
SELECT 'Students' as Table_Name, COUNT(*) as Count FROM students
UNION ALL
SELECT 'Teachers', COUNT(*) FROM teachers
UNION ALL
SELECT 'Principals', COUNT(*) FROM principals
UNION ALL
SELECT 'Grades', COUNT(*) FROM grades;

-- Show sample data
SELECT 'Sample Students:' as Info;
SELECT first_name, last_name, egn, class_name, section FROM students LIMIT 5;

SELECT 'Sample Teachers:' as Info;
SELECT first_name, last_name, subject FROM teachers;

SELECT 'Sample Principals:' as Info;
SELECT first_name, last_name FROM principals;

SELECT 'Sample Grades:' as Info;
SELECT s.first_name, s.last_name, g.subject, g.value, g.created_at 
FROM grades g 
JOIN students s ON g.student_egn = s.egn 
LIMIT 10;


