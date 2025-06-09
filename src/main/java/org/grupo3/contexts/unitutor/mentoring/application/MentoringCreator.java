package org.grupo3.contexts.unitutor.mentoring.application;

import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.domain.MentoringRepository;

public class MentoringCreator {
    private final MentoringRepository repository;

    public MentoringCreator(MentoringRepository repository) {
        this.repository = repository;
    }

    public Mentoring create(String name, String modality, Integer room, String meetingLink, Integer mentorId, Integer courseId) {
        Mentoring mentoringWithoutId = Mentoring.createWithoutId(name, modality, room, meetingLink, mentorId, courseId);

        System.out.println(mentoringWithoutId);

        return repository.save(mentoringWithoutId);
    }
}
