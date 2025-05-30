package org.grupo3;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.course.application.CourseCreator;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;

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

    CourseRepository repository = new MySQLCourseRepository();
    CourseCreator courseCreator = new CourseCreator(repository);

}
