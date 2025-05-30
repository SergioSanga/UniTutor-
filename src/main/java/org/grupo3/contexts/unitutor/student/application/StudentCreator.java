package org.grupo3.contexts.unitutor.student.application;
import org.grupo3.contexts.unitutor.student.domain.Student;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class StudentCreator {
    public final StudentRepository repository;

    public StudentCreator(StudentRepository repository) {
        this.repository = repository;
    }

    public Student creator(String name, String surname, String email, String record) {
        validateName(name);
        validateSurname(surname);
        validateEmail(email);
        validateRecord(record);

        Student studentWithoutId = Student.createWithoutId(
                name, surname, email, record, LocalDate.now()
        );

        System.out.println(studentWithoutId);

        return repository.save(studentWithoutId);
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The name is invalid.");
        }
    }

    private void validateSurname(String surname) {
        if (surname == null || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("The last name is invalid.");
        }
    }

    private void validateEmail(String email) {
        Pattern pattern = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
        if (email == null || !pattern.matcher(email).matches()) {
            throw new IllegalArgumentException("the email is invalid.");
        }
    }

    private void validateRecord(String record) {
        if (record == null || record.trim().isEmpty()) {
            throw new IllegalArgumentException("the file is invalid.");
        }
    }
}
