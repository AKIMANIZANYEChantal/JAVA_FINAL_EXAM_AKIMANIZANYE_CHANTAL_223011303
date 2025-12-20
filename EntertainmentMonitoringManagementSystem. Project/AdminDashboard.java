package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.*;
import java.util.Date;

public class AdminDashboard extends JFrame {
    private User currentUser;
    private JTabbedPane tabbedPane;
    
    public AdminDashboard(User user) {
        this.currentUser = user;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("EMMS - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        
        // Tabbed Panel for different sections
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Dashboard", createDashboardPanel());
        tabbedPane.addTab("User Management", createUserManagementPanel());
        tabbedPane.addTab("Event Management", createEventManagementPanel());
        tabbedPane.addTab("Sponsor Management", createSponsorManagementPanel());
        tabbedPane.addTab("Review Management", createReviewManagementPanel());
        tabbedPane.addTab("Ticket Management", createTicketManagementPanel());
        tabbedPane.addTab("Venue Management", createVenueManagementPanel());
        tabbedPane.addTab("VenueSponsor Management", createVenueSponsorManagementPanel());
        tabbedPane.addTab("Reports", createReportsPanel());
        tabbedPane.addTab("Settings", createSettingsPanel());
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(0, 60));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Logo/Title
        JLabel titleLabel = new JLabel("EMMS - Admin Portal");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        
        // User info panel
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);
        
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getFullName());
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        welcomeLabel.setForeground(Color.BLACK);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutButton.setBackground(new Color(220, 50, 50));
        logoutButton.setForeground(Color.BLACK);
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
        
        userPanel.add(welcomeLabel);
        userPanel.add(Box.createHorizontalStrut(20));
        userPanel.add(logoutButton);
        
        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(userPanel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private JPanel createDashboardPanel() {
        JPanel dashboardPanel = new JPanel(new BorderLayout());
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Stats cards panel
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        
        // Create stat cards
        statsPanel.add(createStatCard("Total Users", "150", new Color(0, 122, 204)));
        statsPanel.add(createStatCard("Active Events", "24", new Color(46, 204, 113)));
        statsPanel.add(createStatCard("Pending Bookings", "18", new Color(241, 196, 15)));
        statsPanel.add(createStatCard("Revenue Today", "$2,450", new Color(155, 89, 182)));
        statsPanel.add(createStatCard("New Registrations", "12", new Color(52, 152, 219)));
        statsPanel.add(createStatCard("System Health", "98%", new Color(39, 174, 96)));
        
        // Recent activity table
        String[] columns = {"Time", "Activity", "User", "Details"};
        Object[][] data = {
            {"10:30 AM", "User Registration", "john_doe", "New customer registered"},
            {"09:15 AM", "Event Created", "admin", "Music concert added"},
            {"08:45 AM", "Booking Made", "jane_smith", "2 tickets purchased"},
            {"Yesterday", "User Deleted", "admin", "Inactive user removed"}
        };
        
        JTable activityTable = new JTable(data, columns);
        activityTable.setRowHeight(30);
        activityTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        JScrollPane tableScroll = new JScrollPane(activityTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Recent Activity"));
        
        dashboardPanel.add(statsPanel, BorderLayout.NORTH);
        dashboardPanel.add(tableScroll, BorderLayout.CENTER);
        
        return dashboardPanel;
    }
    
    private JPanel createUserManagementPanel() {
        JPanel userPanel = new JPanel(new BorderLayout());
        userPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton addUserBtn = createToolbarButton("Add User", new Color(46, 204, 113));
        JButton editUserBtn = createToolbarButton("Edit User", new Color(52, 152, 219));
        JButton deleteUserBtn = createToolbarButton("Delete User", new Color(231, 76, 60));
        JButton refreshBtn = createToolbarButton("Refresh", new Color(149, 165, 166));
        
        // Add functionality to User Management buttons
        addUserBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddUserForm();
            }
        });
        
        editUserBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openEditUserForm();
            }
        });
        
        deleteUserBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedUser();
            }
        });
        
        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshUserTable();
            }
        });
        
        toolbar.add(addUserBtn);
        toolbar.add(editUserBtn);
        toolbar.add(deleteUserBtn);
        toolbar.add(refreshBtn);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        final JTextField searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchUsers(searchField.getText());
            }
        });
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        
        // User table
        String[] columns = {"ID", "Username", "Full Name", "Email", "Role", "Created", "Last Login", "Status"};
        Object[][] data = {
            {1, "admin", "System Admin", "admin@emms.com", "Admin", "2024-01-01", "2024-12-18", "Active"},
            {2, "john_doe", "John Doe", "john@email.com", "Customer", "2024-02-15", "2024-12-17", "Active"},
            {3, "jane_smith", "Jane Smith", "jane@email.com", "Customer", "2024-03-10", "2024-12-16", "Active"}
        };
        
        JTable userTable = new JTable(data, columns);
        userTable.setRowHeight(30);
        userTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Custom renderer for status column
        userTable.getColumnModel().getColumn(7).setCellRenderer(new StatusCellRenderer());
        
        JScrollPane tableScroll = new JScrollPane(userTable);
        
        userPanel.add(toolbar, BorderLayout.NORTH);
        userPanel.add(searchPanel, BorderLayout.SOUTH);
        userPanel.add(tableScroll, BorderLayout.CENTER);
        
        return userPanel;
    }
    
    private JPanel createEventManagementPanel() {
        JPanel eventPanel = new JPanel(new BorderLayout());
        eventPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create event button
        JButton createEventBtn = new JButton("+ Create New Event");
        createEventBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        createEventBtn.setBackground(new Color(46, 204, 113));
        createEventBtn.setForeground(Color.BLACK);
        createEventBtn.setPreferredSize(new Dimension(200, 40));
        createEventBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openCreateEventForm();
            }
        });
        
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(createEventBtn);
        
        // Events in cards layout
        JPanel eventsPanel = new JPanel(new GridLayout(0, 3, 20, 20));
        eventsPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        // Add event cards
        eventsPanel.add(createEventCard("Music Concert", "Dec 25, 2024", "500", "$50", "Active"));
        eventsPanel.add(createEventCard("Tech Conference", "Jan 15, 2025", "300", "$100", "Active"));
        eventsPanel.add(createEventCard("Art Exhibition", "Feb 10, 2025", "200", "$30", "Upcoming"));
        eventsPanel.add(createEventCard("Sports Tournament", "Mar 05, 2025", "1000", "$20", "Planning"));
        eventsPanel.add(createEventCard("Food Festival", "Apr 12, 2025", "800", "$15", "Active"));
        eventsPanel.add(createEventCard("Theater Play", "May 20, 2025", "150", "$40", "Upcoming"));
        
        eventPanel.add(topPanel, BorderLayout.NORTH);
        eventPanel.add(eventsPanel, BorderLayout.CENTER);
        
        return eventPanel;
    }
    
    // NEW: Sponsor Management Panel
    private JPanel createSponsorManagementPanel() {
        JPanel sponsorPanel = new JPanel(new BorderLayout());
        sponsorPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton addSponsorBtn = createToolbarButton("Add Sponsor", new Color(46, 204, 113));
        JButton editSponsorBtn = createToolbarButton("Edit Sponsor", new Color(52, 152, 219));
        JButton deleteSponsorBtn = createToolbarButton("Delete Sponsor", new Color(231, 76, 60));
        JButton refreshSponsorBtn = createToolbarButton("Refresh", new Color(149, 165, 166));
        
        // Add functionality to Sponsor Management buttons
        addSponsorBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddSponsorForm();
            }
        });
        
        editSponsorBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openEditSponsorForm();
            }
        });
        
        deleteSponsorBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedSponsor();
            }
        });
        
        refreshSponsorBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshSponsorTable();
            }
        });
        
        toolbar.add(addSponsorBtn);
        toolbar.add(editSponsorBtn);
        toolbar.add(deleteSponsorBtn);
        toolbar.add(refreshSponsorBtn);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        final JTextField searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchSponsors(searchField.getText());
            }
        });
        searchPanel.add(new JLabel("Search Sponsor:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        
        // Sponsor table
        String[] columns = {"Sponsor ID", "Company Name", "Contact Person", "Email", "Phone", "Sponsorship Level", "Status"};
        Object[][] data = {
            {1, "TechCorp Inc.", "John Smith", "john@techcorp.com", "+123456789", "Platinum", "Active"},
            {2, "SoftSystems Ltd", "Jane Doe", "jane@softsystems.com", "+987654321", "Gold", "Active"},
            {3, "Global Solutions", "Bob Wilson", "bob@globalsolutions.com", "+1122334455", "Silver", "Inactive"}
        };
        
        JTable sponsorTable = new JTable(data, columns);
        sponsorTable.setRowHeight(30);
        sponsorTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane tableScroll = new JScrollPane(sponsorTable);
        
        sponsorPanel.add(toolbar, BorderLayout.NORTH);
        sponsorPanel.add(searchPanel, BorderLayout.SOUTH);
        sponsorPanel.add(tableScroll, BorderLayout.CENTER);
        
        return sponsorPanel;
    }
    
    // NEW: Review Management Panel
    private JPanel createReviewManagementPanel() {
        JPanel reviewPanel = new JPanel(new BorderLayout());
        reviewPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton viewReviewBtn = createToolbarButton("View Review", new Color(52, 152, 219));
        JButton approveReviewBtn = createToolbarButton("Approve", new Color(46, 204, 113));
        JButton rejectReviewBtn = createToolbarButton("Reject", new Color(231, 76, 60));
        JButton deleteReviewBtn = createToolbarButton("Delete", new Color(149, 165, 166));
        
        // Add functionality to Review Management buttons
        viewReviewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewSelectedReview();
            }
        });
        
        approveReviewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                approveSelectedReview();
            }
        });
        
        rejectReviewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rejectSelectedReview();
            }
        });
        
        deleteReviewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedReview();
            }
        });
        
        toolbar.add(viewReviewBtn);
        toolbar.add(approveReviewBtn);
        toolbar.add(rejectReviewBtn);
        toolbar.add(deleteReviewBtn);
        
        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.add(new JLabel("Filter by:"));
        final JComboBox<String> filterCombo = new JComboBox<>(new String[]{"All Reviews", "Pending", "Approved", "Rejected"});
        JButton filterBtn = new JButton("Apply Filter");
        filterBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                filterReviews((String) filterCombo.getSelectedItem());
            }
        });
        filterPanel.add(filterCombo);
        filterPanel.add(Box.createHorizontalStrut(10));
        filterPanel.add(filterBtn);
        
        // Review table
        String[] columns = {"Review ID", "Event", "User", "Rating", "Review Date", "Status", "Action"};
        Object[][] data = {
            {1, "Music Concert", "john_doe", "★★★★★", "2024-12-15", "Approved", "View"},
            {2, "Tech Conference", "jane_smith", "★★★☆☆", "2024-12-16", "Pending", "Approve"},
            {3, "Art Exhibition", "bob_jones", "★★★★☆", "2024-12-17", "Rejected", "View"}
        };
        
        JTable reviewTable = new JTable(data, columns);
        reviewTable.setRowHeight(30);
        reviewTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane tableScroll = new JScrollPane(reviewTable);
        
        reviewPanel.add(toolbar, BorderLayout.NORTH);
        reviewPanel.add(filterPanel, BorderLayout.SOUTH);
        reviewPanel.add(tableScroll, BorderLayout.CENTER);
        
        return reviewPanel;
    }
    
    // NEW: Ticket Management Panel
    private JPanel createTicketManagementPanel() {
        JPanel ticketPanel = new JPanel(new BorderLayout());
        ticketPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton createTicketBtn = createToolbarButton("Create Ticket", new Color(46, 204, 113));
        JButton viewTicketBtn = createToolbarButton("View Ticket", new Color(52, 152, 219));
        JButton cancelTicketBtn = createToolbarButton("Cancel Ticket", new Color(231, 76, 60));
        JButton printTicketBtn = createToolbarButton("Print Ticket", new Color(155, 89, 182));
        
        // Add functionality to Ticket Management buttons
        createTicketBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openCreateTicketForm();
            }
        });
        
        viewTicketBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewSelectedTicket();
            }
        });
        
        cancelTicketBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelSelectedTicket();
            }
        });
        
        printTicketBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                printSelectedTicket();
            }
        });
        
        toolbar.add(createTicketBtn);
        toolbar.add(viewTicketBtn);
        toolbar.add(cancelTicketBtn);
        toolbar.add(printTicketBtn);
        
        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 10, 0));
        statsPanel.add(createTicketStatCard("Total Tickets", "1,245", new Color(52, 152, 219)));
        statsPanel.add(createTicketStatCard("Sold Today", "45", new Color(46, 204, 113)));
        statsPanel.add(createTicketStatCard("Cancelled", "12", new Color(241, 196, 15)));
        statsPanel.add(createTicketStatCard("Revenue", "$12,450", new Color(155, 89, 182)));
        
        // Ticket table
        String[] columns = {"Ticket ID", "Event", "Customer", "Type", "Price", "Purchase Date", "Status"};
        Object[][] data = {
            {"TKT001", "Music Concert", "john_doe", "VIP", "$100", "2024-12-15", "Confirmed"},
            {"TKT002", "Tech Conference", "jane_smith", "Regular", "$50", "2024-12-16", "Pending"},
            {"TKT003", "Art Exhibition", "bob_jones", "Student", "$25", "2024-12-17", "Cancelled"}
        };
        
        JTable ticketTable = new JTable(data, columns);
        ticketTable.setRowHeight(30);
        ticketTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane tableScroll = new JScrollPane(ticketTable);
        
        ticketPanel.add(toolbar, BorderLayout.NORTH);
        ticketPanel.add(statsPanel, BorderLayout.CENTER);
        ticketPanel.add(tableScroll, BorderLayout.SOUTH);
        
        return ticketPanel;
    }
    
    // NEW: Venue Management Panel
    private JPanel createVenueManagementPanel() {
        JPanel venuePanel = new JPanel(new BorderLayout());
        venuePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton addVenueBtn = createToolbarButton("Add Venue", new Color(46, 204, 113));
        JButton editVenueBtn = createToolbarButton("Edit Venue", new Color(52, 152, 219));
        JButton deleteVenueBtn = createToolbarButton("Delete Venue", new Color(231, 76, 60));
        JButton viewVenueBtn = createToolbarButton("View Details", new Color(149, 165, 166));
        
        // Add functionality to Venue Management buttons
        addVenueBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddVenueForm();
            }
        });
        
        editVenueBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openEditVenueForm();
            }
        });
        
        deleteVenueBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedVenue();
            }
        });
        
        viewVenueBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewVenueDetails();
            }
        });
        
        toolbar.add(addVenueBtn);
        toolbar.add(editVenueBtn);
        toolbar.add(deleteVenueBtn);
        toolbar.add(viewVenueBtn);
        
        // Venue cards layout
        JPanel venuesPanel = new JPanel(new GridLayout(0, 3, 20, 20));
        venuesPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        // Add venue cards
        venuesPanel.add(createVenueCard("Grand Concert Hall", "5000 seats", "Downtown", "$5000/day", "Available"));
        venuesPanel.add(createVenueCard("Tech Convention Center", "3000 seats", "Business District", "$3000/day", "Booked"));
        venuesPanel.add(createVenueCard("Art Gallery Space", "200 seats", "Arts District", "$1000/day", "Available"));
        venuesPanel.add(createVenueCard("Sports Arena", "10000 seats", "Sports Complex", "$8000/day", "Maintenance"));
        venuesPanel.add(createVenueCard("Community Center", "500 seats", "Suburb", "$800/day", "Available"));
        venuesPanel.add(createVenueCard("Outdoor Park", "Unlimited", "City Park", "$2000/day", "Seasonal"));
        
        venuePanel.add(toolbar, BorderLayout.NORTH);
        venuePanel.add(venuesPanel, BorderLayout.CENTER);
        
        return venuePanel;
    }
    
    // NEW: VenueSponsor Management Panel
    private JPanel createVenueSponsorManagementPanel() {
        JPanel venueSponsorPanel = new JPanel(new BorderLayout());
        venueSponsorPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton assignSponsorBtn = createToolbarButton("Assign Sponsor", new Color(46, 204, 113));
        JButton removeSponsorBtn = createToolbarButton("Remove Sponsor", new Color(231, 76, 60));
        JButton viewDetailsBtn = createToolbarButton("View Details", new Color(52, 152, 219));
        JButton generateReportBtn = createToolbarButton("Generate Report", new Color(155, 89, 182));
        
        // Add functionality to VenueSponsor Management buttons
        assignSponsorBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAssignSponsorForm();
            }
        });
        
        removeSponsorBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeSelectedSponsor();
            }
        });
        
        viewDetailsBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAssignmentDetails();
            }
        });
        
        generateReportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateSponsorReport();
            }
        });
        
        toolbar.add(assignSponsorBtn);
        toolbar.add(removeSponsorBtn);
        toolbar.add(viewDetailsBtn);
        toolbar.add(generateReportBtn);
        
        // Assignment table
        String[] columns = {"Assignment ID", "Venue", "Sponsor", "Start Date", "End Date", "Amount", "Status"};
        Object[][] data = {
            {1, "Grand Concert Hall", "TechCorp Inc.", "2024-01-01", "2024-12-31", "$50,000", "Active"},
            {2, "Tech Convention Center", "SoftSystems Ltd", "2024-03-01", "2025-02-28", "$30,000", "Active"},
            {3, "Sports Arena", "Global Solutions", "2024-06-01", "2024-11-30", "$25,000", "Expired"}
        };
        
        JTable assignmentTable = new JTable(data, columns);
        assignmentTable.setRowHeight(30);
        assignmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane tableScroll = new JScrollPane(assignmentTable);
        
        venueSponsorPanel.add(toolbar, BorderLayout.NORTH);
        venueSponsorPanel.add(tableScroll, BorderLayout.CENTER);
        
        return venueSponsorPanel;
    }
    
    private JPanel createReportsPanel() {
        JPanel reportsPanel = new JPanel(new BorderLayout());
        reportsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Report type selection
        JPanel reportTypePanel = new JPanel(new GridLayout(1, 4, 10, 10));
        
        JButton userReportBtn = createReportTypeButton("User Report", new Color(52, 152, 219));
        JButton salesReportBtn = createReportTypeButton("Sales Report", new Color(46, 204, 113));
        JButton eventReportBtn = createReportTypeButton("Event Report", new Color(155, 89, 182));
        JButton systemLogsBtn = createReportTypeButton("System Logs", new Color(241, 196, 15));
        
        // Add functionality to Report buttons
        userReportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateUserReport();
            }
        });
        
        salesReportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateSalesReport();
            }
        });
        
        eventReportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateEventReport();
            }
        });
        
        systemLogsBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewSystemLogs();
            }
        });
        
        reportTypePanel.add(userReportBtn);
        reportTypePanel.add(salesReportBtn);
        reportTypePanel.add(eventReportBtn);
        reportTypePanel.add(systemLogsBtn);
        
        // Date range selector
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        datePanel.add(new JLabel("Date Range:"));
        final JComboBox<String> dateRange = new JComboBox<>(new String[]{"Today", "Last 7 Days", "Last 30 Days", "Custom Range"});
        JButton generateBtn = new JButton("Generate Report");
        generateBtn.setBackground(new Color(0, 102, 204));
        generateBtn.setForeground(Color.WHITE);
        generateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateReport((String) dateRange.getSelectedItem());
            }
        });
        
        datePanel.add(dateRange);
        datePanel.add(Box.createHorizontalStrut(20));
        datePanel.add(generateBtn);
        
        // Chart/Graph placeholder
        JPanel chartPanel = new JPanel(new BorderLayout());
        chartPanel.setBorder(BorderFactory.createTitledBorder("Report Visualization"));
        chartPanel.setPreferredSize(new Dimension(0, 300));
        JLabel chartLabel = new JLabel("<html><div style='text-align: center;'><h3>Report Chart</h3><p>Select report type and click generate</p></div></html>", SwingConstants.CENTER);
        chartPanel.add(chartLabel, BorderLayout.CENTER);
        
        // Report table placeholder
        JTextArea reportArea = new JTextArea();
        reportArea.setText("Report data will appear here...\n\n1. Total Users: 150\n2. Active Events: 24\n3. Total Revenue: $45,670\n4. Average Ticket Price: $35.50");
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane reportScroll = new JScrollPane(reportArea);
        reportScroll.setBorder(BorderFactory.createTitledBorder("Report Details"));
        
        reportsPanel.add(reportTypePanel, BorderLayout.NORTH);
        reportsPanel.add(datePanel, BorderLayout.CENTER);
        reportsPanel.add(chartPanel, BorderLayout.WEST);
        reportsPanel.add(reportScroll, BorderLayout.CENTER);
        
        return reportsPanel;
    }
    
    private JPanel createSettingsPanel() {
        JPanel settingsPanel = new JPanel(new BorderLayout());
        settingsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Settings tabs
        JTabbedPane settingsTabs = new JTabbedPane();
        
        // System Settings
        JPanel systemPanel = new JPanel(new GridLayout(0, 2, 20, 15));
        systemPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        final JTextField systemName = new JTextField("EMMS - Event Management");
        final JSpinner maxUsers = new JSpinner(new SpinnerNumberModel(1000, 100, 10000, 100));
        final JCheckBox emailNotifications = new JCheckBox("", true);
        final JCheckBox maintenanceMode = new JCheckBox("", false);
        
        systemPanel.add(new JLabel("System Name:"));
        systemPanel.add(systemName);
        
        systemPanel.add(new JLabel("Max Users:"));
        systemPanel.add(maxUsers);
        
        systemPanel.add(new JLabel("Enable Email Notifications:"));
        systemPanel.add(emailNotifications);
        
        systemPanel.add(new JLabel("Maintenance Mode:"));
        systemPanel.add(maintenanceMode);
        
        // Profile Settings
        JPanel profilePanel = new JPanel(new GridLayout(0, 2, 20, 15));
        profilePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        final JTextField fullNameField = new JTextField(currentUser.getFullName());
        final JTextField emailField = new JTextField(currentUser.getEmail());
        final JPasswordField currentPasswordField = new JPasswordField();
        final JPasswordField newPasswordField = new JPasswordField();
        final JPasswordField confirmPasswordField = new JPasswordField();
        
        profilePanel.add(new JLabel("Full Name:"));
        profilePanel.add(fullNameField);
        
        profilePanel.add(new JLabel("Email:"));
        profilePanel.add(emailField);
        
        profilePanel.add(new JLabel("Current Password:"));
        profilePanel.add(currentPasswordField);
        
        profilePanel.add(new JLabel("New Password:"));
        profilePanel.add(newPasswordField);
        
        profilePanel.add(new JLabel("Confirm Password:"));
        profilePanel.add(confirmPasswordField);
        
        settingsTabs.addTab("System Settings", systemPanel);
        settingsTabs.addTab("Profile Settings", profilePanel);
        
        // Save button
        JButton saveBtn = new JButton("Save Changes");
        saveBtn.setBackground(new Color(46, 204, 113));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveBtn.setPreferredSize(new Dimension(150, 40));
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveSettings(systemName.getText(), (Integer) maxUsers.getValue(),
                            emailNotifications.isSelected(), maintenanceMode.isSelected(),
                            fullNameField.getText(), emailField.getText(),
                            new String(currentPasswordField.getPassword()),
                            new String(newPasswordField.getPassword()),
                            new String(confirmPasswordField.getPassword()));
            }
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(saveBtn);
        
        settingsPanel.add(settingsTabs, BorderLayout.CENTER);
        settingsPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return settingsPanel;
    }
    
    // ============== BUTTON FUNCTIONALITY METHODS ==============
    
    // User Management Functions
    private void openAddUserForm() {
        JOptionPane.showMessageDialog(this, "Opening Add User Form...\nThis would open a dialog to add new user.");
    }
    
    private void openEditUserForm() {
        JOptionPane.showMessageDialog(this, "Opening Edit User Form...\nThis would open a dialog to edit selected user.");
    }
    
    private void deleteSelectedUser() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete the selected user?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "User deleted successfully!");
        }
    }
    
    private void refreshUserTable() {
        JOptionPane.showMessageDialog(this, "Refreshing user table...");
    }
    
    private void searchUsers(String query) {
        JOptionPane.showMessageDialog(this, "Searching users for: " + query);
    }
    
    // Event Management Functions
    private void openCreateEventForm() {
        JOptionPane.showMessageDialog(this, "Opening Create Event Form...\nThis would open a dialog to create new event.");
    }
    
    // Sponsor Management Functions
    private void openAddSponsorForm() {
        JOptionPane.showMessageDialog(this, "Opening Add Sponsor Form...\nThis would open a dialog to add new sponsor.");
    }
    
    private void openEditSponsorForm() {
        JOptionPane.showMessageDialog(this, "Opening Edit Sponsor Form...\nThis would open a dialog to edit selected sponsor.");
    }
    
    private void deleteSelectedSponsor() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete the selected sponsor?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Sponsor deleted successfully!");
        }
    }
    
    private void refreshSponsorTable() {
        JOptionPane.showMessageDialog(this, "Refreshing sponsor table...");
    }
    
    private void searchSponsors(String query) {
        JOptionPane.showMessageDialog(this, "Searching sponsors for: " + query);
    }
    
    // Review Management Functions
    private void viewSelectedReview() {
        JOptionPane.showMessageDialog(this, "Viewing selected review details...");
    }
    
    private void approveSelectedReview() {
        JOptionPane.showMessageDialog(this, "Review approved successfully!");
    }
    
    private void rejectSelectedReview() {
        JOptionPane.showMessageDialog(this, "Review rejected successfully!");
    }
    
    private void deleteSelectedReview() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete the selected review?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Review deleted successfully!");
        }
    }
    
    private void filterReviews(String filter) {
        JOptionPane.showMessageDialog(this, "Filtering reviews by: " + filter);
    }
    
    // Ticket Management Functions
    private void openCreateTicketForm() {
        JOptionPane.showMessageDialog(this, "Opening Create Ticket Form...\nThis would open a dialog to create new ticket.");
    }
    
    private void viewSelectedTicket() {
        JOptionPane.showMessageDialog(this, "Viewing selected ticket details...");
    }
    
    private void cancelSelectedTicket() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to cancel the selected ticket?", 
            "Confirm Cancel", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Ticket cancelled successfully!");
        }
    }
    
    private void printSelectedTicket() {
        JOptionPane.showMessageDialog(this, "Printing selected ticket...");
    }
    
    // Venue Management Functions
    private void openAddVenueForm() {
        JOptionPane.showMessageDialog(this, "Opening Add Venue Form...\nThis would open a dialog to add new venue.");
    }
    
    private void openEditVenueForm() {
        JOptionPane.showMessageDialog(this, "Opening Edit Venue Form...\nThis would open a dialog to edit selected venue.");
    }
    
    private void deleteSelectedVenue() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete the selected venue?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Venue deleted successfully!");
        }
    }
    
    private void viewVenueDetails() {
        JOptionPane.showMessageDialog(this, "Viewing venue details...");
    }
    
    // VenueSponsor Management Functions
    private void openAssignSponsorForm() {
        JOptionPane.showMessageDialog(this, "Opening Assign Sponsor Form...\nThis would open a dialog to assign sponsor to venue.");
    }
    
    private void removeSelectedSponsor() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to remove the selected sponsor assignment?", 
            "Confirm Remove", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Sponsor assignment removed successfully!");
        }
    }
    
    private void viewAssignmentDetails() {
        JOptionPane.showMessageDialog(this, "Viewing assignment details...");
    }
    
    private void generateSponsorReport() {
        JOptionPane.showMessageDialog(this, "Generating sponsor report...");
    }
    
    // Report Functions
    private void generateUserReport() {
        JOptionPane.showMessageDialog(this, "Generating user report...");
    }
    
    private void generateSalesReport() {
        JOptionPane.showMessageDialog(this, "Generating sales report...");
    }
    
    private void generateEventReport() {
        JOptionPane.showMessageDialog(this, "Generating event report...");
    }
    
    private void viewSystemLogs() {
        JOptionPane.showMessageDialog(this, "Viewing system logs...");
    }
    
    private void generateReport(String dateRange) {
        JOptionPane.showMessageDialog(this, "Generating report for: " + dateRange);
    }
    
    // Settings Functions
    private void saveSettings(String systemName, int maxUsers, boolean emailNotifications,
                            boolean maintenanceMode, String fullName, String email,
                            String currentPassword, String newPassword, String confirmPassword) {
        // Validate passwords if changing
        if (!newPassword.isEmpty()) {
            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "New passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (currentPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter current password!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        JOptionPane.showMessageDialog(this, 
            "Settings saved successfully!\n\n" +
            "System Name: " + systemName + "\n" +
            "Max Users: " + maxUsers + "\n" +
            "Email Notifications: " + (emailNotifications ? "Enabled" : "Disabled") + "\n" +
            "Maintenance Mode: " + (maintenanceMode ? "Enabled" : "Disabled") + "\n" +
            "Profile updated for: " + fullName,
            "Settings Saved", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Helper methods for creating UI components
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(Color.GRAY);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(color);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    // NEW: Helper method for ticket stats
    private JPanel createTicketStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        titleLabel.setForeground(Color.GRAY);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        valueLabel.setForeground(color);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JButton createToolbarButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        return button;
    }
    
    private JPanel createEventCard(final String title, String date, String capacity, String price, String status) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        card.setPreferredSize(new Dimension(250, 180));
        
        // Title
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        // Details
        JPanel detailsPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        detailsPanel.setOpaque(false);
        
        detailsPanel.add(new JLabel("Date:"));
        detailsPanel.add(new JLabel(date));
        detailsPanel.add(new JLabel("Capacity:"));
        detailsPanel.add(new JLabel(capacity));
        detailsPanel.add(new JLabel("Price:"));
        detailsPanel.add(new JLabel(price));
        
        // Status badge
        JLabel statusLabel = new JLabel(status);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setOpaque(true);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        
        Color statusColor;
        switch (status) {
            case "Active": statusColor = new Color(46, 204, 113); break;
            case "Upcoming": statusColor = new Color(52, 152, 219); break;
            case "Planning": statusColor = new Color(241, 196, 15); break;
            default: statusColor = Color.GRAY;
        }
        statusLabel.setBackground(statusColor);
        statusLabel.setForeground(Color.BLACK);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        actionPanel.setOpaque(false);
        
        JButton editBtn = new JButton("Edit");
        editBtn.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        editBtn.setPreferredSize(new Dimension(70, 25));
        editBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(AdminDashboard.this, "Editing event: " + title);
            }
        });
        
        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        deleteBtn.setPreferredSize(new Dimension(70, 25));
        deleteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(AdminDashboard.this, 
                    "Delete event: " + title + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    JOptionPane.showMessageDialog(AdminDashboard.this, "Event deleted: " + title);
                }
            }
        });
        
        actionPanel.add(editBtn);
        actionPanel.add(deleteBtn);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(detailsPanel, BorderLayout.CENTER);
        card.add(statusLabel, BorderLayout.SOUTH);
        card.add(actionPanel, BorderLayout.EAST);
        
        return card;
    }
    
    // NEW: Helper method for venue cards
    private JPanel createVenueCard(final String name, final String capacity, final String location, final String price, final String status) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        card.setPreferredSize(new Dimension(250, 180));
        
        // Title
        JLabel titleLabel = new JLabel(name);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        // Details
        JPanel detailsPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        detailsPanel.setOpaque(false);
        
        detailsPanel.add(new JLabel("Capacity:"));
        detailsPanel.add(new JLabel(capacity));
        detailsPanel.add(new JLabel("Location:"));
        detailsPanel.add(new JLabel(location));
        detailsPanel.add(new JLabel("Price:"));
        detailsPanel.add(new JLabel(price));
        detailsPanel.add(new JLabel("Status:"));
        
        // Status badge
        JLabel statusLabel = new JLabel(status);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setOpaque(true);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        
        Color statusColor;
        switch (status) {
            case "Available": statusColor = new Color(46, 204, 113); break;
            case "Booked": statusColor = new Color(52, 152, 219); break;
            case "Maintenance": statusColor = new Color(241, 196, 15); break;
            case "Seasonal": statusColor = new Color(155, 89, 182); break;
            default: statusColor = Color.GRAY;
        }
        statusLabel.setBackground(statusColor);
        statusLabel.setForeground(Color.BLACK);
        
        // Replace the status text with the status badge
        detailsPanel.add(statusLabel);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        actionPanel.setOpaque(false);
        
        JButton viewBtn = new JButton("View");
        viewBtn.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        viewBtn.setPreferredSize(new Dimension(70, 25));
        viewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(AdminDashboard.this, 
                    "Venue Details:\n\n" +
                    "Name: " + name + "\n" +
                    "Capacity: " + capacity + "\n" +
                    "Location: " + location + "\n" +
                    "Price: " + price + "\n" +
                    "Status: " + status);
            }
        });
        
        JButton bookBtn = new JButton("Book");
        bookBtn.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        bookBtn.setPreferredSize(new Dimension(70, 25));
        bookBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(AdminDashboard.this, "Booking venue: " + name);
            }
        });
        
        actionPanel.add(viewBtn);
        actionPanel.add(bookBtn);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(detailsPanel, BorderLayout.CENTER);
        card.add(actionPanel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JButton createReportTypeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        return button;
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            // Return to login screen
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                	new LoginGUI().setVisible(true);

                }
            });
        }
    }
    
    // Custom table cell renderer for status column
    class StatusCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (value != null) {
                String status = value.toString();
                setHorizontalAlignment(SwingConstants.CENTER);
                setOpaque(true);
                setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                
                if (status.equals("Active")) {
                    setBackground(new Color(46, 204, 113, 50));
                    setForeground(new Color(39, 174, 96));
                } else if (status.equals("Inactive")) {
                    setBackground(new Color(231, 76, 60, 50));
                    setForeground(new Color(192, 57, 43));
                } else {
                    setBackground(new Color(241, 196, 15, 50));
                    setForeground(new Color(243, 156, 18));
                }
            }
            
            return c;
        }
    }
    
    // Main function for testing the AdminDashboard
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create a sample user for testing
        final User testUser = new User();
        
        // Launch the AdminDashboard
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AdminDashboard(testUser).setVisible(true);
            }
        });
    }
}