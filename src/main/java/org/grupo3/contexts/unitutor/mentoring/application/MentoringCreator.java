package org.grupo3.contexts.unitutor.mentoring.application;

import org.grupo3.contexts.unitutor.mentor.domain.ByTuitionMentorFinder;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.domain.MentoringRepository;

public class MentoringCreator {
    private final MentoringRepository repository;
    private final ByTuitionMentorFinder byTuitionMentorFinder;

    public MentoringCreator(MentoringRepository repository, MentorRepository mentorRepository) {
        this.repository = repository;
        this.byTuitionMentorFinder = new ByTuitionMentorFinder(mentorRepository);
    }

    public Mentoring create(String name, String modality, Integer room, String meetingLink, String tuition) {
        Mentor mentor = this.ensureMentorExists(tuition);

        Mentoring mentoringWithoutId = Mentoring.createWithoutId(name, modality, room, meetingLink, mentor.getMentorID(), null);

        System.out.println(mentoringWithoutId);

        return repository.save(mentoringWithoutId);
    }

    private Mentor ensureMentorExists(String tuition) {
        return this.byTuitionMentorFinder.findByTuition(tuition);
    }
}
