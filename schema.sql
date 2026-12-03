CREATE DATABASE IF NOT EXISTS assignment_tracker;

USE assignment_tracker;

CREATE TABLE IF NOT EXISTS assignments (
    assignment_id INT AUTO_INCREMENT PRIMARY KEY,
    subject VARCHAR(100) NOT NULL,
    assignment_name VARCHAR(255) NOT NULL,
    description TEXT,
    assigned_date DATE,
    deadline DATE,
    priority VARCHAR(20),
    status VARCHAR(30),
    submission_date DATE
);
