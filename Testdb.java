package com.collegeadmission.pandu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.collegeadmission.config.DBConfig;

public class Testdb {
    public static void main(String[] args) {
        Connection con = DBConfig.getConnection();
        if (con != null)
            System.out.println(" Database connection successful!");
        else
            System.out.println(" Database connection failed!");
    }
}
