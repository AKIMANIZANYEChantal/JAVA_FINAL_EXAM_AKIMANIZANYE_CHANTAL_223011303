package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;

public class EventManagementPanel extends JPanel {

    private JTable eventTable;
    private DefaultTableModel tableModel;
    private Connection connection;

    public EventManagementPanel() {
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"EventID", "OrganizerID", "VenueID", "Title", "Description", "EventDate", "Status", "CreatedAt"};
        tableModel = new DefaultTableModel(columns, 0);
        eventTable = new JTable(tableModel);
        add(new JScrollPane(eventTable), BorderLayout.CENTER);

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
            @Override public void actionPerformed(ActionEvent e) { loadEventsFromDatabase(); }
        });

        addBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { addEvent(); }
        });

        editBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { editEvent(); }
        });

        deleteBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { deleteEvent(); }
        });

        // Load initially
        loadEventsFromDatabase();
    }

    private void connectDatabase() throws ClassNotFoundException, SQLException {
        if(connection == null || connection.isClosed()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/emmsdb",
                    "root", "" // replace with your DB credentials
            );
        }
    }

    private void loadEventsFromDatabase() {
        tableModel.setRowCount(0); // Clear table
        try {
            connectDatabase();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM event");
            while(rs.next()) {
                Object[] row = {
                        rs.getInt("EventID"),
                        rs.getInt("OrganizerID"),
                        rs.getInt("VenueID"),
                        rs.getString("Title"),
                        rs.getString("Description"),
                        rs.getTimestamp("EventDate"),
                        rs.getString("Status"),
                        rs.getTimestamp("CreatedAt")
                };
                tableModel.addRow(row);
            }
            rs.close(); stmt.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading events:\n" + ex.getMessage());
        }
    }

    private void addEvent() {
        JTextField organizerField = new JTextField();
        JTextField venueField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField descriptionField = new JTextField();
        JTextField eventDateField = new JTextField("yyyy-MM-dd HH:mm:ss");
        JTextField statusField = new JTextField();

        Object[] fields = {
                "OrganizerID:", organizerField,
                "VenueID:", venueField,
                "Title:", titleField,
                "Description:", descriptionField,
                "EventDate (yyyy-MM-dd HH:mm:ss):", eventDateField,
                "Status:", statusField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Event", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                String sql = "INSERT INTO event (OrganizerID, VenueID, Title, Description, EventDate, Status, CreatedAt) " +
                             "VALUES (?, ?, ?, ?, ?, ?, NOW())";
                PreparedStatement pst = connection.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(organizerField.getText()));
                pst.setInt(2, Integer.parseInt(venueField.getText()));
                pst.setString(3, titleField.getText());
                pst.setString(4, descriptionField.getText());
                pst.setTimestamp(5, Timestamp.valueOf(eventDateField.getText()));
                pst.setString(6, statusField.getText());
                pst.executeUpdate(); pst.close();
                loadEventsFromDatabase();
                JOptionPane.showMessageDialog(this, "Event added successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding event:\n" + ex.getMessage());
            }
        }
    }

    private void editEvent() {
        int row = eventTable.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Select an event to edit."); return; }

        int eventId = (int) tableModel.getValueAt(row, 0);
        JTextField organizerField = new JTextField(tableModel.getValueAt(row,1).toString());
        JTextField venueField = new JTextField(tableModel.getValueAt(row,2).toString());
        JTextField titleField = new JTextField((String) tableModel.getValueAt(row,3));
        JTextField descriptionField = new JTextField((String) tableModel.getValueAt(row,4));
        JTextField eventDateField = new JTextField(tableModel.getValueAt(row,5).toString());
        JTextField statusField = new JTextField((String) tableModel.getValueAt(row,6));

        Object[] fields = {
                "OrganizerID:", organizerField,
                "VenueID:", venueField,
                "Title:", titleField,
                "Description:", descriptionField,
                "EventDate (yyyy-MM-dd HH:mm:ss):", eventDateField,
                "Status:", statusField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Event", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                String sql = "UPDATE event SET OrganizerID=?, VenueID=?, Title=?, Description=?, EventDate=?, Status=? WHERE EventID=?";
                PreparedStatement pst = connection.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(organizerField.getText()));
                pst.setInt(2, Integer.parseInt(venueField.getText()));
                pst.setString(3, titleField.getText());
                pst.setString(4, descriptionField.getText());
                pst.setTimestamp(5, Timestamp.valueOf(eventDateField.getText()));
                pst.setString(6, statusField.getText());
                pst.setInt(7, eventId);
                pst.executeUpdate(); pst.close();
                loadEventsFromDatabase();
                JOptionPane.showMessageDialog(this, "Event updated successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating event:\n" + ex.getMessage());
            }
        }
    }

    private void deleteEvent() {
        int row = eventTable.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Select an event to delete."); return; }

        int eventId = (int) tableModel.getValueAt(row,0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this event?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if(confirm == JOptionPane.YES_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement("DELETE FROM event WHERE EventID=?");
                pst.setInt(1, eventId); pst.executeUpdate(); pst.close();
                loadEventsFromDatabase();
                JOptionPane.showMessageDialog(this, "Event deleted successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting event:\n" + ex.getMessage());
            }
        }
    }

    public void closeConnection() {
        try { if(connection != null) connection.close(); } catch(SQLException e) { e.printStackTrace(); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Event Management Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(1000,500);
                frame.setLocationRelativeTo(null);
                frame.setContentPane(new EventManagementPanel());
                frame.setVisible(true);
            }
        });
    }
}
