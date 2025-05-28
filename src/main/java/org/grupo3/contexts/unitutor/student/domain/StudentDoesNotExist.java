package org.grupo3.contexts.unitutor.student.domain;

public class StudentDoesNotExist extends RuntimeException {
    public StudentDoesNotExist() {
        super("Student does not exist.");
    }
}
