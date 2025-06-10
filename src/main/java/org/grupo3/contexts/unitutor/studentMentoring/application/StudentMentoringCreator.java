package org.grupo3.contexts.unitutor.studentMentoring.application;

import org.grupo3.contexts.unitutor.student.domain.ByRecordStudentFinder;
import org.grupo3.contexts.unitutor.student.domain.Student;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;
import org.grupo3.contexts.unitutor.studentMentoring.domain.StudentMentoring;
import org.grupo3.contexts.unitutor.studentMentoring.domain.StudentMentoringRepository;

import java.time.LocalDateTime;

public class StudentMentoringCreator {
    private final StudentMentoringRepository repository;
    private final ByRecordStudentFinder studentRepository;

    public StudentMentoringCreator(StudentMentoringRepository repository, StudentRepository studentRepository) {
        this.repository = repository;
        this.studentRepository = new ByRecordStudentFinder(studentRepository);
    }

    public StudentMentoring create(String record, int mentoringId) {
        this.validateRecord(record);
        this.validateMentoringId(mentoringId);

        Student student = this.studentRepository.findByRecord(record);

        StudentMentoring studentMentoringWithoutId = StudentMentoring.create(student.getStudentId(), mentoringId, LocalDateTime.now());

        System.out.println(studentMentoringWithoutId);

        return this.repository.save(studentMentoringWithoutId);
    }

    private void validateRecord(String record) {
        if (record == null || record.trim().isEmpty()) {
            throw new IllegalArgumentException("The record is invalid.");
        }
    }

    private void validateMentoringId(int mentoringId) {
        if (mentoringId < 1) {
            throw new IllegalArgumentException("The mentoring id is invalid.");
        }
    }
}
