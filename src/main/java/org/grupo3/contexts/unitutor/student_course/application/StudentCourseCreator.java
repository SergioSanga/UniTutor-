package org.grupo3.contexts.unitutor.student_course.application;

import org.grupo3.contexts.unitutor.student_course.domain.StudentCourse;
import org.grupo3.contexts.unitutor.student_course.domain.StudentCourseRepository;

import java.time.LocalDateTime;

public class StudentCourseCreator {
    private final StudentCourseRepository repository;

    public StudentCourseCreator(StudentCourseRepository repository) {
        this.repository = repository;
    }

    public StudentCourse create(Integer studentId, int courseId) {
        this.validateStudentId(studentId);
        this.validateCourseId(courseId);

        StudentCourse studentCourseWithoutId = StudentCourse.create(studentId, courseId, LocalDateTime.now());

        return this.repository.save(studentCourseWithoutId);
    }

    private void validateStudentId(Integer studentId) {
        if (studentId < 1) {
            throw new IllegalArgumentException("The student id is invalid.");
        }
    }

    private void validateCourseId(int courseId) {
        if (courseId < 1) {
            throw new IllegalArgumentException("The course id is invalid.");
        }
    }
}