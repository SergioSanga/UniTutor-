package org.grupo3;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.student.domain.Student;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;
import org.grupo3.contexts.unitutor.student.infrastructure.MySQLStudentRepository;


import java.sql.Connection;
import java.time.LocalDate;
import java.util.Optional;

/**
 * Grupo 3 - UniTutor
 */
public class MainApplication {
    public static void main(String[] args) {
        Connection connection = ConnectionProvider.getConnection();

        if (!(connection == null)) {
            System.out.println("Successfully connected to MySQL database.");
        }
    }
    StudentRepository repository = new StudentRepository() {
        @Override
        public Student save(Student student) {
            return null;
        }

        @Override
        public Optional<Student> searchByRecord(String record) {
            return Optional.empty();
        }
    };
}
