-- Create database
CREATE DATABASE IF NOT EXISTS UniTutor;

-- Use database
USE UniTutor;

-- Student entity
CREATE TABLE IF NOT EXISTS Student ( -- Estudiante
    student_id BIGINT PRIMARY KEY AUTO_INCREMENT, -- id_estudiante
    name VARCHAR(100) NOT NULL, -- nombre
    surname VARCHAR(100) NOT NULL, -- apellido
    email VARCHAR(100) UNIQUE NOT NULL, -- correo
    enrollment VARCHAR(100) UNIQUE NOT NULL, -- legajo
    registration_date DATE DEFAULT CURRENT_TIMESTAMP -- fecha_registro
);

-- Course entity
CREATE TABLE IF NOT EXISTS Course ( -- Materia
    course_id BIGINT PRIMARY KEY AUTO_INCREMENT, -- id_materia
    name VARCHAR(100) UNIQUE NOT NULL, -- nombre
    year INT NOT NULL, -- anio
    term INT NOT NULL, -- semestre
    module INT NOT NULL, -- modulo
    credits INT NOT NULL -- creditos
);

-- Mentor entity
CREATE TABLE IF NOT EXISTS Mentor ( -- Tutor
    mentor_id BIGINT PRIMARY KEY AUTO_INCREMENT, -- id_tutor
    name VARCHAR(100) NOT NULL, -- nombre
    surname VARCHAR(100) NOT NULL, -- apellido
    email VARCHAR(100) UNIQUE NOT NULL, -- correo
    tuition VARCHAR(100) UNIQUE NOT NULL, -- matricula
    registration_date DATE DEFAULT CURRENT_TIMESTAMP -- fecha_registro
);

-- Mentoring entity
CREATE TABLE IF NOT EXISTS Mentoring ( -- Tutoria
    mentoring_id BIGINT PRIMARY KEY AUTO_INCREMENT, -- id_tutoria
    name VARCHAR(100) NOT NULL, -- nombre
    modality  VARCHAR(50) NOT NULL, -- modalidad
    room INT NOT NULL, -- sala
    meeting_link VARCHAR(200) UNIQUE NOT NULL, -- link_reunion
    mentor_id BIGINT UNIQUE KEY NOT NULL, -- id_tutor
    FOREIGN KEY (mentor_id) REFERENCES Mentor(mentor_id)
);
