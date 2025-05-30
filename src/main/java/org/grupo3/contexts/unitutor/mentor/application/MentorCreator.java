package org.grupo3.contexts.unitutor.mentor.application;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;

import java.time.LocalDate;

public class MentorCreator {
    public final MentorRepository repository;

    public MentorCreator(MentorRepository repository) {
        this.repository = repository;
    }

    // todavía sin usar el siguiente creator

    public Mentor creator(String name, String surname, String email, String tuition) {
        Mentor mentorWithoutId = Mentor.createWithoutId( name, surname, email, tuition, LocalDate.now());

        System.out.println(mentorWithoutId);

        return repository.save(mentorWithoutId);
    }


}
