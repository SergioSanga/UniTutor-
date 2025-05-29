package org.grupo3.contexts.unitutor.student.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.student.domain.Student;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

public class MySQLStudentRepository implements StudentRepository {

    @Override
    public Student save(Student student) {
        String sql = "INSERT INTO Student(name, surname, email, record) VALUES (?, ?, ?, ?, ?)";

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

        return Optional.empty();
    }
}
