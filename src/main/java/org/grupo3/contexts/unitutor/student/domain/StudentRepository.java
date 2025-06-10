package org.grupo3.contexts.unitutor.student.domain;


import java.util.Optional;

public interface StudentRepository {
    Student save(Student student);
    Optional<Student> searchByRecord(String record);
}
