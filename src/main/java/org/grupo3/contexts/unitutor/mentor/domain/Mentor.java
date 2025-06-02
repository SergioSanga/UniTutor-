package org.grupo3.contexts.unitutor.mentor.domain;
import java.time.LocalDate;

public class Mentor {

    private Integer mentorID;
    private String name;
    private String surname;
    private String email;
    private String tuition;
    private LocalDate registrationDate;


    private Mentor(Integer mentorID, String name, String surname, String email, String tuition, LocalDate registrationDate) {
        this.mentorID = mentorID;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.tuition = tuition;
        this.registrationDate = registrationDate;
    }

    public static Mentor createWithId(Integer mentorID, String name, String surname, String email, String tuition, LocalDate registrationDate) {
        return new Mentor(mentorID, name, surname, email, tuition, registrationDate);
    }

    public static Mentor createWithoutId(String name, String surname, String email, String tuition, LocalDate registrationDate) {
        return new Mentor(null, name, surname, email, tuition, registrationDate);
    }

    public Integer getMentorID() {
        return mentorID;
    }

    public void setMentorID(Integer mentorID) {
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