-- Drop tables if they exist to allow clean recreation
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS notifications;
DROP TABLE IF EXISTS colleges;
DROP TABLE IF EXISTS careers; -- Note: 'careers' and 'colleges' tables are defined here but not fully used in the initial Java entities.

-- 1. Students Table
CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL, -- Stored as BCrypt hash by Spring Security
    email VARCHAR(100) NOT NULL UNIQUE,
    full_name VARCHAR(100),
    academic_score DECIMAL(5, 2), -- Example: 92.50 for +2 percentage
    stream VARCHAR(50) -- Science, Commerce, Arts
);

-- 2. Notifications Table (For entrance exams and deadlines)
CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    exam_date DATE,
    application_deadline DATE,
    link VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE
);

-- 3. Colleges Table (Simplified)
CREATE TABLE colleges (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    location VARCHAR(100),
    course_offered VARCHAR(255),
    min_cut_off DECIMAL(5, 2)
);

-- Initial Data Insertions
INSERT INTO notifications (title, description, exam_date, application_deadline, link) VALUES
('JEE Main 2024 Phase 2', 'Joint Entrance Examination for Engineering Admissions.', '2024-04-05', '2024-03-12', 'http://jeemain.nta.nic.in'),
('NEET UG 2024', 'National Eligibility cum Entrance Test for Medical Admissions.', '2024-05-05', '2024-03-09', 'http://neet.nic.in'),
('CLAT 2024', 'Common Law Admission Test for Law admissions.', '2024-12-03', '2023-11-13', 'http://consortiumofnlus.ac.in');
