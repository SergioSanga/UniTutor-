package org.grupo3.contexts.unitutor.student.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;

import org.grupo3.contexts.unitutor.student.domain.Student;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;

import java.sql.*;
import java.util.Optional;

public class MySQLStudentRepository implements StudentRepository {
    @Override
    public Student save(Student student) {
        Connection connection = null;
        try {
            String sql = "INSERT INTO Student(name, surname, email, record, registration_date) VALUES (?, ?, ?, ?, ?)";

            connection = ConnectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            statement.setString(1, student.getName());
            statement.setString(2, student.getSurname());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getRecord());
            statement.setDate(5, Date.valueOf(student.getRegistrationDate()));

            statement.executeUpdate();
            ResultSet result = statement.getGeneratedKeys();

            if (result.next()) {
                student.setStudentId(result.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionProvider.freeConnection(connection);
        }
        return student;
    }

    @Override
    public Optional<Student> searchByRecord(String record) {
        Connection connection = null;
        Student student = null;
        try {
            String sql = "SELECT * FROM Student WHERE record = ?";

            connection = ConnectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, record);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                student = this.toStudent(result);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionProvider.freeConnection(connection);
        }
        return Optional.ofNullable(student);
    }

    private Student toStudent(ResultSet resultSet) throws SQLException {
        return Student.createWithId(
                resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3),
                resultSet.getString(4), resultSet.getString(5), resultSet.getDate(6).toLocalDate());
    }
}
