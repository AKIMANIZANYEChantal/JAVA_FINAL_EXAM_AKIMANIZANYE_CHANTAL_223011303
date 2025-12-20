package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ReviewManagementPanel extends JPanel {

    private JTable reviewTable;
    private DefaultTableModel tableModel;
    private Connection connection;

    public ReviewManagementPanel() {
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"ReviewID", "EventID", "UserID", "Rating", "Comment", "CreatedAt"};
        tableModel = new DefaultTableModel(columns, 0);
        reviewTable = new JTable(tableModel);
        add(new JScrollPane(reviewTable), BorderLayout.CENTER);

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
                loadReviewsFromDatabase();
            }
        });

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addReview();
            }
        });

        editBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editReview();
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteReview();
            }
        });

        // Load initially
        loadReviewsFromDatabase();
    }

    private void connectDatabase() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DBConnection.getConnection();
            if (connection == null) {
                throw new SQLException("Cannot connect to the database.");
            }
        }
    }

    void loadReviewsFromDatabase() {
        tableModel.setRowCount(0);
        try {
            connectDatabase();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM review");
            while (rs.next()) {
                Object[] row = {
                        rs.getInt("ReviewID"),
                        rs.getInt("EventID"),
                        rs.getInt("UserID"),
                        rs.getInt("Rating"),
                        rs.getString("Comment"),
                        rs.getTimestamp("CreatedAt")
                };
                tableModel.addRow(row);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading reviews:\n" + ex.getMessage());
        }
    }

    private void addReview() {
        JTextField eventField = new JTextField();
        JTextField userField = new JTextField();
        JTextField ratingField = new JTextField();
        JTextField commentField = new JTextField();

        Object[] fields = {
                "EventID:", eventField,
                "UserID:", userField,
                "Rating:", ratingField,
                "Comment:", commentField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Review", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "INSERT INTO review (EventID, UserID, Rating, Comment, CreatedAt) VALUES (?, ?, ?, ?, NOW())"
                );
                pst.setInt(1, Integer.parseInt(eventField.getText().trim()));
                pst.setInt(2, Integer.parseInt(userField.getText().trim()));
                pst.setInt(3, Integer.parseInt(ratingField.getText().trim()));
                pst.setString(4, commentField.getText().trim());
                pst.executeUpdate();
                pst.close();
                loadReviewsFromDatabase();
                JOptionPane.showMessageDialog(this, "Review added successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding review:\n" + ex.getMessage());
            }
        }
    }

    private void editReview() {
        int row = reviewTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a review to edit.");
            return;
        }

        int reviewId = (Integer) tableModel.getValueAt(row, 0);
        JTextField eventField = new JTextField(tableModel.getValueAt(row, 1).toString());
        JTextField userField = new JTextField(tableModel.getValueAt(row, 2).toString());
        JTextField ratingField = new JTextField(tableModel.getValueAt(row, 3).toString());
        JTextField commentField = new JTextField((String) tableModel.getValueAt(row, 4));

        Object[] fields = {
                "EventID:", eventField,
                "UserID:", userField,
                "Rating:", ratingField,
                "Comment:", commentField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Review", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                        "UPDATE review SET EventID=?, UserID=?, Rating=?, Comment=? WHERE ReviewID=?"
                );
                pst.setInt(1, Integer.parseInt(eventField.getText().trim()));
                pst.setInt(2, Integer.parseInt(userField.getText().trim()));
                pst.setInt(3, Integer.parseInt(ratingField.getText().trim()));
                pst.setString(4, commentField.getText().trim());
                pst.setInt(5, reviewId);
                pst.executeUpdate();
                pst.close();
                loadReviewsFromDatabase();
                JOptionPane.showMessageDialog(this, "Review updated successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating review:\n" + ex.getMessage());
            }
        }
    }

    private void deleteReview() {
        int row = reviewTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a review to delete.");
            return;
        }

        int reviewId = (Integer) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this review?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement("DELETE FROM review WHERE ReviewID=?");
                pst.setInt(1, reviewId);
                pst.executeUpdate();
                pst.close();
                loadReviewsFromDatabase();
                JOptionPane.showMessageDialog(this, "Review deleted successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting review:\n" + ex.getMessage());
            }
        }
    }

    public void closeConnection() {
        DBConnection.closeConnection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Review Management Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(900, 500);
                frame.setLocationRelativeTo(null);
                frame.setContentPane(new ReviewManagementPanel());
                frame.setVisible(true);
            }
        });
    }
}
