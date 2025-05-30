package org.grupo3.contexts.unitutor.student.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;

import org.grupo3.contexts.unitutor.student.domain.Student;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.Optional;

public class MySQLStudentRepository implements StudentRepository {
    @Override
    public Student save(Student student) {
        String sql = "INSERT INTO Student(name, surname, email, record) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = ConnectionProvider.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            statement.setString(1, student.getName());
            statement.setString(2, student.getSurname());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getRecord());

            statement.executeUpdate();
            ResultSet result = statement.getGeneratedKeys();

            if (result.next()) {
                student.setStudentId(result.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return student;
    }

    @Override
    public Optional<Student> searchByRecord(String record) {
        Student student = null;
        try {
            String sql = "SELECT * FROM Student WHERE record = ?";

            Connection conn = ConnectionProvider.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);

            statement.setString(1, record);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                student = this.toStudent(result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return Optional.ofNullable(student);
    }

    private Student toStudent(ResultSet resultSet) throws SQLException {
        return Student.createWithId(
                resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3),
                resultSet.getString(4), resultSet.getString(5), LocalDate.parse(resultSet.getString(6)));
    }

}
