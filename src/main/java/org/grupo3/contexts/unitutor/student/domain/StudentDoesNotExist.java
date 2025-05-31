package org.grupo3.contexts.unitutor.student.domain;

public final class StudentDoesNotExist extends RuntimeException {
    public StudentDoesNotExist() {
        super("Student does not exist.");
    }
}
