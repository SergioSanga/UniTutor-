package org.grupo3.contexts.unitutor.course.domain;

public class CourseDoesNotExist extends RuntimeException {
    public CourseDoesNotExist() {
        super("Course does not exist");
    }
}
