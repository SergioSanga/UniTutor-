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
    record VARCHAR(100) UNIQUE NOT NULL, -- legajo
    registration_date DATE -- fecha_registro
);

-- Course entity
CREATE TABLE IF NOT EXISTS Course ( -- Materia
    course_id BIGINT PRIMARY KEY AUTO_INCREMENT, -- id_materia
    name VARCHAR(100) UNIQUE NOT NULL, -- nombre
    code VARCHAR(100) NOT NULL, -- código
    year INT NOT NULL, -- anio
    semester INT NOT NULL, -- semestre
    module INT NOT NULL, -- modulo
    credits INT NOT NULL -- creditos
);

-- Student-Course relationship
CREATE TABLE StudentCourse ( -- EstudianteMateria
    student_id BIGINT NOT NULL, -- id_estudiante
    course_id BIGINT NOT NULL, -- id_materia
    registration_datetime DATETIME, -- fecha_hora_registro
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- Mentor entity
CREATE TABLE IF NOT EXISTS Mentor ( -- Tutor
    mentor_id BIGINT PRIMARY KEY AUTO_INCREMENT, -- id_tutor
    name VARCHAR(100) NOT NULL, -- nombre
    surname VARCHAR(100) NOT NULL, -- apellido
    email VARCHAR(100) UNIQUE NOT NULL, -- correo
    tuition VARCHAR(100) UNIQUE NOT NULL, -- matricula
    registration_date DATE -- fecha_registro
);

-- Mentoring entity
CREATE TABLE IF NOT EXISTS Mentoring ( -- Tutoria
    mentoring_id BIGINT PRIMARY KEY AUTO_INCREMENT, -- id_tutoria
    name VARCHAR(100) NOT NULL, -- nombre
    modality VARCHAR(100) NOT NULL, -- modalidad
    room INT NOT NULL, -- sala
    meeting_link VARCHAR(200) UNIQUE NOT NULL, -- link_reunion
    mentor_id BIGINT NOT NULL, -- id_tutor
    course_id BIGINT NOT NULL, -- id_materia
    FOREIGN KEY (mentor_id) REFERENCES Mentor(mentor_id),
    FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- Student-Mentoring relationship
CREATE TABLE StudentMentoring ( -- EstudianteTutoria
    student_id BIGINT NOT NULL, -- id_estudiante
    mentoring_id BIGINT NOT NULL, -- id_tutoria
    registration_datetime DATETIME, -- fecha_hora_registro
    PRIMARY KEY (student_id, mentoring_id),
    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (mentoring_id) REFERENCES Mentoring(mentoring_id)
);

INSERT INTO Student(name, surname, email, record, registration_date)
VALUES	('John', 'Doe', 'john.doe@example.com', '123456', '2025-01-01');

SELECT Student.*
FROM Student;

INSERT INTO Course(name, code, year, semester, module, credits)
VALUES	('Software Development I', 'ABC123', 2025, 1, 3, 2);

SELECT Course.*
FROM Course;

INSERT INTO StudentCourse(student_id, course_id, registration_datetime)
VALUES	(1, 1, '2025-05-31 12:39:24');

SELECT StudentCourse.*
FROM StudentCourse;

INSERT INTO Mentor(name, surname, email, tuition, registration_date)
VALUES	('Margaret', 'Jones', 'margaret.jones@example.com', 'ABCDEF', '2025-01-01');

SELECT Mentor.*
FROM Mentor;

INSERT INTO Mentoring(name, modality, room, meeting_link, mentor_id, course_id)
VALUES	('SDI Tutoring Session', 'Virtual', 103, 'https://example.com', 1, 1);

SELECT Mentoring.*
FROM Mentoring;

INSERT INTO StudentMentoring(student_id, mentoring_id, registration_datetime)
VALUES	(1, 1, '2025-05-31 12:39:24');

SELECT StudentMentoring.*
FROM StudentMentoring;
