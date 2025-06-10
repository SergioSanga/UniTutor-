package org.grupo3.contexts.unitutor.mentoring.application;

import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.domain.MentoringRepository;

import java.util.List;

public class AllMentoringSearcher {
    private final MentoringRepository mentoringRepository;

    public AllMentoringSearcher(MentoringRepository mentoringRepository) {
        this.mentoringRepository = mentoringRepository;
    }

    public List<Mentoring> searchAll() {
        return mentoringRepository.searchAllMentorings();
    }

}
