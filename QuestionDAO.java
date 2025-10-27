package quizapp.dao;

import java.sql.*;
import java.util.*;
import quizapp.DBConnection;
import quizapp.models.Question;

public class QuestionDAO {
    public List<Question> getRandomQuestions(int quizId, int limit) {
        List<Question> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM questions WHERE quiz_id=? ORDER BY RAND() LIMIT ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, quizId);
            ps.setInt(2, limit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Question q = new Question(
                    rs.getInt("question_id"),
                    rs.getString("question_text"),
                    rs.getString("option_a"),
                    rs.getString("option_b"),
                    rs.getString("option_c"),
                    rs.getString("option_d"),
                    rs.getString("correct_option")
                );
                list.add(q);
            }
        } catch (Exception e) {
            System.out.println("Error fetching questions: " + e.getMessage());
        }
        return list;
    }
}
