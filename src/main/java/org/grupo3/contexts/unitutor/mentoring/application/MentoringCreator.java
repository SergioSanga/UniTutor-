package org.grupo3.contexts.unitutor.mentoring.application;

import org.grupo3.contexts.unitutor.course.domain.ByCodeCourseFinder;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;
import org.grupo3.contexts.unitutor.mentor.domain.ByTuitionMentorFinder;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.domain.MentoringRepository;

public class MentoringCreator {
    private final MentoringRepository repository;
    private final ByTuitionMentorFinder byTuitionMentorFinder;
    private final ByCodeCourseFinder byCodeCourseFinder;

    public MentoringCreator(MentoringRepository repository, MentorRepository mentorRepository, CourseRepository courseRepository) {
        this.repository = repository;
        this.byTuitionMentorFinder = new ByTuitionMentorFinder(mentorRepository);
        this.byCodeCourseFinder = new ByCodeCourseFinder(courseRepository);
    }

    public Mentoring create(String name, String modality, Integer room, String meetingLink, String tuition, String code) {
        Mentor mentor = this.byTuitionMentorFinder.findByTuition(tuition);
        Course course = this.byCodeCourseFinder.findCourseByCode(code);

        Mentoring mentoringWithoutId = Mentoring.createWithoutId(name, modality, room, meetingLink, mentor.getMentorID(), course.getId());

        System.out.println(mentoringWithoutId);

        return repository.save(mentoringWithoutId);
    }
}
