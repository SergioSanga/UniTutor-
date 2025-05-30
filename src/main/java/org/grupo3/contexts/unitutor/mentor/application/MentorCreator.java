package org.grupo3.contexts.unitutor.mentor.application;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;
import java.time.LocalDate;
import java.util.regex.Pattern;

public class MentorCreator {
    public final MentorRepository repository;

    public MentorCreator(MentorRepository repository) {
        this.repository = repository;
    }

    public Mentor create(String name, String surname, String email, String tuition) {
        validateName(name);
        validateSurname(surname);
        validateEmail(email);
        validateTuition(tuition);

        Mentor mentorWithoutId = Mentor.createWithoutId(name, surname, email, tuition, LocalDate.now());
        System.out.println(mentorWithoutId);
        return repository.save(mentorWithoutId);
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The name is invalid.");
        }
    }

    private void validateSurname(String surname) {
        if (surname == null || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("The surname is invalid.");
        }
    }

    private void validateEmail(String email) {
        Pattern pattern = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
        if (email == null || !pattern.matcher(email).matches()) {
            throw new IllegalArgumentException("The email is invalid.");
        }
    }

    private void validateTuition(String tuition) {
        if (tuition == null || tuition.trim().isEmpty()) {
            throw new IllegalArgumentException("The tuition is invalid.");
        }
    }
}