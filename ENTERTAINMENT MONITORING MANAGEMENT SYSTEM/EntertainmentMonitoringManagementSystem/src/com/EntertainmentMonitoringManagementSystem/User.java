package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class User {

    // ===== Fields =====
    private int userID;
    private String username;
    private String passwordHash;
    private String email;
    private String fullName;
    private String role;
    private Timestamp createdAt;
    private Timestamp lastLogin;

    // ===== Default Constructor =====
    public User() {
        // empty constructor
    }

    // ===== Parameterized Constructor =====
    public User(int userID, String username, String passwordHash,
                String email, String fullName, String role,
                Timestamp createdAt, Timestamp lastLogin) {

        this.userID = userID;
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
        this.createdAt = createdAt;
        this.lastLogin = lastLogin;
    }

    // ===== Getters =====
    public int getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public Timestamp getLastLogin() {
        return lastLogin;
    }

    // ===== Database Method =====
    public static List<User> getAllUsers() {

        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM User";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User(
                        rs.getInt("UserID"),
                        rs.getString("Username"),
                        rs.getString("PasswordHash"),
                        rs.getString("Email"),
                        rs.getString("FullName"),
                        rs.getString("Role"),
                        rs.getTimestamp("CreatedAt"),
                        rs.getTimestamp("LastLogin")
                );
                users.add(user);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching users.");
            e.printStackTrace();
        }

        return users;
    }

    // ===== Test Main Method =====
    public static void main(String[] args) {
        List<User> users = getAllUsers();

        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (User u : users) {
                System.out.println(
                        u.getUserID() + " | " +
                        u.getUsername() + " | " +
                        u.getRole()
                );
            }
        }
    }
}
