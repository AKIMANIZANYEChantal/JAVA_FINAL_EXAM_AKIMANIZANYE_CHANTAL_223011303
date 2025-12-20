package com.EntertainmentMonitoringManagementSystem;



import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class VenueManagementPanel extends JPanel {

    private JTable venueTable;
    private DefaultTableModel tableModel;
    private Connection connection;

    public VenueManagementPanel() {
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"VenueID", "Name", "Address", "Capacity", "ManagerID", "ContactPhone"};
        tableModel = new DefaultTableModel(columns, 0);
        venueTable = new JTable(tableModel);
        add(new JScrollPane(venueTable), BorderLayout.CENTER);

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

        // Action listeners
        refreshBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { loadVenuesFromDatabase(); }
        });

        addBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { addVenue(); }
        });

        editBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { editVenue(); }
        });

        deleteBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { deleteVenue(); }
        });

        // Load initially
        loadVenuesFromDatabase();
    }

    private void connectDatabase() throws ClassNotFoundException, SQLException {
        if(connection == null || connection.isClosed()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/emmsdb",
                    "root", // DB username
                    ""      // DB password
            );
        }
    }

    private void loadVenuesFromDatabase() {
        tableModel.setRowCount(0); // Clear table
        try {
            connectDatabase();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM venue");
            while(rs.next()) {
                Object[] row = {
                        rs.getInt("VenueID"),
                        rs.getString("Name"),
                        rs.getString("Address"),
                        rs.getInt("Capacity"),
                        rs.getInt("ManagerID"),
                        rs.getString("ContactPhone")
                };
                tableModel.addRow(row);
            }
            rs.close(); stmt.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading venues:\n" + ex.getMessage());
        }
    }

    private void addVenue() {
        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField capacityField = new JTextField();
        JTextField managerField = new JTextField();
        JTextField phoneField = new JTextField();

        Object[] fields = {
                "Name:", nameField,
                "Address:", addressField,
                "Capacity:", capacityField,
                "ManagerID:", managerField,
                "ContactPhone:", phoneField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Venue", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "INSERT INTO venue (Name, Address, Capacity, ManagerID, ContactPhone) VALUES (?, ?, ?, ?, ?)"
                );
                pst.setString(1, nameField.getText());
                pst.setString(2, addressField.getText());
                pst.setInt(3, Integer.parseInt(capacityField.getText()));
                pst.setInt(4, Integer.parseInt(managerField.getText()));
                pst.setString(5, phoneField.getText());
                pst.executeUpdate();
                pst.close();
                loadVenuesFromDatabase();
                JOptionPane.showMessageDialog(this, "Venue added successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding venue:\n" + ex.getMessage());
            }
        }
    }

    private void editVenue() {
        int row = venueTable.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Select a venue to edit."); return; }

        int venueId = (int) tableModel.getValueAt(row, 0);
        JTextField nameField = new JTextField((String) tableModel.getValueAt(row,1));
        JTextField addressField = new JTextField((String) tableModel.getValueAt(row,2));
        JTextField capacityField = new JTextField(tableModel.getValueAt(row,3).toString());
        JTextField managerField = new JTextField(tableModel.getValueAt(row,4).toString());
        JTextField phoneField = new JTextField((String) tableModel.getValueAt(row,5));

        Object[] fields = {
                "Name:", nameField,
                "Address:", addressField,
                "Capacity:", capacityField,
                "ManagerID:", managerField,
                "ContactPhone:", phoneField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Venue", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "UPDATE venue SET Name=?, Address=?, Capacity=?, ManagerID=?, ContactPhone=? WHERE VenueID=?"
                );
                pst.setString(1, nameField.getText());
                pst.setString(2, addressField.getText());
                pst.setInt(3, Integer.parseInt(capacityField.getText()));
                pst.setInt(4, Integer.parseInt(managerField.getText()));
                pst.setString(5, phoneField.getText());
                pst.setInt(6, venueId);
                pst.executeUpdate();
                pst.close();
                loadVenuesFromDatabase();
                JOptionPane.showMessageDialog(this, "Venue updated successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating venue:\n" + ex.getMessage());
            }
        }
    }

    private void deleteVenue() {
        int row = venueTable.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Select a venue to delete."); return; }

        int venueId = (int) tableModel.getValueAt(row,0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this venue?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if(confirm == JOptionPane.YES_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement("DELETE FROM venue WHERE VenueID=?");
                pst.setInt(1, venueId);
                pst.executeUpdate();
                pst.close();
                loadVenuesFromDatabase();
                JOptionPane.showMessageDialog(this, "Venue deleted successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting venue:\n" + ex.getMessage());
            }
        }
    }

    public void closeConnection() {
        try { if(connection != null) connection.close(); } catch(SQLException e) { e.printStackTrace(); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Venue Management Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(900,500);
                frame.setLocationRelativeTo(null);
                frame.setContentPane(new VenueManagementPanel());
                frame.setVisible(true);
            }
        });
    }
}

