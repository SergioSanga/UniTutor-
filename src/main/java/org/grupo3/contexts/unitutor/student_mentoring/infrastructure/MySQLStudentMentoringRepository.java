package org.grupo3.contexts.unitutor.student_mentoring.infrastructure;

import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;
import org.grupo3.contexts.unitutor.student_mentoring.domain.StudentMentoring;
import org.grupo3.contexts.unitutor.student_mentoring.domain.StudentMentoringRepository;

import java.sql.*;

public class MySQLStudentMentoringRepository implements StudentMentoringRepository {

    @Override
    public StudentMentoring save(StudentMentoring studentMentoring) {
        Connection connection = null;
        try {
            String sql = "INSERT INTO StudentMentoring(student_id, mentoring_id, registration_datetime) VALUES (?, ?, ?)";

            connection = ConnectionProvider.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, studentMentoring.getStudentId());
            statement.setInt(2, studentMentoring.getMentoringId());
            statement.setTimestamp(3, Timestamp.valueOf(studentMentoring.getRegistrationDateTime()));

            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionProvider.freeConnection(connection);
        }
        return studentMentoring;
    }
}
