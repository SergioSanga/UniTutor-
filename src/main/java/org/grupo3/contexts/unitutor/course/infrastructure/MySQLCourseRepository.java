package org.grupo3.contexts.unitutor.course.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class MySQLCourseRepository implements CourseRepository {
    @Override
    public Course save(Course course) {
        try {
            String sql = "INSERT INTO Course(name, code, year, module, semester, credits) VALUES (?, ?, ?, ?, ?, ?)";

            Connection conn = ConnectionProvider.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            statement.setString(1, course.getName());
            statement.setString(2, course.getCode());
            statement.setInt(3, course.getYear());
            statement.setInt(4, course.getModule());
            statement.setInt(5, course.getSemester());
            statement.setInt(6, course.getCredits());

            statement.executeUpdate();
            ResultSet result = statement.getGeneratedKeys();

            if (result.next()) {
                course.setId(result.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return course;
    }

    @Override
    public Optional<Course> searchByCode(String code) {
        Course course = null;
        try {
                String sql = "SELECT * FROM Course WHERE code = ?";

            Connection conn = ConnectionProvider.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);

            statement.setString(1, code);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                course = this.toCourse(result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return Optional.ofNullable(course);
    }


    @Override
    public List<Course> serchAllCourse() {
        List<Course> course = new LinkedList<>();
        try {
            String sql = "SELECT * FROM Course";

            Connection conn = ConnectionProvider.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);

            ResultSet results = statement.executeQuery();

            while (results.next()) {
                course.add(this.toCourse(results));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return course;//1
    }

    private Course toCourse(ResultSet resultSet) throws SQLException {
        return Course.createWithId(
                resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3),
                resultSet.getInt(4), resultSet.getInt(5), resultSet.getInt(6), resultSet.getInt(7));
    }
}
