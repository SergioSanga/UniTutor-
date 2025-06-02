package org.grupo3.contexts.unitutor.mentor.domain;

public final class MentorDoesNotExist extends RuntimeException {
    public MentorDoesNotExist() {
        super("Mentor does not exist.");
    }
}
