package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Ticket {

    // Database info
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/emmsdb";
    static final String USER = "root"; // change if needed
    static final String PASS = "";     // change if needed

    // Ticket attributes
    private int ticketID;
    private int eventID;
    private int userID;
    private String ticketType;
    private double price;
    private Timestamp purchaseDate;
    private String ticketStatus;

    // Constructor
    public Ticket(int ticketID, int eventID, int userID, String ticketType, double price, Timestamp purchaseDate, String ticketStatus) {
        this.ticketID = ticketID;
        this.eventID = eventID;
        this.userID = userID;
        this.ticketType = ticketType;
        this.price = price;
        this.purchaseDate = purchaseDate;
        this.ticketStatus = ticketStatus;
    }

    // Display ticket info
    public void displayTicket() {
        System.out.println("TicketID: " + ticketID +
                ", EventID: " + eventID +
                ", UserID: " + userID +
                ", TicketType: " + ticketType +
                ", Price: " + price +
                ", PurchaseDate: " + purchaseDate +
                ", TicketStatus: " + ticketStatus);
    }

    // Get all tickets from database
    public static List<Ticket> getAllTickets() {
        List<Ticket> tickets = new ArrayList<Ticket>();
        Connection conn = null;
        try {
            Class.forName(JDBC_DRIVER);
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            String sql = "SELECT * FROM ticket";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {
                Ticket t = new Ticket(
                        rs.getInt("TicketID"),
                        rs.getInt("EventID"),
                        rs.getInt("UserID"),
                        rs.getString("TicketType"),
                        rs.getDouble("Price"),
                        rs.getTimestamp("PurchaseDate"),
                        rs.getString("TicketStatus")
                );
                tickets.add(t);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        return tickets;
    }

    // Main method to test
    public static void main(String[] args) {
        List<Ticket> tickets = Ticket.getAllTickets();
        System.out.println("All Tickets from emmsdb.ticket table:");
        for(Ticket t : tickets) {
            t.displayTicket();
        }
    }
}
