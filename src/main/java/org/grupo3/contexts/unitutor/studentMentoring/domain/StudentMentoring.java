package org.grupo3.contexts.unitutor.studentMentoring.domain;

import java.time.LocalDateTime;

public class StudentMentoring {
    private int studentId;
    private int mentoringId;
    private LocalDateTime registrationDateTime;

    private StudentMentoring(int studentId, int mentoringId, LocalDateTime registrationDateTime) {
        this.studentId = studentId;
        this.mentoringId = mentoringId;
        this.registrationDateTime = registrationDateTime;
    }

    public static StudentMentoring create(int studentId, int mentoringId, LocalDateTime registrationDateTime) {
        return new StudentMentoring(studentId, mentoringId, registrationDateTime);
    }

    public int getStudentId() {
        return studentId;
    }

    public int getMentoringId() {
        return mentoringId;
    }

    public LocalDateTime getRegistrationDateTime() {
        return registrationDateTime;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setMentoringId(int mentoringId) {
        this.mentoringId = mentoringId;
    }

    public void setRegistrationDateTime(LocalDateTime registrationDateTime) {
        this.registrationDateTime = registrationDateTime;
    }

    @Override
    public String toString() {
        return "StudentMentoring{" +
                "studentId=" + studentId +
                ", mentoringId=" + mentoringId +
                ", registrationDateTime=" + registrationDateTime +
                '}';
    }
}
