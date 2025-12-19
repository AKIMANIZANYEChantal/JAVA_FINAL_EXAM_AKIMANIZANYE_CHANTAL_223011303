package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Sponsor {

    // Database info
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/emmsdb";
    static final String USER = "root"; // change if needed
    static final String PASS = "";     // change if needed

    // Sponsor attributes
    private int sponsorID;
    private String sponsorName;
    private String companyType;
    private String contactEmail;
    private String contactPhone;
    private Timestamp createdAt;

    // Constructor
    public Sponsor(int sponsorID, String sponsorName, String companyType, String contactEmail, String contactPhone, Timestamp createdAt) {
        this.sponsorID = sponsorID;
        this.sponsorName = sponsorName;
        this.companyType = companyType;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.createdAt = createdAt;
    }

    // Display sponsor info
    public void displaySponsor() {
        System.out.println("SponsorID: " + sponsorID +
                ", SponsorName: " + sponsorName +
                ", CompanyType: " + companyType +
                ", ContactEmail: " + contactEmail +
                ", ContactPhone: " + contactPhone +
                ", CreatedAt: " + createdAt);
    }

    // Get all sponsors from database
    public static List<Sponsor> getAllSponsors() {
        List<Sponsor> sponsors = new ArrayList<Sponsor>();
        Connection conn = null;
        try {
            Class.forName(JDBC_DRIVER);
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "SELECT * FROM sponsor";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {
                Sponsor s = new Sponsor(
                        rs.getInt("SponsorID"),
                        rs.getString("SponsorName"),
                        rs.getString("CompanyType"),
                        rs.getString("ContactEmail"),
                        rs.getString("ContactPhone"),
                        rs.getTimestamp("CreatedAt")
                );
                sponsors.add(s);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        return sponsors;
    }

    // Main method to test
    public static void main(String[] args) {
        List<Sponsor> sponsors = Sponsor.getAllSponsors();
        System.out.println("All Sponsors from emmsdb.sponsor table:");
        for(Sponsor s : sponsors) {
            s.displaySponsor();
        }
    }
}
