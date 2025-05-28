package org.grupo3.contexts.unitutor.student.domain;

import java.time.LocalDate;

public class Student {
    private int studentId;
    private String name;
    private String surname;
    private String email;
    private String record;
    private LocalDate registrationDate;

    private Student(int studentId, String name, String surname, String email, String record, LocalDate registrationDate) {
        this.studentId = studentId;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.record = record;
        this.registrationDate = registrationDate;
    }
    // Factory method
    public static Student createWithoutId(String name, String surname, String email, String record, LocalDate registrationDate) {
        return new Student(0, name, surname, email, record, registrationDate);
    }

    public static Student createWithId(int studentId, String name, String surname, String email, String record, LocalDate registrationDate) {
        return new Student(studentId, name, surname, email, record, registrationDate);
    }

    // Getters
    public int getStudentId() {

        return studentId;
    }

    public String getName() {

        return name;
    }

    public String getSurname() {

        return surname;
    }

    public String getEmail() {

        return email;
    }

    public String getRecord() {
        return record;
    }

    public LocalDate getRegistrationDate() {

        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void setRecord(String record) {
        this.record = record;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", record='" + record + '\'' +
                ", registrationDate=" + registrationDate +
                '}';
    }
}