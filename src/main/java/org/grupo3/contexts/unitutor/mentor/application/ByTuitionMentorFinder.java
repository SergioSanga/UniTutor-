package org.grupo3.contexts.unitutor.mentor.application;

import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorDoesNotExist;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;

public class ByTuitionMentorFinder {
    private final MentorRepository repository;

    public ByTuitionMentorFinder(MentorRepository repository) {
        this.repository = repository;
    }

    public Mentor findByTuition(String tuition) {
        return repository.searchByTuition(tuition)
                .orElseThrow(() -> new MentorDoesNotExist());
    }
}
