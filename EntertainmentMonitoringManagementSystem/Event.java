package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Event {

    // Database info
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/emmsdb";
    static final String USER = "root"; // change if needed
    static final String PASS = "";     // change if needed

    // Event attributes
    private int eventID;
    private int organizerID;
    private int venueID;
    private String title;
    private String description;
    private Timestamp eventDate;
    private String status;
    private Timestamp createdAt;

    // Constructor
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

    // Display event info
    public void displayEvent() {
        System.out.println("EventID: " + eventID +
                ", OrganizerID: " + organizerID +
                ", VenueID: " + venueID +
                ", Title: " + title +
                ", Description: " + description +
                ", EventDate: " + eventDate +
                ", Status: " + status +
                ", CreatedAt: " + createdAt);
    }

    // Get all events from database
    public static List<Event> getAllEvents() {
        List<Event> events = new ArrayList<Event>();
        Connection conn = null;
        try {
            Class.forName(JDBC_DRIVER);
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "SELECT * FROM event";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {
                Event e = new Event(
                        rs.getInt("EventID"),
                        rs.getInt("OrganizerID"),
                        rs.getInt("VenueID"),
                        rs.getString("Title"),
                        rs.getString("Description"),
                        rs.getTimestamp("EventDate"),
                        rs.getString("Status"),
                        rs.getTimestamp("CreatedAt")
                );
                events.add(e);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        return events;
    }

    // Main method to test
    public static void main(String[] args) {
        List<Event> events = Event.getAllEvents();
        System.out.println("All Events from emmsdb.event table:");
        for(Event e : events) {
            e.displayEvent();
        }
    }
}
