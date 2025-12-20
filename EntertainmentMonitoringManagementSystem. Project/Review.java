package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Review {
    private int reviewID;
    private int eventID;
    private int userID;
    private int rating;
    private String comment;
    private Timestamp createdAt;

    public Review(int reviewID, int eventID, int userID, int rating, String comment, Timestamp createdAt) {
        this.reviewID = reviewID;
        this.eventID = eventID;
        this.userID = userID;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public static List<Review> getAllReviews() {
        List<Review> reviews = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM review");
            while(rs.next()) {
                reviews.add(new Review(
                        rs.getInt("ReviewID"),
                        rs.getInt("EventID"),
                        rs.getInt("UserID"),
                        rs.getInt("Rating"),
                        rs.getString("Comment"),
                        rs.getTimestamp("CreatedAt")
                ));
            }
            rs.close(); stmt.close();
        } catch(Exception ex) { ex.printStackTrace(); }
        return reviews;
    }
}
