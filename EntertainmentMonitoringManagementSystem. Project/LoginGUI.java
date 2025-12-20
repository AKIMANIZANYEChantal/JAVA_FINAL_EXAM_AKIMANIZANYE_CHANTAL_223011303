package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginGUI extends JFrame {
    
    // UI Components
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private JCheckBox showPasswordCheck;
    private JComboBox<String> roleCombo;
    private JLabel statusLabel;
    
    public LoginGUI() {
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("EMMS - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main panel with background
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245));
        
        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(63, 81, 181));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        headerPanel.setPreferredSize(new Dimension(0, 120));
        
        JLabel titleLabel = new JLabel("EMMS Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.BLACK);
        
        JLabel subtitleLabel = new JLabel("Entertainment Monitoring & Management System", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.BLACK);
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        // Login Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(255, 255, 255));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Role Selection
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Login As:"), gbc);
        
        gbc.gridx = 1;
        String[] roles = {"User", "Admin"};
        roleCombo = new JComboBox<String>(roles);
        roleCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(roleCombo, gbc);
        
        // Username
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1;
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(passwordField, gbc);
        
        // Show Password Checkbox
        gbc.gridx = 1;
        gbc.gridy = 3;
        showPasswordCheck = new JCheckBox("Show Password");
        showPasswordCheck.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        showPasswordCheck.setBackground(Color.WHITE);
        showPasswordCheck.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPasswordCheck.isSelected()) {
                    passwordField.setEchoChar((char) 0);
                } else {
                    passwordField.setEchoChar('*');
                }
            }
        });
        formPanel.add(showPasswordCheck, gbc);
        
        // Status Label
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(Color.RED);
        formPanel.add(statusLabel, gbc);
        
        // Button Panel
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setBackground(new Color(76, 175, 80));
        loginButton.setForeground(Color.BLACK);
        loginButton.setPreferredSize(new Dimension(120, 40));
        loginButton.setFocusPainted(false);
        
        registerButton = new JButton("Register");
        registerButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerButton.setBackground(new Color(33, 150, 243));
        registerButton.setForeground(Color.BLACK);
        registerButton.setPreferredSize(new Dimension(120, 40));
        registerButton.setFocusPainted(false);
        
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        formPanel.add(buttonPanel, gbc);
        
        // Footer Panel
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(new Color(245, 245, 245));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        JLabel forgotPasswordLabel = new JLabel("<html><u>Forgot Password?</u></html>", SwingConstants.CENTER);
        forgotPasswordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        forgotPasswordLabel.setForeground(new Color(33, 150, 243));
        forgotPasswordLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                forgotPassword();
            }
        });
        
        JLabel versionLabel = new JLabel("Version 1.0.0", SwingConstants.RIGHT);
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        versionLabel.setForeground(Color.GRAY);
        
        footerPanel.add(forgotPasswordLabel, BorderLayout.WEST);
        footerPanel.add(versionLabel, BorderLayout.EAST);
        
        // Add panels to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Add action listeners
        setupEventListeners();
        
        // Add keyboard shortcuts
        setupKeyboardShortcuts();
    }
    
    private void setupEventListeners() {
        // Login button action
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
        
        // Register button action
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openRegistration();
            }
        });
        
        // Enter key in password field
        passwordField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
        
        // Enter key in username field
        usernameField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                passwordField.requestFocus();
            }
        });
    }
    
    private void setupKeyboardShortcuts() {
        // Ctrl+Enter to login
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
            KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, KeyEvent.CTRL_DOWN_MASK), "login");
        getRootPane().getActionMap().put("login", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
        
        // Escape to exit
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
            KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "exit");
        getRootPane().getActionMap().put("exit", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exitApplication();
            }
        });
    }
    
    private void performLogin() {
        final String username = usernameField.getText().trim();
        final String password = new String(passwordField.getPassword());
        final String selectedRole = (String) roleCombo.getSelectedItem();
        
        // Basic validation
        if (username.isEmpty()) {
            statusLabel.setText("Please enter username");
            usernameField.requestFocus();
            return;
        }
        
        if (password.isEmpty()) {
            statusLabel.setText("Please enter password");
            passwordField.requestFocus();
            return;
        }
        
        // Disable buttons and show loading
        loginButton.setEnabled(false);
        registerButton.setEnabled(false);
        statusLabel.setText("Authenticating...");
        statusLabel.setForeground(new Color(255, 152, 0));
        
        // Create SwingWorker for background authentication
        SwingWorker<User, Void> worker = new SwingWorker<User, Void>() {
            @Override
            protected User doInBackground() throws Exception {
                return authenticateUser(username, password, selectedRole);
            }
            
            @Override
            protected void done() {
                try {
                    User user = get();
                    
                    if (user != null) {
                        // Successful login
                        statusLabel.setText("Login successful! Redirecting...");
                        statusLabel.setForeground(new Color(76, 175, 80));
                        
                        // Close login window
                        dispose();
                        
                        // Open appropriate dashboard based on role
                        if ("Admin".equals(selectedRole)) {
                            openAdminDashboard(user);
                        } else if("User".equals(selectedRole)) {
                            openUserDashboard(user);
                        }
                        
                    } else {
                        // Failed login
                        statusLabel.setText("Invalid username, password, or role!");
                        statusLabel.setForeground(Color.RED);
                        loginButton.setEnabled(true);
                        registerButton.setEnabled(true);
                        passwordField.setText("");
                        passwordField.requestFocus();
                    }
                } catch (Exception ex) {
                    statusLabel.setText("Error: " + ex.getMessage());
                    statusLabel.setForeground(Color.RED);
                    loginButton.setEnabled(true);
                    registerButton.setEnabled(true);
                    ex.printStackTrace();
                }
            }
        };
        
        worker.execute();
    }
    
    private User authenticateUser(String username, String password, String selectedRole) {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        
        try {
            // Get database connection
            conn = DBConnection.getConnection();
            
            // Query to check user credentials
            String sql = "SELECT * FROM user WHERE Username = ? AND PasswordHash = ? AND Role = ?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, selectedRole);
            
            rs = pst.executeQuery();
            
            if (rs.next()) {
                // User found, create User object
                User user = new User();
                user.setUserID(rs.getInt("UserID"));
                user.setUsername(rs.getString("Username"));
                user.setEmail(rs.getString("Email"));
                user.setFullName(rs.getString("FullName"));
                user.setRole(rs.getString("Role"));
                user.setCreatedAt(rs.getTimestamp("CreatedAt"));
                user.setLastLogin(rs.getTimestamp("LastLogin"));
                
                // Update last login time
                updateLastLogin(conn, user.getUserID());
                
                return user;
            }
            
        } catch (SQLException e) {
            System.err.println("Database error during authentication: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error during authentication: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return null;
    }
    
    private void updateLastLogin(Connection conn, int userId) {
        PreparedStatement pst = null;
        try {
            String sql = "UPDATE user SET LastLogin = NOW() WHERE UserID = ?";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, userId);
            pst.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating last login: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    private void openAdminDashboard(final User user) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    AdminDashboard adminDashboard = new AdminDashboard(user);
                    adminDashboard.setVisible(true);
                    
                    // Center the dashboard
                    adminDashboard.setLocationRelativeTo(null);
                    
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, 
                        "Error opening Admin Dashboard: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }
        });
    }
    
    private void openUserDashboard(final User user) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    // Check if UserDashboard class exists
                    try {
                        Class.forName("com.EntertainmentMonitoringManagementSystem.UserDashboard");
                    } catch (ClassNotFoundException e) {
                        JOptionPane.showMessageDialog(null, 
                            "UserDashboard class not found. Opening basic interface.",
                            "Info", JOptionPane.INFORMATION_MESSAGE);
                        openBasicUserInterface(user);
                        return;
                    }
                    
                    // Create UserDashboard instance
                    UserDashboard userDashboard = new UserDashboard(user);
                    userDashboard.setVisible(true);
                    userDashboard.setLocationRelativeTo(null);
                    
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, 
                        "Error opening User Dashboard: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }
        });
    }
    
    private void openBasicUserInterface(User user) {
        final JFrame basicFrame = new JFrame("User Portal - " + user.getFullName());
        basicFrame.setSize(800, 600);
        basicFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        basicFrame.setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel welcomeLabel = new JLabel("Welcome, " + user.getFullName() + "!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setText("User Information:\n\n" +
                        "Username: " + user.getUsername() + "\n" +
                        "Email: " + user.getEmail() + "\n" +
                        "Role: " + user.getRole() + "\n\n" +
                        "Full UserDashboard functionality is not available.\n" +
                        "Please ensure UserDashboard.java is in the classpath.");
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                basicFrame.dispose();
                new LoginGUI().setVisible(true);
            }
        });
        
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(infoArea), BorderLayout.CENTER);
        mainPanel.add(logoutBtn, BorderLayout.SOUTH);
        
        basicFrame.add(mainPanel);
        basicFrame.setVisible(true);
    }
    
    private void openRegistration() {
        final JDialog registerDialog = new JDialog(this, "Register New Account", true);
        registerDialog.setSize(400, 500);
        registerDialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Full Name:"));
        final JTextField fullNameField = new JTextField();
        formPanel.add(fullNameField);
        
        formPanel.add(new JLabel("Username:"));
        final JTextField newUsernameField = new JTextField();
        formPanel.add(newUsernameField);
        
        formPanel.add(new JLabel("Email:"));
        final JTextField emailField = new JTextField();
        formPanel.add(emailField);
        
        formPanel.add(new JLabel("Password:"));
        final JPasswordField newPasswordField = new JPasswordField();
        formPanel.add(newPasswordField);
        
        formPanel.add(new JLabel("Confirm Password:"));
        final JPasswordField confirmPasswordField = new JPasswordField();
        formPanel.add(confirmPasswordField);
        
        formPanel.add(new JLabel("Role:"));
        final JComboBox<String> roleRegisterCombo = new JComboBox<String>(new String[]{"User", "Admin"});
        formPanel.add(roleRegisterCombo);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton registerBtn = new JButton("Register");
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerDialog.dispose();
            }
        });
        
        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get values from fields
                String fullName = fullNameField.getText().trim();
                String username = newUsernameField.getText().trim();
                String email = emailField.getText().trim();
                String password = new String(newPasswordField.getPassword());
                String confirmPassword = new String(confirmPasswordField.getPassword());
                String role = (String) roleRegisterCombo.getSelectedItem();
                
                // Validate inputs
                boolean hasError = false;
                StringBuilder errorMessage = new StringBuilder();
                
                if (fullName.isEmpty()) {
                    hasError = true;
                    errorMessage.append("Full Name is required\n");
                }
                
                if (username.isEmpty()) {
                    hasError = true;
                    errorMessage.append("Username is required\n");
                }
                
                if (email.isEmpty()) {
                    hasError = true;
                    errorMessage.append("Email is required\n");
                }
                
                if (password.isEmpty()) {
                    hasError = true;
                    errorMessage.append("Password is required\n");
                }
                
                if (confirmPassword.isEmpty()) {
                    hasError = true;
                    errorMessage.append("Confirm Password is required\n");
                }
                
                if (!password.equals(confirmPassword)) {
                    hasError = true;
                    errorMessage.append("Passwords do not match\n");
                }
                
                if (password.length() < 6) {
                    hasError = true;
                    errorMessage.append("Password must be at least 6 characters\n");
                }
                
                if (hasError) {
                    JOptionPane.showMessageDialog(registerDialog, 
                        errorMessage.toString(), "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Validate email format
                if (!isValidEmail(email)) {
                    JOptionPane.showMessageDialog(registerDialog, 
                        "Please enter a valid email address (example@domain.com)", 
                        "Email Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Attempt to register user
                if (registerUser(fullName, username, email, password, role)) {
                    JOptionPane.showMessageDialog(registerDialog, 
                        "Registration successful!\nYou can now login with your credentials.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    registerDialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(registerDialog, 
                        "Registration failed! Username or email might already exist.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(registerBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        registerDialog.add(panel);
        registerDialog.setVisible(true);
    }
    
    private boolean isValidEmail(String email) {
        // Simple email validation
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        // Check for @ and .
        if (!email.contains("@") || !email.contains(".")) {
            return false;
        }
        
        // Check if @ comes before .
        int atIndex = email.indexOf("@");
        int dotIndex = email.lastIndexOf(".");
        
        if (atIndex > dotIndex) {
            return false;
        }
        
        // Check minimum length
        if (email.length() < 5) {
            return false;
        }
        
        return true;
    }
    
    private boolean registerUser(String fullName, String username, String email, String password, String role) {
        Connection conn = null;
        PreparedStatement pst = null;
        
        try {
            conn = DBConnection.getConnection();
            
            // Check if username already exists
            String checkSql = "SELECT COUNT(*) FROM user WHERE Username = ?";
            pst = conn.prepareStatement(checkSql);
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next() && rs.getInt(1) > 0) {
                return false; // Username already exists
            }
            pst.close();
            
            // Check if email already exists
            checkSql = "SELECT COUNT(*) FROM user WHERE Email = ?";
            pst = conn.prepareStatement(checkSql);
            pst.setString(1, email);
            rs = pst.executeQuery();
            
            if (rs.next() && rs.getInt(1) > 0) {
                return false; // Email already exists
            }
            pst.close();
            
            // Insert new user
            String insertSql = "INSERT INTO user (Username, PasswordHash, Email, FullName, Role, CreatedAt) VALUES (?, ?, ?, ?, ?, NOW())";
            pst = conn.prepareStatement(insertSql);
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, email);
            pst.setString(4, fullName);
            pst.setString(5, role);
            
            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Registration error: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    private void forgotPassword() {
        String username = JOptionPane.showInputDialog(this, 
            "Enter your username to reset password:", 
            "Forgot Password", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (username != null && !username.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "If the username exists, password reset instructions\n" +
                "have been sent to your registered email address.",
                "Password Reset", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void exitApplication() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to exit?", 
            "Exit EMMS",
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
    
    // Main method
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Launch the login GUI
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                LoginGUI loginGUI = new LoginGUI();
                loginGUI.setVisible(true);
            }
        });
    }
}