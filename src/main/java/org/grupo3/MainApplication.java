package org.grupo3;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.mentor.application.MentorCreator;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;
import org.grupo3.contexts.unitutor.mentor.infrastructure.MySQLMentorRepository;

import java.sql.Connection;

/**
 * Grupo 3 - UniTutor
 */
public class MainApplication {
    public static void main(String[] args) {
        Connection connection = ConnectionProvider.getConnection();

        if (!(connection == null)) {
            System.out.println("Successfully connected to MySQL database.");
        }
    }
    MentorRepository repository = new MySQLMentorRepository();

    MentorCreator mentorCreator = new MentorCreator(repository);

}
