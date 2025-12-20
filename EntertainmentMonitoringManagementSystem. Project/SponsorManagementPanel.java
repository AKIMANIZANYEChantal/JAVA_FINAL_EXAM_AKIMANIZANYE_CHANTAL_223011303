package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SponsorManagementPanel extends JPanel {

    private JTable sponsorTable;
    private DefaultTableModel tableModel;
    private Connection connection;

    public SponsorManagementPanel() {
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"SponsorID", "SponsorName", "CompanyType", "ContactEmail", "ContactPhone", "CreatedAt"};
        tableModel = new DefaultTableModel(columns, 0);
        sponsorTable = new JTable(tableModel);
        add(new JScrollPane(sponsorTable), BorderLayout.CENTER);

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

        // Button actions
        refreshBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadSponsorsFromDatabase();
            }
        });

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addSponsor();
            }
        });

        editBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editSponsor();
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteSponsor();
            }
        });

        // Load sponsors initially
        loadSponsorsFromDatabase();
    }

    private void connectDatabase() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DBConnection.getConnection();
            if (connection == null) {
                throw new SQLException("Cannot connect to the database.");
            }
        }
    }

    void loadSponsorsFromDatabase() {
        tableModel.setRowCount(0);
        try {
            connectDatabase();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM sponsor");
            while (rs.next()) {
                Object[] row = {
                        rs.getInt("SponsorID"),
                        rs.getString("SponsorName"),
                        rs.getString("CompanyType"),
                        rs.getString("ContactEmail"),
                        rs.getString("ContactPhone"),
                        rs.getTimestamp("CreatedAt")
                };
                tableModel.addRow(row);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading sponsors:\n" + ex.getMessage());
        }
    }

    private void addSponsor() {
        JTextField nameField = new JTextField();
        JTextField typeField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();

        Object[] fields = {
                "Sponsor Name:", nameField,
                "Company Type:", typeField,
                "Contact Email:", emailField,
                "Contact Phone:", phoneField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Sponsor", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "INSERT INTO sponsor (SponsorName, CompanyType, ContactEmail, ContactPhone, CreatedAt) VALUES (?, ?, ?, ?, NOW())"
                );
                pst.setString(1, nameField.getText().trim());
                pst.setString(2, typeField.getText().trim());
                pst.setString(3, emailField.getText().trim());
                pst.setString(4, phoneField.getText().trim());
                pst.executeUpdate();
                pst.close();
                loadSponsorsFromDatabase();
                JOptionPane.showMessageDialog(this, "Sponsor added successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding sponsor:\n" + ex.getMessage());
            }
        }
    }

    private void editSponsor() {
        int row = sponsorTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a sponsor to edit.");
            return;
        }

        int sponsorId = (Integer) tableModel.getValueAt(row, 0);
        JTextField nameField = new JTextField((String) tableModel.getValueAt(row, 1));
        JTextField typeField = new JTextField((String) tableModel.getValueAt(row, 2));
        JTextField emailField = new JTextField((String) tableModel.getValueAt(row, 3));
        JTextField phoneField = new JTextField((String) tableModel.getValueAt(row, 4));

        Object[] fields = {
                "Sponsor Name:", nameField,
                "Company Type:", typeField,
                "Contact Email:", emailField,
                "Contact Phone:", phoneField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Sponsor", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "UPDATE sponsor SET SponsorName=?, CompanyType=?, ContactEmail=?, ContactPhone=? WHERE SponsorID=?"
                );
                pst.setString(1, nameField.getText().trim());
                pst.setString(2, typeField.getText().trim());
                pst.setString(3, emailField.getText().trim());
                pst.setString(4, phoneField.getText().trim());
                pst.setInt(5, sponsorId);
                pst.executeUpdate();
                pst.close();
                loadSponsorsFromDatabase();
                JOptionPane.showMessageDialog(this, "Sponsor updated successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating sponsor:\n" + ex.getMessage());
            }
        }
    }

    private void deleteSponsor() {
        int row = sponsorTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a sponsor to delete.");
            return;
        }

        int sponsorId = (Integer) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this sponsor?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement("DELETE FROM sponsor WHERE SponsorID=?");
                pst.setInt(1, sponsorId);
                pst.executeUpdate();
                pst.close();
                loadSponsorsFromDatabase();
                JOptionPane.showMessageDialog(this, "Sponsor deleted successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting sponsor:\n" + ex.getMessage());
            }
        }
    }

    public void closeConnection() {
        DBConnection.closeConnection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Sponsor Management Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(900, 500);
                frame.setLocationRelativeTo(null);
                frame.setContentPane(new SponsorManagementPanel());
                frame.setVisible(true);
            }
        });
    }
}
