package org.grupo3.contexts.unitutor.mentor.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;

import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;

import java.sql.*;
import java.util.Optional;

public class MySQLMentorRepository implements MentorRepository {
    @Override
    public Mentor save(Mentor mentor) {
        Connection connection = null;
        try {
            String sql = "INSERT INTO Mentor(name, surname, email, tuition, registration_date) VALUES (?, ?, ?, ?, ?)";

            connection = ConnectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            statement.setString(1, mentor.getName());
            statement.setString(2, mentor.getSurname());
            statement.setString(3, mentor.getEmail());
            statement.setString(4, mentor.getTuition());
            statement.setDate(5, Date.valueOf(mentor.getRegistrationDate()));

            statement.executeUpdate();
            ResultSet result = statement.getGeneratedKeys();

            if (result.next()) {
                mentor.setMentorID(result.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionProvider.freeConnection(connection);
        }
        return mentor;
    }

    @Override
    public Optional<Mentor> searchByTuition(String tuition) {
        Connection connection = null;
        Mentor mentor = null;
        try {
            String sql = "SELECT * FROM Mentor WHERE tuition = ?";

            connection = ConnectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, tuition);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                mentor = this.toMentor(result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionProvider.freeConnection(connection);
        }
        return Optional.ofNullable(mentor);
    }

    private Mentor toMentor(ResultSet resultSet) throws SQLException {
        return Mentor.createWithId(
                resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3),
                resultSet.getString(4), resultSet.getString(5), resultSet.getDate(6).toLocalDate());
    }
}