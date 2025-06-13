package org.grupo3.contexts.unitutor.student_mentoring.application;

import org.grupo3.contexts.unitutor.student_mentoring.domain.StudentMentoring;
import org.grupo3.contexts.unitutor.student_mentoring.domain.StudentMentoringRepository;

import java.time.LocalDateTime;

public class StudentMentoringCreator {
    private final StudentMentoringRepository repository;

    public StudentMentoringCreator(StudentMentoringRepository repository) {
        this.repository = repository;
    }

    public StudentMentoring create(Integer studentId, int mentoringId) {
        this.validateStudentId(studentId);
        this.validateMentoringId(mentoringId);

        StudentMentoring studentMentoringWithoutId = StudentMentoring.create(studentId, mentoringId, LocalDateTime.now());

        return this.repository.save(studentMentoringWithoutId);
    }

    private void validateStudentId(Integer studentId) {
        if (studentId < 1) {
            throw new IllegalArgumentException("The student id is invalid.");
        }
    }

    private void validateMentoringId(int mentoringId) {
        if (mentoringId < 1) {
            throw new IllegalArgumentException("The mentoring id is invalid.");
        }
    }
}
