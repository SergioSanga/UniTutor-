package org.grupo3.contexts.unitutor.mentor.domain;

import java.util.Optional;

public interface MentorRepository {
    Mentor save(Mentor mentor);
    Optional<Mentor> searchByTuition(String tuition);
}

