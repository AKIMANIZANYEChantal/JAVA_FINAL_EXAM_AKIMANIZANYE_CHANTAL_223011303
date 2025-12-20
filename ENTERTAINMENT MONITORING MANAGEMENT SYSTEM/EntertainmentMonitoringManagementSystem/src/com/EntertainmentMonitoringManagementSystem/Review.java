package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Review {

    // Database info
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/emmsdb";
    static final String USER = "root"; // change if needed
    static final String PASS = "";     // change if needed

    // Review attributes
    private int reviewID;
    private int eventID;
    private int userID;
    private int rating;
    private String comment;
    private Timestamp createdAt;

    // Constructor
    public Review(int reviewID, int eventID, int userID, int rating, String comment, Timestamp createdAt) {
        this.reviewID = reviewID;
        this.eventID = eventID;
        this.userID = userID;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    // Display review info
    public void displayReview() {
        System.out.println("ReviewID: " + reviewID +
                ", EventID: " + eventID +
                ", UserID: " + userID +
                ", Rating: " + rating +
                ", Comment: " + comment +
                ", CreatedAt: " + createdAt);
    }

    // Get all reviews from database
    public static List<Review> getAllReviews() {
        List<Review> reviews = new ArrayList<Review>();
        Connection conn = null;
        try {
            Class.forName(JDBC_DRIVER);
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "SELECT * FROM review";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {
                Review r = new Review(
                        rs.getInt("ReviewID"),
                        rs.getInt("EventID"),
                        rs.getInt("UserID"),
                        rs.getInt("Rating"),
                        rs.getString("Comment"),
                        rs.getTimestamp("CreatedAt")
                );
                reviews.add(r);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        return reviews;
    }

    // Main method to test
    public static void main(String[] args) {
        List<Review> reviews = Review.getAllReviews();
        System.out.println("All Reviews from emmsdb.review table:");
        for(Review r : reviews) {
            r.displayReview();
        }
    }
}
