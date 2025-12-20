package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Vector;

public class EventManagementPanel extends JFrame {

    private JTable eventTable;
    private DefaultTableModel tableModel;

    private JTextField txtEventID, txtOrganizerID, txtVenueID, txtTitle, txtDescription, txtEventDate, txtStatus;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnRefresh;

    public EventManagementPanel() {
        setTitle("Event Management Panel");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
        loadEvents();
        setVisible(true);
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Table
        tableModel = new DefaultTableModel();
        eventTable = new JTable(tableModel);
        tableModel.setColumnIdentifiers(new String[]{
                "EventID", "OrganizerID", "VenueID", "Title", "Description", "EventDate", "Status", "CreatedAt"
        });
        JScrollPane scrollPane = new JScrollPane(eventTable);
        add(scrollPane, BorderLayout.CENTER);

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        txtEventID = new JTextField();
        txtOrganizerID = new JTextField();
        txtVenueID = new JTextField();
        txtTitle = new JTextField();
        txtDescription = new JTextField();
        txtEventDate = new JTextField();
        txtStatus = new JTextField();

        formPanel.add(new JLabel("Event ID:")); formPanel.add(txtEventID);
        formPanel.add(new JLabel("Organizer ID:")); formPanel.add(txtOrganizerID);
        formPanel.add(new JLabel("Venue ID:")); formPanel.add(txtVenueID);
        formPanel.add(new JLabel("Title:")); formPanel.add(txtTitle);
        formPanel.add(new JLabel("Description:")); formPanel.add(txtDescription);
        formPanel.add(new JLabel("Event Date (YYYY-MM-DD):")); formPanel.add(txtEventDate);
        formPanel.add(new JLabel("Status:")); formPanel.add(txtStatus);

        add(formPanel, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnRefresh = new JButton("Refresh");

        buttonPanel.add(btnAdd); buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete); buttonPanel.add(btnClear);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        btnAdd.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e) { addEvent(); } });
        btnUpdate.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e) { updateEvent(); } });
        btnDelete.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e) { deleteEvent(); } });
        btnClear.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e) { clearFields(); } });
        btnRefresh.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e) { loadEvents(); } });

        // Table click
        eventTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = eventTable.getSelectedRow();
                if (row >= 0) {
                    txtEventID.setText(tableModel.getValueAt(row, 0).toString());
                    txtOrganizerID.setText(tableModel.getValueAt(row, 1).toString());
                    txtVenueID.setText(tableModel.getValueAt(row, 2).toString());
                    txtTitle.setText(tableModel.getValueAt(row, 3).toString());
                    txtDescription.setText(tableModel.getValueAt(row, 4).toString());
                    txtEventDate.setText(tableModel.getValueAt(row, 5).toString());
                    txtStatus.setText(tableModel.getValueAt(row, 6).toString());
                }
            }
        });
    }

    // Load events from DB
    private void loadEvents() {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            if (conn == null) throw new SQLException("Connection is null!");
            tableModel.setRowCount(0);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM event");
            while (rs.next()) {
                Vector<String> row = new Vector<>();
                row.add(rs.getString("EventID"));
                row.add(rs.getString("OrganizerID"));
                row.add(rs.getString("VenueID"));
                row.add(rs.getString("Title"));
                row.add(rs.getString("Description"));
                row.add(rs.getString("EventDate"));
                row.add(rs.getString("Status"));
                row.add(rs.getString("CreatedAt"));
                tableModel.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading events: " + ex.getMessage());
        }
    }

    // Add event
    private void addEvent() {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            if (conn == null) throw new SQLException("Connection is null!");
            String query = "INSERT INTO event (OrganizerID, VenueID, Title, Description, EventDate, Status, CreatedAt) VALUES (?, ?, ?, ?, ?, ?, NOW())";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, txtOrganizerID.getText());
            pst.setString(2, txtVenueID.getText());
            pst.setString(3, txtTitle.getText());
            pst.setString(4, txtDescription.getText());
            pst.setString(5, txtEventDate.getText());
            pst.setString(6, txtStatus.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Event added successfully!");
            loadEvents();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding event: " + ex.getMessage());
        }
    }

    // Update event
    private void updateEvent() {
        if (txtEventID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select an event to update!");
            return;
        }
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            if (conn == null) throw new SQLException("Connection is null!");
            String query = "UPDATE event SET OrganizerID=?, VenueID=?, Title=?, Description=?, EventDate=?, Status=? WHERE EventID=?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, txtOrganizerID.getText());
            pst.setString(2, txtVenueID.getText());
            pst.setString(3, txtTitle.getText());
            pst.setString(4, txtDescription.getText());
            pst.setString(5, txtEventDate.getText());
            pst.setString(6, txtStatus.getText());
            pst.setString(7, txtEventID.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Event updated successfully!");
            loadEvents();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating event: " + ex.getMessage());
        }
    }

    // Delete event
    private void deleteEvent() {
        if (txtEventID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select an event to delete!");
            return;
        }
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            if (conn == null) throw new SQLException("Connection is null!");
            String query = "DELETE FROM event WHERE EventID=?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, txtEventID.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Event deleted successfully!");
            loadEvents();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error deleting event: " + ex.getMessage());
        }
    }

    private void clearFields() {
        txtEventID.setText(""); txtOrganizerID.setText(""); txtVenueID.setText("");
        txtTitle.setText(""); txtDescription.setText(""); txtEventDate.setText(""); txtStatus.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new EventManagementPanel();
            }
        });
    }

	public void loadEventsFromDatabase() {
		// TODO Auto-generated method stub
		
	}
}
