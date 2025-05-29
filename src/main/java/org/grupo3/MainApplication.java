package org.grupo3;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;

import org.grupo3.contexts.unitutor.course.domain.CourseRepository;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;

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

        MentorRepository mentorRepository = new MySQLMentorRepository();
        CourseRepository courseRepository = new MySQLCourseRepository();
    }

}
