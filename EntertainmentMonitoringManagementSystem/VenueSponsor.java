package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class VenueSponsor {

    // Database info
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/emmsdb";
    static final String USER = "root"; // change if needed
    static final String PASS = "";     // change if needed

    // VenueSponsor attributes
    private int venueID;
    private int sponsorID;
    private double sponsorshipAmount;
    private Date contractStartDate;
    private Date contractEndDate;

    // Constructor
    public VenueSponsor(int venueID, int sponsorID, double sponsorshipAmount, Date contractStartDate, Date contractEndDate) {
        this.venueID = venueID;
        this.sponsorID = sponsorID;
        this.sponsorshipAmount = sponsorshipAmount;
        this.contractStartDate = contractStartDate;
        this.contractEndDate = contractEndDate;
    }

    // Display info
    public void displayVenueSponsor() {
        System.out.println("VenueID: " + venueID +
                ", SponsorID: " + sponsorID +
                ", SponsorshipAmount: " + sponsorshipAmount +
                ", ContractStartDate: " + contractStartDate +
                ", ContractEndDate: " + contractEndDate);
    }

    // Get all records from database
    public static List<VenueSponsor> getAllVenueSponsors() {
        List<VenueSponsor> list = new ArrayList<VenueSponsor>();
        Connection conn = null;
        try {
            Class.forName(JDBC_DRIVER);
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "SELECT * FROM VenueSponsor";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {
                VenueSponsor vs = new VenueSponsor(
                        rs.getInt("VenueID"),
                        rs.getInt("SponsorID"),
                        rs.getDouble("SponsorshipAmount"),
                        rs.getDate("ContractStartDate"),
                        rs.getDate("ContractEndDate")
                );
                list.add(vs);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    // Main method to test
    public static void main(String[] args) {
        List<VenueSponsor> list = VenueSponsor.getAllVenueSponsors();
        System.out.println("All records from emmsdb.VenueSponsor table:");
        for(VenueSponsor vs : list) {
            vs.displayVenueSponsor();
        }
    }
}
