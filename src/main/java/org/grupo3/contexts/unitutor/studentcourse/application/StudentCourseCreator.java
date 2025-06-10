package org.grupo3.contexts.unitutor.studentcourse.application;

import org.grupo3.contexts.unitutor.student.domain.ByRecordStudentFinder;
import org.grupo3.contexts.unitutor.student.domain.Student;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;
import org.grupo3.contexts.unitutor.studentcourse.domain.StudentCourse;
import org.grupo3.contexts.unitutor.studentcourse.domain.StudentCourseRepository;

import java.time.LocalDateTime;

public class StudentCourseCreator {
    private final StudentCourseRepository repository;
    private final ByRecordStudentFinder studentRepository;

    public StudentCourseCreator(StudentCourseRepository repository, StudentRepository studentRepository) {
        this.repository = repository;
        this.studentRepository = new ByRecordStudentFinder(studentRepository);
    }

    public StudentCourse create(String record, int courseId) {
        this.validateRecord(record);
        this.validateCourseId(courseId);

        Student student = this.studentRepository.findByRecord(record);

        StudentCourse studentCourseWithoutId = StudentCourse.create(
                student.getStudentId(), courseId, LocalDateTime.now());

        System.out.println(studentCourseWithoutId);

        return this.repository.save(studentCourseWithoutId);
    }

    private void validateRecord(String record) {
        if (record == null || record.trim().isEmpty()) {
            throw new IllegalArgumentException("The record is invalid.");
        }
    }

    private void validateCourseId(int courseId) {
        if (courseId < 1) {
            throw new IllegalArgumentException("The course id is invalid.");
        }
    }
}