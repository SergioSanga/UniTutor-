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
        return null;
    }

    @Override
    public List<Mentoring> searchAllMentorings() {
        List<Mentoring> mentorings = new LinkedList<>();
        try {
            String sql = "SELECT * FROM Mentoring";

            Connection conn = ConnectionProvider.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);

            ResultSet results = statement.executeQuery();

            while (results.next()) {
                mentorings.add(toMentoring(results));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return mentorings;
   }

    private Mentoring toMentoring(ResultSet resultSet) throws SQLException {
        return Mentoring.createWithId(
                resultSet.getInt(1),
                resultSet.getString(2),
                resultSet.getString(3),
                resultSet.getInt(4),
                resultSet.getString(5),
                resultSet.getInt(6),
                resultSet.getInt(7)
        );
    }

}
