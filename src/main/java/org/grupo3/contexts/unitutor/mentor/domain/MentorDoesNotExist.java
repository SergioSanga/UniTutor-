package org.grupo3.contexts.unitutor.mentor.domain;

public final class MentorDoesNotExist extends RuntimeException {
    public MentorDoesNotExist(Integer mentorId) {
        super(String.format("The mentor <%d> does not exist.", mentorId));
    }
}
