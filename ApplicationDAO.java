package com.collegeadmission.dao;

import com.collegeadmission.config.DBConfig;
import com.collegeadmission.model.Appliaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    public void addApplication(Appliaction app) {
        String sql = "INSERT INTO applications(student_id, course_id, status) VALUES (?, ?, ?)";
        try (Connection con = DBConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, app.getStudentId());
            ps.setInt(2, app.getCourseId());
            ps.setString(3, app.getStatus());
            ps.executeUpdate();
            System.out.println("✅ Application added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Appliaction> getAllApplications() {
        List<Appliaction> list = new ArrayList<>();
        String sql = "SELECT * FROM applications";
        try (Connection con = DBConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Appliaction a = new Appliaction(
                        rs.getInt("app_id"),
                        rs.getInt("student_id"),
                        rs.getInt("course_id"),
                        rs.getString("status")
                );
                list.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
