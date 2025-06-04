package org.grupo3.contexts.unitutor.studentMentoring.domain;

import java.time.LocalDateTime;

public class StudentMentoring {
    private Integer studentId;
    private Integer mentoringId;
    private LocalDateTime registrationDateTime;

    private StudentMentoring(Integer studentId, Integer mentoringId, LocalDateTime registrationDateTime) {
        this.studentId = studentId;
        this.mentoringId = mentoringId;
        this.registrationDateTime = registrationDateTime;
    }

    public static StudentMentoring create(Integer studentId, Integer mentoringId, LocalDateTime registrationDateTime) {
        return new StudentMentoring(studentId, mentoringId, registrationDateTime);
    }

    public Integer getStudentId() {
        return studentId;
    }

    public Integer getMentoringId() {
        return mentoringId;
    }

    public LocalDateTime getRegistrationDateTime() {
        return registrationDateTime;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public void setMentoringId(Integer mentoringId) {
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
