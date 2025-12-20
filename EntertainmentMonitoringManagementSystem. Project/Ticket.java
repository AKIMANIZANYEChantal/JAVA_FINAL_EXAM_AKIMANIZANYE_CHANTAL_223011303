package com.EntertainmentMonitoringManagementSystem;

import java.sql.*;
import java.util.*;

public class Ticket {
    private int ticketID;
    private int eventID;
    private int userID;
    private String ticketType;
    private double price;
    private Timestamp purchaseDate;
    private String ticketStatus;

    public Ticket(int ticketID, int eventID, int userID, String ticketType, double price, Timestamp purchaseDate, String ticketStatus) {
        this.ticketID = ticketID;
        this.eventID = eventID;
        this.userID = userID;
        this.ticketType = ticketType;
        this.price = price;
        this.purchaseDate = purchaseDate;
        this.ticketStatus = ticketStatus;
    }

    public static List<Ticket> getAllTickets() {
        List<Ticket> tickets = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM ticket");
            while(rs.next()) {
                tickets.add(new Ticket(
                        rs.getInt("TicketID"),
                        rs.getInt("EventID"),
                        rs.getInt("UserID"),
                        rs.getString("TicketType"),
                        rs.getDouble("Price"),
                        rs.getTimestamp("PurchaseDate"),
                        rs.getString("TicketStatus")
                ));
            }
            rs.close(); stmt.close();
        } catch(Exception ex) { ex.printStackTrace(); }
        return tickets;
    }
}
