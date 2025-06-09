package org.grupo3.contexts.unitutor.mentoring.application;

import org.grupo3.contexts.unitutor.course.domain.ByCodeCourseFinder;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;
import org.grupo3.contexts.unitutor.mentor.domain.ByTuitionMentorFinder;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.domain.MentoringRepository;

import java.util.regex.Pattern;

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
        this.validateName(name);
        this.validateModality(modality);
        this.validateRoom(room);
        this.validateMeetingLink(meetingLink);
        this.validateTuition(tuition);
        this.validateCode(code);

        Mentor mentor = this.byTuitionMentorFinder.findByTuition(tuition);
        Course course = this.byCodeCourseFinder.findCourseByCode(code);

        Mentoring mentoringWithoutId = Mentoring.createWithoutId(name, modality, room, meetingLink, mentor.getMentorID(), course.getId());

        System.out.println(mentoringWithoutId);

        return repository.save(mentoringWithoutId);
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The name is invalid.");
        }
    }

    private void validateModality(String modality) {
        if (modality == null || modality.trim().isEmpty()) {
            throw new IllegalArgumentException("The modality is invalid.");
        }
    }

    private void validateRoom(Integer room) {
        if (room == null || room < 1) {
            throw new IllegalArgumentException("The room is invalid.");
        }
    }

    private void validateMeetingLink(String meetingLink) {
        Pattern pattern = Pattern.compile("^https://[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
        if (meetingLink == null || !pattern.matcher(meetingLink).matches()) {
            throw new IllegalArgumentException("The meeting link is invalid.");
        }
    }

    private void validateTuition(String tuition) {
        if (tuition == null || tuition.trim().isEmpty()) {
            throw new IllegalArgumentException("The tuition is invalid.");
        }
    }

    private void validateCode(String code) {
        Pattern pattern = Pattern.compile("^[A-Z]{3}[1-9]{3}$");
        if (code == null || !pattern.matcher(code).matches()) {
            throw new IllegalArgumentException("The code is invalid.");
        }
    }
}
