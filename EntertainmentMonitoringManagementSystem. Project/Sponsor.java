package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Sponsor {
    private int sponsorID;
    private String sponsorName;
    private String companyType;
    private String contactEmail;
    private String contactPhone;
    private Timestamp createdAt;

    public Sponsor(int sponsorID, String sponsorName, String companyType, String contactEmail, String contactPhone, Timestamp createdAt) {
        this.sponsorID = sponsorID;
        this.sponsorName = sponsorName;
        this.companyType = companyType;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.createdAt = createdAt;
    }

    public static List<Sponsor> getAllSponsors() {
        List<Sponsor> sponsors = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM sponsor");
            while(rs.next()) {
                sponsors.add(new Sponsor(
                        rs.getInt("SponsorID"),
                        rs.getString("SponsorName"),
                        rs.getString("CompanyType"),
                        rs.getString("ContactEmail"),
                        rs.getString("ContactPhone"),
                        rs.getTimestamp("CreatedAt")
                ));
            }
            rs.close(); stmt.close();
        } catch(Exception ex) { ex.printStackTrace(); }
        return sponsors;
    }
}
