package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class VenueSponsor {
    private int venueID;
    private int sponsorID;
    private double sponsorshipAmount;
    private java.sql.Date contractStartDate;
    private java.sql.Date contractEndDate;

    // Constructor
    public VenueSponsor(int venueID, int sponsorID, double sponsorshipAmount, java.sql.Date contractStartDate, java.sql.Date contractEndDate) {
        this.venueID = venueID;
        this.sponsorID = sponsorID;
        this.sponsorshipAmount = sponsorshipAmount;
        this.contractStartDate = contractStartDate;
        this.contractEndDate = contractEndDate;
    }

    // Getters
    public int getVenueID() { return venueID; }
    public int getSponsorID() { return sponsorID; }
    public double getSponsorshipAmount() { return sponsorshipAmount; }
    public java.sql.Date getContractStartDate() { return contractStartDate; }
    public java.sql.Date getContractEndDate() { return contractEndDate; }

    // Load all VenueSponsor records from DB
    public static List<VenueSponsor> getAllVenueSponsors() {
        List<VenueSponsor> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM venuesponsor");
            while(rs.next()) {
                list.add(new VenueSponsor(
                        rs.getInt("VenueID"),
                        rs.getInt("SponsorID"),
                        rs.getDouble("SponsorshipAmount"),
                        rs.getDate("ContractStartDate"),
                        rs.getDate("ContractEndDate")
                ));
            }
            rs.close();
            stmt.close();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
