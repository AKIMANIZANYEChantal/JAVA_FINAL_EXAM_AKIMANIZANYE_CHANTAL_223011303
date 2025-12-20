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
    private final String DB_URL = "jdbc:mysql://localhost:3308/emmsdb";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = "";

    public UserManagementPanel() {
        setLayout(new BorderLayout());

        // Table columns
        String[] columns = {"UserID", "Username", "PasswordHash", "Email", "FullName", "Role", "CreatedAt", "LastLogin"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table non-editable
            }
        };
        userTable = new JTable(tableModel);
        userTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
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

        // Status label
        final JLabel statusLabel = new JLabel("Ready");
        add(statusLabel, BorderLayout.NORTH);

        // Button actions (no lambdas)
        loadBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadUsersFromDatabase();
                statusLabel.setText("Users loaded successfully");
            }
        });

        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addUser();
            }
        });

        editBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editUser();
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteUser();
            }
        });

        // Double-click to edit
        userTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    editUser();
                }
            }
        });

        // Initial load using compiler-compatible SwingWorker
        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                loadUsersFromDatabase();
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    statusLabel.setText("Initial load successful");
                } catch (Exception e) {
                    statusLabel.setText("Initial load failed - Click Refresh to retry");
                }
            }
        };
        worker.execute();
    }

    private boolean connectDatabase() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                DriverManager.setLoginTimeout(5);
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                if (!connection.isValid(5)) {
                    throw new SQLException("Connection is not valid");
                }
            }
            return true;
        } catch (ClassNotFoundException ex) {
            showErrorDialog("MySQL Driver not found. Add mysql-connector-java.jar to classpath.");
            return false;
        } catch (SQLException ex) {
            showErrorDialog("Cannot connect to database:\n" +
                    "Error: " + ex.getMessage() + "\nCheck MySQL server, DB, credentials, port 3308");
            return false;
        } catch (Exception ex) {
            showErrorDialog("Unexpected error:\n" + ex.getMessage());
            return false;
        }
    }

    void loadUsersFromDatabase() {
        try {
            if (!connectDatabase()) return;

            tableModel.setRowCount(0);
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM user ORDER BY UserID");
            int count = 0;
            while (rs.next()) {
                Object[] row = {
                        rs.getInt("UserID"),
                        rs.getString("Username"),
                        maskPassword(rs.getString("PasswordHash")),
                        rs.getString("Email"),
                        rs.getString("FullName"),
                        rs.getString("Role"),
                        rs.getTimestamp("CreatedAt"),
                        rs.getTimestamp("LastLogin")
                };
                tableModel.addRow(row);
                count++;
            }
            rs.close();
            stmt.close();
            if (count == 0) {
                JOptionPane.showMessageDialog(this, "No users found.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            showErrorDialog("Database error:\n" + ex.getMessage());
            tableModel.setRowCount(0);
        } catch (Exception ex) {
            showErrorDialog("Error loading users:\n" + ex.getMessage());
        }
    }

    private String maskPassword(String password) {
        if (password == null || password.length() <= 2) return "***";
        return password.substring(0, 2) + "***";
    }

    private void addUser() {
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        JTextField emailField = new JTextField(20);
        JTextField fullNameField = new JTextField(20);
        String[] roles = {"User", "Admin", "Manager"};
        JComboBox<String> roleComboBox = new JComboBox<String>(roles);

        Object[] fields = {"Username:", usernameField,
                "Password:", passwordField,
                "Email:", emailField,
                "Full Name:", fullNameField,
                "Role:", roleComboBox};

        int result = JOptionPane.showConfirmDialog(this, fields, "Add New User",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            if (usernameField.getText().trim().isEmpty() || new String(passwordField.getPassword()).trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username and password required!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                if (!connectDatabase()) return;
                PreparedStatement pst = connection.prepareStatement(
                        "INSERT INTO user (Username, PasswordHash, Email, FullName, Role, CreatedAt) VALUES (?, ?, ?, ?, ?, NOW())");
                pst.setString(1, usernameField.getText().trim());
                pst.setString(2, new String(passwordField.getPassword()));
                pst.setString(3, emailField.getText().trim());
                pst.setString(4, fullNameField.getText().trim());
                pst.setString(5, (String) roleComboBox.getSelectedItem());
                int rows = pst.executeUpdate();
                pst.close();
                if (rows > 0) {
                    loadUsersFromDatabase();
                    JOptionPane.showMessageDialog(this, "User added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                showErrorDialog("Error adding user:\n" + ex.getMessage());
            }
        }
    }

    private void editUser() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int userId = (int) tableModel.getValueAt(row, 0);
        JTextField usernameField = new JTextField((String) tableModel.getValueAt(row, 1), 20);
        JPasswordField passwordField = new JPasswordField(20);
        passwordField.setText("******");
        JTextField emailField = new JTextField((String) tableModel.getValueAt(row, 3), 20);
        JTextField fullNameField = new JTextField((String) tableModel.getValueAt(row, 4), 20);
        String[] roles = {"User", "Admin", "Manager"};
        JComboBox<String> roleComboBox = new JComboBox<String>(roles);
        roleComboBox.setSelectedItem(tableModel.getValueAt(row, 5));

        Object[] fields = {
                "User ID:", new JLabel(String.valueOf(userId)),
                "Username:", usernameField,
                "Password (leave blank to keep current):", passwordField,
                "Email:", emailField,
                "Full Name:", fullNameField,
                "Role:", roleComboBox
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit User",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                if (!connectDatabase()) return;
                String password = new String(passwordField.getPassword());
                boolean updatePassword = !password.equals("******") && !password.trim().isEmpty();
                String sql;
                if (updatePassword) {
                    sql = "UPDATE user SET Username=?, PasswordHash=?, Email=?, FullName=?, Role=? WHERE UserID=?";
                } else {
                    sql = "UPDATE user SET Username=?, Email=?, FullName=?, Role=? WHERE UserID=?";
                }
                PreparedStatement pst = connection.prepareStatement(sql);
                int paramIndex = 1;
                pst.setString(paramIndex++, usernameField.getText().trim());
                if (updatePassword) pst.setString(paramIndex++, password);
                pst.setString(paramIndex++, emailField.getText().trim());
                pst.setString(paramIndex++, fullNameField.getText().trim());
                pst.setString(paramIndex++, (String) roleComboBox.getSelectedItem());
                pst.setInt(paramIndex, userId);
                int rows = pst.executeUpdate();
                pst.close();
                if (rows > 0) {
                    loadUsersFromDatabase();
                    JOptionPane.showMessageDialog(this, "User updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "No changes made.", "Info", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                showErrorDialog("Error updating user:\n" + ex.getMessage());
            }
        }
    }

    private void deleteUser() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int userId = (int) tableModel.getValueAt(row, 0);
        String username = (String) tableModel.getValueAt(row, 1);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete user '" + username + "' (ID: " + userId + ")?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (!connectDatabase()) return;
                PreparedStatement pst = connection.prepareStatement("DELETE FROM user WHERE UserID=?");
                pst.setInt(1, userId);
                int rows = pst.executeUpdate();
                pst.close();
                if (rows > 0) {
                    loadUsersFromDatabase();
                    JOptionPane.showMessageDialog(this, "User deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                showErrorDialog("Error deleting user:\n" + ex.getMessage());
            }
        }
    }

    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }

                JFrame frame = new JFrame("User Management Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                final UserManagementPanel panel = new UserManagementPanel();
                frame.setContentPane(panel);

                frame.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent e) {
                        panel.closeConnection();
                    }
                });

                frame.pack();
                frame.setSize(1000, 600);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        });
    }
}
