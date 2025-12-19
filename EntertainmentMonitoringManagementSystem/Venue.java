package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Venue {

    // Database info
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/emmsdb";
    static final String USER = "root"; // change if needed
    static final String PASS = "";     // change if needed

    // Venue attributes
    private int venueID;
    private String name;
    private String address;
    private int capacity;
    private int managerID;
    private String contactPhone;

    // Constructor
    public Venue(int venueID, String name, String address, int capacity, int managerID, String contactPhone) {
        this.venueID = venueID;
        this.name = name;
        this.address = address;
        this.capacity = capacity;
        this.managerID = managerID;
        this.contactPhone = contactPhone;
    }

    // Display venue info
    public void displayVenue() {
        System.out.println("VenueID: " + venueID + ", Name: " + name + ", Address: " + address + ", Capacity: " + capacity +
                ", ManagerID: " + managerID + ", ContactPhone: " + contactPhone);
    }

    // Get all venues from database
    public static List<Venue> getAllVenues() {
        List<Venue> venues = new ArrayList<Venue>();
        Connection conn = null;
        try {
            Class.forName(JDBC_DRIVER);
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "SELECT * FROM venue";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {
                Venue v = new Venue(
                        rs.getInt("VenueID"),
                        rs.getString("Name"),
                        rs.getString("Address"),
                        rs.getInt("Capacity"),
                        rs.getInt("ManagerID"),
                        rs.getString("ContactPhone")
                );
                venues.add(v);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return venues;
    }

    // Main method to test
    public static void main(String[] args) {
        List<Venue> venues = Venue.getAllVenues();
        System.out.println("All Venues from emmsdb.venue table:");
        for(Venue v : venues) {
            v.displayVenue();
        }
    }
}
