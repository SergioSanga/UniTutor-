package org.grupo3.contexts.unitutor.mentor.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;

import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;

import java.sql.*;
import java.util.Optional;

public class MySQLMentorRepository implements MentorRepository {
    @Override
    public Mentor save(Mentor mentor) {
        try {
            String sql = "INSERT INTO Mentor(name, surname, email, tuition, registration_date) VALUES (?, ?, ?, ?, ?)";

            Connection conn = ConnectionProvider.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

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
        }
        return mentor;
    }

    @Override
    public Optional<Mentor> searchByTuition(String tuition) {
        Mentor mentor = null;
        try {
            String sql = "SELECT * FROM Mentor WHERE tuition = ?";

            Connection conn = ConnectionProvider.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);

            statement.setString(1, tuition);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                mentor = this.toMentor(result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return Optional.ofNullable(mentor);
    }

    private Mentor toMentor(ResultSet resultSet) throws SQLException {
        return Mentor.createWithId(
                resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3),
                resultSet.getString(4), resultSet.getString(5), resultSet.getDate(6).toLocalDate());
    }
}