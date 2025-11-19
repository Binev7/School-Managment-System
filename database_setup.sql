-- School Management System Database Setup
-- Run this script in MariaDB to create the database

-- Create the database
CREATE DATABASE IF NOT EXISTS school_management 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Use the database
USE school_management;

-- Create students table
CREATE TABLE IF NOT EXISTS students (
    egn VARCHAR(10) PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    class_name VARCHAR(20) NOT NULL,
    section VARCHAR(10) NOT NULL
);

-- Create teachers table
CREATE TABLE IF NOT EXISTS teachers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    subject VARCHAR(100) NOT NULL UNIQUE
);

-- Create principals table
CREATE TABLE IF NOT EXISTS principals (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL
);

-- Create grades table
CREATE TABLE IF NOT EXISTS grades (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    value DECIMAL(3,1) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    student_egn VARCHAR(10),
    teacher_id BIGINT,
    FOREIGN KEY (student_egn) REFERENCES students(egn) ON DELETE CASCADE,
    FOREIGN KEY (teacher_id) REFERENCES teachers(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_student_class ON students(class_name);
CREATE INDEX idx_student_section ON students(section);
CREATE INDEX idx_grade_subject ON grades(subject);
CREATE INDEX idx_grade_student ON grades(student_egn);
CREATE INDEX idx_grade_teacher ON grades(teacher_id);
CREATE INDEX idx_grade_created_at ON grades(created_at);

-- Insert sample data
INSERT INTO principals (first_name, last_name) VALUES ('Maria', 'Petrova');

INSERT INTO teachers (first_name, last_name, subject) VALUES 
('Ivan', 'Ivanov', 'Mathematics'),
('Elena', 'Dimitrova', 'Physics'),
('Petar', 'Stoyanov', 'Chemistry'),
('Sofia', 'Georgieva', 'Biology'),
('Dimitar', 'Nikolov', 'English'),
('Anna', 'Todorova', 'History');

INSERT INTO students (egn, first_name, last_name, class_name, section) VALUES 
('1234567890', 'Alex', 'Johnson', '10A', 'A'),
('2345678901', 'Sarah', 'Williams', '10A', 'A'),
('3456789012', 'Michael', 'Brown', '10A', 'B'),
('4567890123', 'Emily', 'Davis', '10B', 'A'),
('5678901234', 'David', 'Miller', '10B', 'B'),
('6789012345', 'Lisa', 'Wilson', '11A', 'A'),
('7890123456', 'James', 'Moore', '11A', 'B'),
('8901234567', 'Jessica', 'Taylor', '11B', 'A'),
('9012345678', 'Robert', 'Anderson', '11B', 'B'),
('0123456789', 'Amanda', 'Thomas', '12A', 'A');

-- Insert sample grades
INSERT INTO grades (value, subject, student_egn, teacher_id) VALUES 
-- Mathematics grades
(5.5, 'Mathematics', '1234567890', 1),
(4.0, 'Mathematics', '1234567890', 1),
(6.0, 'Mathematics', '1234567890', 1),
(4.5, 'Mathematics', '2345678901', 1),
(5.0, 'Mathematics', '2345678901', 1),
(3.5, 'Mathematics', '3456789012', 1),
(4.0, 'Mathematics', '3456789012', 1),

-- Physics grades
(5.0, 'Physics', '1234567890', 2),
(4.5, 'Physics', '1234567890', 2),
(5.5, 'Physics', '2345678901', 2),
(4.0, 'Physics', '2345678901', 2),
(3.0, 'Physics', '3456789012', 2),
(4.5, 'Physics', '3456789012', 2),

-- Chemistry grades
(4.0, 'Chemistry', '1234567890', 3),
(5.0, 'Chemistry', '1234567890', 3),
(3.5, 'Chemistry', '2345678901', 3),
(4.5, 'Chemistry', '2345678901', 3),
(5.5, 'Chemistry', '3456789012', 3),
(4.0, 'Chemistry', '3456789012', 3),

-- Biology grades
(5.0, 'Biology', '1234567890', 4),
(4.5, 'Biology', '1234567890', 4),
(4.0, 'Biology', '2345678901', 4),
(5.5, 'Biology', '2345678901', 4),
(3.5, 'Biology', '3456789012', 4),
(4.0, 'Biology', '3456789012', 4),

-- English grades
(5.5, 'English', '1234567890', 5),
(6.0, 'English', '1234567890', 5),
(4.5, 'English', '2345678901', 5),
(5.0, 'English', '2345678901', 5),
(4.0, 'English', '3456789012', 5),
(5.5, 'English', '3456789012', 5),

-- History grades
(4.0, 'History', '1234567890', 6),
(4.5, 'History', '1234567890', 6),
(5.0, 'History', '2345678901', 6),
(4.0, 'History', '2345678901', 6),
(3.5, 'History', '3456789012', 6),
(4.5, 'History', '3456789012', 6);

-- Show the created data
SELECT 'Database setup completed successfully!' as Status;
SELECT COUNT(*) as 'Total Students' FROM students;
SELECT COUNT(*) as 'Total Teachers' FROM teachers;
SELECT COUNT(*) as 'Total Principals' FROM principals;
SELECT COUNT(*) as 'Total Grades' FROM grades;


