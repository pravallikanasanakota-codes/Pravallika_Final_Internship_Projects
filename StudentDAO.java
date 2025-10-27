package com.collegeadmission.dao;

import java.sql.*;
import java.util.*;
import com.collegeadmission.model.Student;
import com.collegeadmission.util.DBConnection;

public class StudentDAO {

    // ✅ Add a student to the DB
    public void addStudent(Student s) {
        String query = "INSERT INTO students (first_name, last_name, email, hs_percentage, entrance_score) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setString(3, s.getEmail());
            ps.setDouble(4, s.getHsPercentage());
            ps.setDouble(5, s.getEntranceScore());

            ps.executeUpdate();
            System.out.println("✅ Student added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Retrieve all students
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("student_id");
                String fname = rs.getString("first_name");
                String lname = rs.getString("last_name");
                String email = rs.getString("email");
                double hs = rs.getDouble("hs_percentage");
                double es = rs.getDouble("entrance_score");

                students.add(new Student(id, fname, lname, email, hs, es));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }
}
