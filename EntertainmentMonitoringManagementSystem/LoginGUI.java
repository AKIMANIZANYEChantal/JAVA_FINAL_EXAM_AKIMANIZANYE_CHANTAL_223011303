package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginGUI extends JFrame {

    public class LoginFrame {

		public void setVisible(boolean b) {
			// TODO Auto-generated method stub
			
		}

	}

	// Components
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> comboRole;
    private JButton btnLogin, btnExit;

    public LoginGUI() {
        setTitle("Login System");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel for form
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(240, 248, 255)); // Light blue background

        // Labels and fields
        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);

        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        panel.add(new JLabel("Role:"));
        comboRole = new JComboBox<>(new String[]{"User", "Admin"});
        panel.add(comboRole);

        // Buttons
        btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(60, 179, 113)); // Green
        btnLogin.setForeground(Color.WHITE);

        btnExit = new JButton("Exit");
        btnExit.setBackground(new Color(220, 20, 60)); // Crimson
        btnExit.setForeground(Color.WHITE);

        panel.add(btnLogin);
        panel.add(btnExit);

        add(panel, BorderLayout.CENTER);

        // Button actions
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginAction();
            }
        });

        btnExit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    // Method to handle login
    private void loginAction() {
        String username = txtUsername.getText();
        String password = String.valueOf(txtPassword.getPassword());
        String role = comboRole.getSelectedItem().toString();

        // Simple role-based check (replace with DB authentication if needed)
        if (username.equals("user") && password.equals("user123") && role.equals("User")) {
            new UserDashboard();
            this.dispose();
        } else if (username.equals("admin") && password.equals("admin123") && role.equals("Admin")) {
            new AdminDashboard();
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username, password, or role!", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Inner class for User Dashboard
    class UserDashboard extends JFrame {
        public UserDashboard() {
            setTitle("User Dashboard");
            setSize(400, 300);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            getContentPane().setBackground(new Color(173, 216, 230)); // Light sky blue

            JLabel label = new JLabel("Welcome User!", SwingConstants.CENTER);
            label.setFont(new Font("Arial", Font.BOLD, 24));
            add(label);

            setVisible(true);
        }
    }

    // Inner class for Admin Dashboard
    class AdminDashboard extends JFrame {
        public AdminDashboard() {
            setTitle("Admin Dashboard");
            setSize(400, 300);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            getContentPane().setBackground(new Color(255, 228, 181)); // Light orange

            JLabel label = new JLabel("Welcome Admin!", SwingConstants.CENTER);
            label.setFont(new Font("Arial", Font.BOLD, 24));
            add(label);

            setVisible(true);
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginGUI();
            }
        });
    }}
