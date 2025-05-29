package org.grupo3.contexts.unitutor.mentor.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.domain.MentorRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Optional;

public class MySQLMentorRepository implements MentorRepository {
    @Override
    public Mentor save(Mentor mentor) {
        try {
            String sql = "INSERT INTO Mentor(name, surname, email, tuition) VALUES (?, ?, ?, ?)";

            Connection conn = ConnectionProvider.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            statement.setString(1, mentor.getName());
            statement.setString(2, mentor.getSurname());
            statement.setString(3, mentor.getEmail());
            statement.setString(4, mentor.getTuition());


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
        return Optional.empty();
    }


}