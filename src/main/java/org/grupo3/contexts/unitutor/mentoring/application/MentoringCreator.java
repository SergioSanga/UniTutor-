package org.grupo3.contexts.unitutor.mentoring.application;

import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.domain.MentoringRepository;

import java.util.regex.Pattern;

public class MentoringCreator {
    private final MentoringRepository repository;

    public MentoringCreator(MentoringRepository repository) {
        this.repository = repository;
    }

    public Mentoring create(String name, String modality, Integer room, String meetingLink, Integer mentorId, Integer courseId) {
        this.validateName(name);
        this.validateModality(modality);
        this.validateRoom(room);
        this.validateMeetingLink(meetingLink);

        Mentoring mentoringWithoutId = Mentoring.createWithoutId(name, modality, room, meetingLink, mentorId, courseId);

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
}
