package org.grupo3.contexts.unitutor.mentoring.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.domain.MentoringRepository;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;

public class MySQLMentoringRepository implements MentoringRepository {
    @Override
    public Mentoring save(Mentoring mentoring) {
        Connection connection = null;
        try {
            String sql = "INSERT INTO Mentoring(name, modality, room, meeting_link, mentor_id, course_id) VALUES (?, ?, ?, ?, ?, ?)";

            connection = ConnectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            statement.setString(1, mentoring.getName());
            statement.setString(2, mentoring.getModality());
            statement.setInt(3, mentoring.getRoom());
            statement.setString(4, mentoring.getMeetingLink());
            statement.setInt(5, mentoring.getMentorId());
            statement.setInt(6, mentoring.getCourseId());

            statement.executeUpdate();
            ResultSet result = statement.getGeneratedKeys();

            if (result.next()) {
                mentoring.setMentoringId(result.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionProvider.freeConnection(connection);
        }
        return mentoring;
    }

    @Override
    public List<Mentoring> searchAllMentorings() {
        Connection connection = null;
        List<Mentoring> mentorings = new LinkedList<>();
        try {
            String sql = "SELECT * FROM Mentoring";

            connection = ConnectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet results = statement.executeQuery();

            while (results.next()) {
                mentorings.add(toMentoring(results));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionProvider.freeConnection(connection);
        }
        return mentorings;
   }

    private Mentoring toMentoring(ResultSet resultSet) throws SQLException {
        return Mentoring.createWithId(
                resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3),
                resultSet.getInt(4), resultSet.getString(5), resultSet.getInt(6), resultSet.getInt(7));
    }

}
