package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class TicketManagementPanel extends JPanel {

    private JTable ticketTable;
    private DefaultTableModel tableModel;
    private Connection connection;

    public TicketManagementPanel() {
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"TicketID", "EventID", "UserID", "TicketType", "Price", "PurchaseDate", "TicketStatus"};
        tableModel = new DefaultTableModel(columns, 0);
        ticketTable = new JTable(tableModel);
        add(new JScrollPane(ticketTable), BorderLayout.CENTER);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        JButton refreshBtn = new JButton("Refresh");
        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");

        buttonPanel.add(refreshBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Action listeners (compiler-compatible)
        refreshBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadTicketsFromDatabase();
            }
        });

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addTicket();
            }
        });

        editBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editTicket();
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteTicket();
            }
        });

        // Load tickets initially
        loadTicketsFromDatabase();
    }

    private void connectDatabase() throws ClassNotFoundException, SQLException {
        if (connection == null || connection.isClosed()) {
            // Use DBConnection class
            connection = DBConnection.getConnection();
            if (connection == null) {
                throw new SQLException("Cannot connect to database.");
            }
        }
    }

    void loadTicketsFromDatabase() {
        tableModel.setRowCount(0);
        try {
            connectDatabase();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM ticket");
            while (rs.next()) {
                Object[] row = {
                        rs.getInt("TicketID"),
                        rs.getInt("EventID"),
                        rs.getInt("UserID"),
                        rs.getString("TicketType"),
                        rs.getDouble("Price"),
                        rs.getTimestamp("PurchaseDate"),
                        rs.getString("TicketStatus")
                };
                tableModel.addRow(row);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading tickets:\n" + ex.getMessage());
        }
    }

    private void addTicket() {
        JTextField eventField = new JTextField();
        JTextField userField = new JTextField();
        JTextField typeField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField purchaseDateField = new JTextField("yyyy-MM-dd HH:mm:ss");
        JTextField statusField = new JTextField();

        Object[] fields = {
                "EventID:", eventField,
                "UserID:", userField,
                "TicketType:", typeField,
                "Price:", priceField,
                "PurchaseDate (yyyy-MM-dd HH:mm:ss):", purchaseDateField,
                "TicketStatus:", statusField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Ticket", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                String sql = "INSERT INTO ticket (EventID, UserID, TicketType, Price, PurchaseDate, TicketStatus) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = connection.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(eventField.getText()));
                pst.setInt(2, Integer.parseInt(userField.getText()));
                pst.setString(3, typeField.getText());
                pst.setDouble(4, Double.parseDouble(priceField.getText()));
                pst.setTimestamp(5, Timestamp.valueOf(purchaseDateField.getText()));
                pst.setString(6, statusField.getText());
                pst.executeUpdate();
                pst.close();
                loadTicketsFromDatabase();
                JOptionPane.showMessageDialog(this, "Ticket added successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding ticket:\n" + ex.getMessage());
            }
        }
    }

    private void editTicket() {
        int row = ticketTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a ticket to edit.");
            return;
        }

        int ticketId = (Integer) tableModel.getValueAt(row, 0);
        JTextField eventField = new JTextField(tableModel.getValueAt(row, 1).toString());
        JTextField userField = new JTextField(tableModel.getValueAt(row, 2).toString());
        JTextField typeField = new JTextField((String) tableModel.getValueAt(row, 3));
        JTextField priceField = new JTextField(tableModel.getValueAt(row, 4).toString());
        JTextField purchaseDateField = new JTextField(tableModel.getValueAt(row, 5).toString());
        JTextField statusField = new JTextField((String) tableModel.getValueAt(row, 6));

        Object[] fields = {
                "EventID:", eventField,
                "UserID:", userField,
                "TicketType:", typeField,
                "Price:", priceField,
                "PurchaseDate (yyyy-MM-dd HH:mm:ss):", purchaseDateField,
                "TicketStatus:", statusField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Ticket", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                String sql = "UPDATE ticket SET EventID=?, UserID=?, TicketType=?, Price=?, PurchaseDate=?, TicketStatus=? WHERE TicketID=?";
                PreparedStatement pst = connection.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(eventField.getText()));
                pst.setInt(2, Integer.parseInt(userField.getText()));
                pst.setString(3, typeField.getText());
                pst.setDouble(4, Double.parseDouble(priceField.getText()));
                pst.setTimestamp(5, Timestamp.valueOf(purchaseDateField.getText()));
                pst.setString(6, statusField.getText());
                pst.setInt(7, ticketId);
                pst.executeUpdate();
                pst.close();
                loadTicketsFromDatabase();
                JOptionPane.showMessageDialog(this, "Ticket updated successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating ticket:\n" + ex.getMessage());
            }
        }
    }

    private void deleteTicket() {
        int row = ticketTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a ticket to delete.");
            return;
        }

        int ticketId = (Integer) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this ticket?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement("DELETE FROM ticket WHERE TicketID=?");
                pst.setInt(1, ticketId);
                pst.executeUpdate();
                pst.close();
                loadTicketsFromDatabase();
                JOptionPane.showMessageDialog(this, "Ticket deleted successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting ticket:\n" + ex.getMessage());
            }
        }
    }

    public void closeConnection() {
        DBConnection.closeConnection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Ticket Management Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(1000, 500);
                frame.setLocationRelativeTo(null);
                frame.setContentPane(new TicketManagementPanel());
                frame.setVisible(true);
            }
        });
    }
}
