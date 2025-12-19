package com.EntertainmentMonitoringManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDB {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/emmsdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "javauser", "javapass"
            );
            System.out.println("✅ Connected to MySQL successfully!");
            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("⚠️ MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("⚠️ Cannot connect to MySQL. Check server, credentials, and port.");
            e.printStackTrace();
        }
    }
}


