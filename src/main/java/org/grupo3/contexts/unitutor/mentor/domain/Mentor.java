package org.grupo3.contexts.unitutor.mentor.domain;
import java.time.LocalDate;

public class Mentor {

    private int mentorID;
    private String name;
    private String surname;
    private String email;
    private String tuition;
    private LocalDate registrationDate;

    public Mentor(int mentorID, LocalDate registrationDate, String tuition, String email, String name, String surname) {
        this.mentorID = mentorID;
        this.registrationDate = registrationDate;
        this.tuition = tuition;
        this.email = email;
        this.name = name;
        this.surname = surname;
    }

    // Factory method
    public static Mentor create(int mentorID, LocalDate registrationDate, String name, String surname, String email, String tuition) {
        return new Mentor(mentorID, registrationDate, name, surname, email, tuition);
    }

    public int getMentorID() {
        return mentorID;
    }

    public void setMentorID(int mentorID) {
        this.mentorID = mentorID;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getTuition() {
        return tuition;
    }

    public void setTuition(String tuition) {
        this.tuition = tuition;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Mentor{" +
                "mentorID=" + mentorID +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", tuition='" + tuition + '\'' +
                ", registrationDate=" + registrationDate +
                '}';
    }
}