package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Event {
    private int eventID;
    private int organizerID;
    private int venueID;
    private String title;
    private String description;
    private Timestamp eventDate;
    private String status;
    private Timestamp createdAt;

    public Event(int eventID, int organizerID, int venueID, String title, String description, Timestamp eventDate, String status, Timestamp createdAt) {
        this.eventID = eventID;
        this.organizerID = organizerID;
        this.venueID = venueID;
        this.title = title;
        this.description = description;
        this.eventDate = eventDate;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM event");
            while(rs.next()) {
                events.add(new Event(
                        rs.getInt("EventID"),
                        rs.getInt("OrganizerID"),
                        rs.getInt("VenueID"),
                        rs.getString("Title"),
                        rs.getString("Description"),
                        rs.getTimestamp("EventDate"),
                        rs.getString("Status"),
                        rs.getTimestamp("CreatedAt")
                ));
            }
            rs.close(); stmt.close();
        } catch(Exception ex) { ex.printStackTrace(); }
        return events;
    }
}
