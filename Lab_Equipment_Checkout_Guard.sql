CREATE DATABASE lab_equipment_guard;

USE lab_equipment_guard;

SHOW DATABASES;

USE lab_equipment_guard;

CREATE TABLE equipment (
    equipment_id INT PRIMARY KEY AUTO_INCREMENT,
    equipment_name VARCHAR(100) NOT NULL,
    identification_number VARCHAR(50) UNIQUE NOT NULL,
    total_quantity INT NOT NULL,
    available_quantity INT NOT NULL,
    equipment_condition VARCHAR(30) DEFAULT 'GOOD'
);

SHOW TABLES;

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100) NOT NULL,
    roll_number VARCHAR(30) UNIQUE NOT NULL
);


CREATE TABLE transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    equipment_id INT NOT NULL,
    issue_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(30) DEFAULT 'ISSUED',

    FOREIGN KEY (student_id)
        REFERENCES students(student_id),

    FOREIGN KEY (equipment_id)
        REFERENCES equipment(equipment_id)
);


USE lab_equipment_guard;

INSERT INTO equipment
(equipment_name, identification_number,
total_quantity, available_quantity, equipment_condition)
VALUES
('Laptop', 'LAB101', 10, 10, 'GOOD'),
('Arduino Kit', 'LAB102', 15, 15, 'GOOD'),
('Digital Multimeter', 'LAB103', 8, 8, 'GOOD'),
('Oscilloscope', 'LAB104', 5, 5, 'GOOD');

INSERT INTO students (student_name, roll_number)
VALUES
('Satyam Sharma', '2510992570'),
('Rahul Sharma', '2514992851');

SELECT * FROM equipment;

SELECT * FROM students;

