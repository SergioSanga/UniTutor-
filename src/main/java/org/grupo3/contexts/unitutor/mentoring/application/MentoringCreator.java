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
        Mentor mentor = this.ensureMentorExists(tuition);
        Course course = this.ensureCourseExists(code);

        Mentoring mentoringWithoutId = Mentoring.createWithoutId(name, modality, room, meetingLink, mentor.getMentorID(), course.getId());

        System.out.println(mentoringWithoutId);

        return repository.save(mentoringWithoutId);
    }

    private Mentor ensureMentorExists(String tuition) {
        return this.byTuitionMentorFinder.findByTuition(tuition);
    }

    private Course ensureCourseExists(String code) {
        return this.byCodeCourseFinder.findCourseByCode(code);
    }
}
