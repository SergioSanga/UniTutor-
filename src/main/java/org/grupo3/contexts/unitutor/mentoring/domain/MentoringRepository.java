package org.grupo3.contexts.unitutor.mentoring.domain;

import java.util.List;

public interface MentoringRepository {
    Mentoring save(Mentoring mentoring);
    List<Mentoring> searchAllMentorings();

}
