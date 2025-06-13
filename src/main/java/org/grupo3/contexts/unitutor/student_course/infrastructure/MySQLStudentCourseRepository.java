package org.grupo3.contexts.unitutor.student_course.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.student_course.domain.StudentCourse;
import org.grupo3.contexts.unitutor.student_course.domain.StudentCourseRepository;

import java.sql.*;

public class MySQLStudentCourseRepository implements StudentCourseRepository {

    @Override
    public StudentCourse save(StudentCourse studentCourse) {
        Connection connection = null;
        try {
            String sql = "INSERT INTO StudentCourse(student_id, course_id, registration_datetime) VALUES (?, ?, ?)";

            connection = ConnectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            statement.setInt(1, studentCourse.getStudentId());
            statement.setInt(2, studentCourse.getCourseId());
            statement.setTimestamp(3, Timestamp.valueOf(studentCourse.getRegistrationDateTime()));

            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionProvider.freeConnection(connection);
        }
        return studentCourse;
    }

}