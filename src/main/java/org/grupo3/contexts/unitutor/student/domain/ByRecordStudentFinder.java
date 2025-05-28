package org.grupo3.contexts.unitutor.student.domain;

public class ByRecordStudentFinder {
    private final StudentRepository studentRepository;

    public ByRecordStudentFinder(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student findByRecord(String record) {
        return studentRepository.searchByRecord(record)
                .orElseThrow(() -> new StudentDoesNotExist());
    }

}
