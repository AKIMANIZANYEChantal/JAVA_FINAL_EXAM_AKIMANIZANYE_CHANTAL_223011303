package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserManagementPanel extends JPanel {

    private JTable userTable;
    private DefaultTableModel tableModel;
    private Connection connection;

    public UserManagementPanel() {
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"UserID", "Username", "PasswordHash", "Email", "FullName", "Role", "CreatedAt", "LastLogin"};
        tableModel = new DefaultTableModel(columns, 0);
        userTable = new JTable(tableModel);
        add(new JScrollPane(userTable), BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        JButton loadBtn = new JButton("Refresh");
        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");
        buttonPanel.add(loadBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        loadBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { loadUsersFromDatabase(); }
        });
        addBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { addUser(); }
        });
        editBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { editUser(); }
        });
        deleteBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { deleteUser(); }
        });

        // Load initially
        loadUsersFromDatabase();
    }

    private void connectDatabase() throws ClassNotFoundException, SQLException {
        if (connection == null || connection.isClosed()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/emmsdb", "root", ""
            );
        }
    }

    private void loadUsersFromDatabase() {
        tableModel.setRowCount(0);
        try {
            connectDatabase();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM user");
            while(rs.next()) {
                Object[] row = {
                    rs.getInt("UserID"), rs.getString("Username"),
                    rs.getString("PasswordHash"), rs.getString("Email"),
                    rs.getString("FullName"), rs.getString("Role"),
                    rs.getTimestamp("CreatedAt"), rs.getTimestamp("LastLogin")
                };
                tableModel.addRow(row);
            }
            rs.close(); stmt.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading users:\n" + ex.getMessage());
        }
    }

    private void addUser() {
        JTextField usernameField = new JTextField();
        JTextField passwordField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField fullNameField = new JTextField();
        JTextField roleField = new JTextField();
        Object[] fields = {"Username:", usernameField, "PasswordHash:", passwordField,
                           "Email:", emailField, "FullName:", fullNameField, "Role:", roleField};
        int result = JOptionPane.showConfirmDialog(this, fields, "Add User", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                    "INSERT INTO user (Username, PasswordHash, Email, FullName, Role, CreatedAt) VALUES (?, ?, ?, ?, ?, NOW())"
                );
                pst.setString(1, usernameField.getText());
                pst.setString(2, passwordField.getText());
                pst.setString(3, emailField.getText());
                pst.setString(4, fullNameField.getText());
                pst.setString(5, roleField.getText());
                pst.executeUpdate(); pst.close();
                loadUsersFromDatabase();
                JOptionPane.showMessageDialog(this, "User added successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding user:\n" + ex.getMessage());
            }
        }
    }

    private void editUser() {
        int row = userTable.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Select a user to edit."); return; }
        int userId = (int) tableModel.getValueAt(row, 0);

        JTextField usernameField = new JTextField((String)tableModel.getValueAt(row,1));
        JTextField passwordField = new JTextField((String)tableModel.getValueAt(row,2));
        JTextField emailField = new JTextField((String)tableModel.getValueAt(row,3));
        JTextField fullNameField = new JTextField((String)tableModel.getValueAt(row,4));
        JTextField roleField = new JTextField((String)tableModel.getValueAt(row,5));

        Object[] fields = {"Username:", usernameField, "PasswordHash:", passwordField,
                           "Email:", emailField, "FullName:", fullNameField, "Role:", roleField};
        int result = JOptionPane.showConfirmDialog(this, fields, "Edit User", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement(
                    "UPDATE user SET Username=?, PasswordHash=?, Email=?, FullName=?, Role=? WHERE UserID=?"
                );
                pst.setString(1, usernameField.getText());
                pst.setString(2, passwordField.getText());
                pst.setString(3, emailField.getText());
                pst.setString(4, fullNameField.getText());
                pst.setString(5, roleField.getText());
                pst.setInt(6, userId);
                pst.executeUpdate(); pst.close();
                loadUsersFromDatabase();
                JOptionPane.showMessageDialog(this, "User updated successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating user:\n" + ex.getMessage());
            }
        }
    }

    private void deleteUser() {
        int row = userTable.getSelectedRow();
        if(row == -1) { JOptionPane.showMessageDialog(this, "Select a user to delete."); return; }
        int userId = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this user?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if(confirm == JOptionPane.YES_OPTION) {
            try {
                connectDatabase();
                PreparedStatement pst = connection.prepareStatement("DELETE FROM user WHERE UserID=?");
                pst.setInt(1, userId); pst.executeUpdate(); pst.close();
                loadUsersFromDatabase();
                JOptionPane.showMessageDialog(this, "User deleted successfully!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting user:\n" + ex.getMessage());
            }
        }
    }

    public void closeConnection() {
        try { if(connection != null) connection.close(); } catch(SQLException e) { e.printStackTrace(); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("User Management Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(900, 500);
                frame.setLocationRelativeTo(null);
                frame.setContentPane(new UserManagementPanel());
                frame.setVisible(true);
            }
        });
    }
}
