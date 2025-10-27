package quizapp.dao;

import java.sql.*;
import quizapp.DBConnection;

public class ResultDAO {
    public void saveResult(int userId, int quizId, int score, int total) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO results(user_id, quiz_id, score, total_questions, date_taken) VALUES (?, ?, ?, ?, NOW())";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, quizId);
            ps.setInt(3, score);
            ps.setInt(4, total);
            ps.executeUpdate();
            System.out.println("✅ Result saved to database!");
        } catch (Exception e) {
            System.out.println("❌ Error saving result: " + e.getMessage());
        }
    }
}
