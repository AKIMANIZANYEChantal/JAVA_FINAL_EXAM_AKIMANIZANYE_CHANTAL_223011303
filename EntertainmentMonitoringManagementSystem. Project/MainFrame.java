package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Entertainment Monitoring Management System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Add your panels
        tabbedPane.addTab("Tickets", new TicketManagementPanel());
        tabbedPane.addTab("Sponsors", new SponsorManagementPanel());
        tabbedPane.addTab("Reviews", new ReviewManagementPanel());
        tabbedPane.addTab("Venue Sponsors", new VenueSponsorManagementPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Run UI in Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // Ensure database connection is initialized
                try {
                    DBConnection.getConnection();
                } catch(Exception e) {
                    JOptionPane.showMessageDialog(null, "Failed to connect to database:\n" + e.getMessage());
                    System.exit(1);
                }

                // Show main frame
                MainFrame frame = new MainFrame();
                frame.setVisible(true);
            }
        });
    }
}
