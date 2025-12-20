package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Venue {
    private int venueID;
    private String name;
    private String address;
    private int capacity;
    private int managerID;
    private String contactPhone;

    public Venue(int venueID, String name, String address, int capacity, int managerID, String contactPhone) {
        this.venueID = venueID;
        this.name = name;
        this.address = address;
        this.capacity = capacity;
        this.managerID = managerID;
        this.contactPhone = contactPhone;
    }

    public static List<Venue> getAllVenues() {
        List<Venue> venues = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM venue");
            while(rs.next()) {
                venues.add(new Venue(
                        rs.getInt("VenueID"),
                        rs.getString("Name"),
                        rs.getString("Address"),
                        rs.getInt("Capacity"),
                        rs.getInt("ManagerID"),
                        rs.getString("ContactPhone")
                ));
            }
            rs.close(); stmt.close();
        } catch(Exception ex) { ex.printStackTrace(); }
        return venues;
    }
}
