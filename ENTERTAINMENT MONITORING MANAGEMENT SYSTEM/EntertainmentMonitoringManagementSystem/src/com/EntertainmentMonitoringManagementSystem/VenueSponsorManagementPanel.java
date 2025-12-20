package com.EntertainmentMonitoringManagementSystem;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class VenueSponsorManagementPanel extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;
    private Connection connection;

    public VenueSponsorManagementPanel() {
        setLayout(new BorderLayout());

        String[] columns = {"VenueID", "SponsorID", "SponsorshipAmount", "ContractStartDate", "ContractEndDate"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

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

        // Button actions
        refreshBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { loadData(); }
        });

        addBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { addRecord(); }
        });

        editBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { editRecord(); }
        });

        deleteBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { deleteRecord(); }
        });

        loadData();
    }

    private void connectDatabase() throws ClassNotFoundException, SQLException {
        if(connection == null || connection.isClosed()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/emmsdb",
                    "root", "" // Replace with your DB credentials
            );
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            connectDatabase();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM VenueSponsor");
            while(rs.next()) {
                Object[] row = {
                        rs.getInt("VenueID"),
                        rs.getInt("SponsorID"),
                        rs.getDouble("SponsorshipAmount"),
                        rs.getDate("ContractStartDate"),
                        rs.getDate("ContractEndDate")
                };
                tableModel.addRow(row);
            }
            rs.close(); stmt.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading data:\n" + ex.getMessage());
        }
    }

    private void addRecord() {
        JTextField venueField = new JTextField();
        JTextField sponsorField = new JTextField();
        JTextField amountField = new JTextField();
        JTextField startField = new JTextField("yyyy-MM-dd");
        JTextField endField = new JTextField("yyyy-MM-dd");

        Object[] fields = {
                "VenueID:", venueField,
                "SponsorID:", sponsorField,
                "SponsorshipAmount:", amountField,
                "ContractStartDate (yyyy-MM-dd):", startField,
                "ContractEndDate (yyyy-MM-dd):", endField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Record", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "INSERT INTO VenueSponsor (VenueID, SponsorID, SponsorshipAmount, ContractStartDate, ContractEndDate) " +
                        "VALUES (?, ?, ?, ?, ?)"
                );
                pst.setInt(1, Integer.parseInt(venueField.getText()));
                pst.setInt(2, Integer.parseInt(sponsorField.getText()));
                pst.setDouble(3, Double.parseDouble(amountField.getText()));
                pst.setDate(4, Date.valueOf(startField.getText()));
                pst.setDate(5, Date.valueOf(endField.getText()));
                pst.executeUpdate(); pst.close();
                loadData();
                JOptionPane.showMessageDialog(this, "Record added successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding record:\n" + ex.getMessage());
            }
        }
    }

    private void editRecord() {
        int row = table.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Select a record to edit."); return; }

        int venueId = (int) tableModel.getValueAt(row,0);
        int sponsorId = (int) tableModel.getValueAt(row,1);

        JTextField amountField = new JTextField(tableModel.getValueAt(row,2).toString());
        JTextField startField = new JTextField(tableModel.getValueAt(row,3).toString());
        JTextField endField = new JTextField(tableModel.getValueAt(row,4).toString());

        Object[] fields = {
                "SponsorshipAmount:", amountField,
                "ContractStartDate (yyyy-MM-dd):", startField,
                "ContractEndDate (yyyy-MM-dd):", endField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Record", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "UPDATE VenueSponsor SET SponsorshipAmount=?, ContractStartDate=?, ContractEndDate=? " +
                        "WHERE VenueID=? AND SponsorID=?"
                );
                pst.setDouble(1, Double.parseDouble(amountField.getText()));
                pst.setDate(2, Date.valueOf(startField.getText()));
                pst.setDate(3, Date.valueOf(endField.getText()));
                pst.setInt(4, venueId);
                pst.setInt(5, sponsorId);
                pst.executeUpdate(); pst.close();
                loadData();
                JOptionPane.showMessageDialog(this, "Record updated successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating record:\n" + ex.getMessage());
            }
        }
    }

    private void deleteRecord() {
        int row = table.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Select a record to delete."); return; }

        int venueId = (int) tableModel.getValueAt(row,0);
        int sponsorId = (int) tableModel.getValueAt(row,1);

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if(confirm == JOptionPane.YES_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "DELETE FROM VenueSponsor WHERE VenueID=? AND SponsorID=?"
                );
                pst.setInt(1, venueId);
                pst.setInt(2, sponsorId);
                pst.executeUpdate(); pst.close();
                loadData();
                JOptionPane.showMessageDialog(this, "Record deleted successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting record:\n" + ex.getMessage());
            }
        }
    }

    public void closeConnection() {
        try { if(connection != null) connection.close(); } catch(SQLException e) { e.printStackTrace(); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Venue Sponsor Management Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(900,500);
                frame.setLocationRelativeTo(null);
                frame.setContentPane(new VenueSponsorManagementPanel());
                frame.setVisible(true);
            }
        });
    }
}


