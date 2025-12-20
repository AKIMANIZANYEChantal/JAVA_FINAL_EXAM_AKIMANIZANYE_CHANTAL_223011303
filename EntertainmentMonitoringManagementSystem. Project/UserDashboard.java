package com.EntertainmentMonitoringManagementSystem;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UserDashboard extends JFrame {
    private User currentUser;
    private JTabbedPane tabbedPane;
    
    // Data storage for user's data
    private DefaultTableModel eventModel;
    private DefaultTableModel bookingModel;
    private DefaultTableModel reviewModel;
    private DefaultTableModel preferenceModel;
    
    // For storing actual data
    private ArrayList<Event> userEvents = new ArrayList<Event>();
    private ArrayList<Booking> userBookings = new ArrayList<Booking>();
    private ArrayList<Review> userReviews = new ArrayList<Review>();
    private ArrayList<Preference> userPreferences = new ArrayList<Preference>();
    
    // Data model classes
    class Event {
        int id;
        String name;
        String date;
        String venue;
        int capacity;
        double price;
        String type;
        String status;
        boolean isUserCreated;
        
        Event(int id, String name, String date, String venue, int capacity, double price, String type, String status, boolean isUserCreated) {
            this.id = id;
            this.name = name;
            this.date = date;
            this.venue = venue;
            this.capacity = capacity;
            this.price = price;
            this.type = type;
            this.status = status;
            this.isUserCreated = isUserCreated;
        }
    }
    
    class Booking {
        String bookingId;
        String eventName;
        String bookingDate;
        int tickets;
        double totalAmount;
        String status;
        String paymentMethod;
        
        Booking(String bookingId, String eventName, String bookingDate, int tickets, double totalAmount, String status, String paymentMethod) {
            this.bookingId = bookingId;
            this.eventName = eventName;
            this.bookingDate = bookingDate;
            this.tickets = tickets;
            this.totalAmount = totalAmount;
            this.status = status;
            this.paymentMethod = paymentMethod;
        }
    }
    
    class Review {
        int reviewId;
        String eventName;
        int rating;
        String comment;
        String reviewDate;
        String status;
        
        Review(int reviewId, String eventName, int rating, String comment, String reviewDate, String status) {
            this.reviewId = reviewId;
            this.eventName = eventName;
            this.rating = rating;
            this.comment = comment;
            this.reviewDate = reviewDate;
            this.status = status;
        }
    }
    
    class Preference {
        int prefId;
        String category;
        String preference;
        String notificationType;
        boolean isActive;
        
        Preference(int prefId, String category, String preference, String notificationType, boolean isActive) {
            this.prefId = prefId;
            this.category = category;
            this.preference = preference;
            this.notificationType = notificationType;
            this.isActive = isActive;
        }
    }
    
    public UserDashboard(User user) {
        this.currentUser = user;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("EMMS - User Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        
        // Tabbed Panel for different sections
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("My Dashboard", createDashboardPanel());
        tabbedPane.addTab("My Events", createEventsPanel());
        tabbedPane.addTab("My Bookings", createBookingsPanel());
        tabbedPane.addTab("My Reviews", createReviewsPanel());
        tabbedPane.addTab("My Preferences", createPreferencesPanel());
        tabbedPane.addTab("Profile", createProfilePanel());
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(63, 81, 181));
        headerPanel.setPreferredSize(new Dimension(0, 60));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Logo/Title
        JLabel titleLabel = new JLabel("EMMS - User Portal");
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
        logoutButton.setBackground(new Color(244, 67, 54));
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
        statsPanel.add(createStatCard("My Events", String.valueOf(userEvents.size()), new Color(63, 81, 181)));
        statsPanel.add(createStatCard("My Bookings", String.valueOf(userBookings.size()), new Color(76, 175, 80)));
        statsPanel.add(createStatCard("My Reviews", String.valueOf(userReviews.size()), new Color(255, 152, 0)));
        statsPanel.add(createStatCard("Upcoming Events", "0", new Color(156, 39, 176)));
        statsPanel.add(createStatCard("Pending Bookings", "0", new Color(33, 150, 243)));
        statsPanel.add(createStatCard("Wallet Balance", "$0.00", new Color(0, 150, 136)));
        
        // Quick actions panel
        JPanel actionsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        actionsPanel.setBorder(BorderFactory.createTitledBorder("Quick Actions"));
        
        JButton createEventBtn = createQuickActionButton("Create Event", new Color(76, 175, 80));
        JButton bookTicketBtn = createQuickActionButton("Book Ticket", new Color(33, 150, 243));
        JButton writeReviewBtn = createQuickActionButton("Write Review", new Color(255, 152, 0));
        JButton updateProfileBtn = createQuickActionButton("Update Profile", new Color(156, 39, 176));
        
        createEventBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(1);
                addNewEvent();
            }
        });
        
        bookTicketBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(2);
                addNewBooking();
            }
        });
        
        writeReviewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(3);
                addNewReview();
            }
        });
        
        updateProfileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tabbedPane.setSelectedIndex(5);
            }
        });
        
        actionsPanel.add(createEventBtn);
        actionsPanel.add(bookTicketBtn);
        actionsPanel.add(writeReviewBtn);
        actionsPanel.add(updateProfileBtn);
        
        // Upcoming events list
        JPanel upcomingPanel = new JPanel(new BorderLayout());
        upcomingPanel.setBorder(BorderFactory.createTitledBorder("Recently Added Events"));
        
        String[] columns = {"Event Name", "Date", "Venue", "Status"};
        DefaultTableModel upcomingModel = new DefaultTableModel(columns, 0);
        JTable upcomingTable = new JTable(upcomingModel);
        upcomingTable.setRowHeight(30);
        
        JScrollPane upcomingScroll = new JScrollPane(upcomingTable);
        upcomingPanel.add(upcomingScroll, BorderLayout.CENTER);
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(statsPanel, BorderLayout.CENTER);
        topPanel.add(actionsPanel, BorderLayout.SOUTH);
        
        dashboardPanel.add(topPanel, BorderLayout.NORTH);
        dashboardPanel.add(upcomingPanel, BorderLayout.CENTER);
        
        return dashboardPanel;
    }
    
    private JPanel createEventsPanel() {
        JPanel eventsPanel = new JPanel(new BorderLayout());
        eventsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton addEventBtn = createToolbarButton("Add Event", new Color(76, 175, 80));
        JButton editEventBtn = createToolbarButton("Edit Event", new Color(33, 150, 243));
        JButton deleteEventBtn = createToolbarButton("Delete Event", new Color(244, 67, 54));
        JButton refreshBtn = createToolbarButton("Refresh", new Color(158, 158, 158));
        
        addEventBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addNewEvent();
            }
        });
        
        editEventBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelectedEvent();
            }
        });
        
        deleteEventBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedEvent();
            }
        });
        
        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshEventTable();
            }
        });
        
        toolbar.add(addEventBtn);
        toolbar.add(editEventBtn);
        toolbar.add(deleteEventBtn);
        toolbar.add(refreshBtn);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        final JTextField searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchEvents(searchField.getText());
            }
        });
        searchPanel.add(new JLabel("Search Events:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        
        // Events table
        String[] columns = {"ID", "Event Name", "Date", "Venue", "Capacity", "Price", "Type", "Status"};
        eventModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable eventTable = new JTable(eventModel);
        eventTable.setRowHeight(30);
        eventTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane tableScroll = new JScrollPane(eventTable);
        
        eventsPanel.add(toolbar, BorderLayout.NORTH);
        eventsPanel.add(searchPanel, BorderLayout.SOUTH);
        eventsPanel.add(tableScroll, BorderLayout.CENTER);
        
        return eventsPanel;
    }
    
    private JPanel createBookingsPanel() {
        JPanel bookingsPanel = new JPanel(new BorderLayout());
        bookingsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton addBookingBtn = createToolbarButton("Add Booking", new Color(76, 175, 80));
        JButton editBookingBtn = createToolbarButton("Edit Booking", new Color(33, 150, 243));
        JButton deleteBookingBtn = createToolbarButton("Delete Booking", new Color(244, 67, 54));
        JButton refreshBtn = createToolbarButton("Refresh", new Color(158, 158, 158));
        
        addBookingBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addNewBooking();
            }
        });
        
        editBookingBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelectedBooking();
            }
        });
        
        deleteBookingBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedBooking();
            }
        });
        
        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshBookingTable();
            }
        });
        
        toolbar.add(addBookingBtn);
        toolbar.add(editBookingBtn);
        toolbar.add(deleteBookingBtn);
        toolbar.add(refreshBtn);
        
        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.add(new JLabel("Filter by Status:"));
        final JComboBox<String> statusCombo = new JComboBox<String>(new String[]{"All", "Confirmed", "Pending", "Cancelled", "Completed"});
        JButton filterBtn = new JButton("Apply Filter");
        filterBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                filterBookings((String) statusCombo.getSelectedItem());
            }
        });
        filterPanel.add(statusCombo);
        filterPanel.add(Box.createHorizontalStrut(10));
        filterPanel.add(filterBtn);
        
        // Bookings table
        String[] columns = {"Booking ID", "Event", "Booking Date", "Tickets", "Total Amount", "Status", "Payment Method"};
        bookingModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable bookingTable = new JTable(bookingModel);
        bookingTable.setRowHeight(30);
        bookingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane tableScroll = new JScrollPane(bookingTable);
        
        bookingsPanel.add(toolbar, BorderLayout.NORTH);
        bookingsPanel.add(filterPanel, BorderLayout.SOUTH);
        bookingsPanel.add(tableScroll, BorderLayout.CENTER);
        
        return bookingsPanel;
    }
    
    private JPanel createReviewsPanel() {
        JPanel reviewsPanel = new JPanel(new BorderLayout());
        reviewsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton addReviewBtn = createToolbarButton("Add Review", new Color(76, 175, 80));
        JButton editReviewBtn = createToolbarButton("Edit Review", new Color(33, 150, 243));
        JButton deleteReviewBtn = createToolbarButton("Delete Review", new Color(244, 67, 54));
        JButton refreshBtn = createToolbarButton("Refresh", new Color(158, 158, 158));
        
        addReviewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addNewReview();
            }
        });
        
        editReviewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelectedReview();
            }
        });
        
        deleteReviewBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedReview();
            }
        });
        
        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshReviewTable();
            }
        });
        
        toolbar.add(addReviewBtn);
        toolbar.add(editReviewBtn);
        toolbar.add(deleteReviewBtn);
        toolbar.add(refreshBtn);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        final JTextField searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchReviews(searchField.getText());
            }
        });
        searchPanel.add(new JLabel("Search Reviews:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        
        // Reviews table
        String[] columns = {"Review ID", "Event", "Rating", "Comment", "Review Date", "Status"};
        reviewModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable reviewTable = new JTable(reviewModel);
        reviewTable.setRowHeight(30);
        reviewTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane tableScroll = new JScrollPane(reviewTable);
        
        reviewsPanel.add(toolbar, BorderLayout.NORTH);
        reviewsPanel.add(searchPanel, BorderLayout.SOUTH);
        reviewsPanel.add(tableScroll, BorderLayout.CENTER);
        
        return reviewsPanel;
    }
    
    private JPanel createPreferencesPanel() {
        JPanel preferencesPanel = new JPanel(new BorderLayout());
        preferencesPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton addPrefBtn = createToolbarButton("Add Preference", new Color(76, 175, 80));
        JButton editPrefBtn = createToolbarButton("Edit Preference", new Color(33, 150, 243));
        JButton deletePrefBtn = createToolbarButton("Delete Preference", new Color(244, 67, 54));
        JButton refreshBtn = createToolbarButton("Refresh", new Color(158, 158, 158));
        
        addPrefBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addNewPreference();
            }
        });
        
        editPrefBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelectedPreference();
            }
        });
        
        deletePrefBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedPreference();
            }
        });
        
        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshPreferenceTable();
            }
        });
        
        toolbar.add(addPrefBtn);
        toolbar.add(editPrefBtn);
        toolbar.add(deletePrefBtn);
        toolbar.add(refreshBtn);
        
        // Preferences table
        String[] columns = {"ID", "Category", "Preference", "Notification Type", "Status"};
        preferenceModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable preferenceTable = new JTable(preferenceModel);
        preferenceTable.setRowHeight(30);
        preferenceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane tableScroll = new JScrollPane(preferenceTable);
        
        preferencesPanel.add(toolbar, BorderLayout.NORTH);
        preferencesPanel.add(tableScroll, BorderLayout.CENTER);
        
        return preferencesPanel;
    }
    
    private JPanel createProfilePanel() {
        JPanel profilePanel = new JPanel(new BorderLayout());
        profilePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Profile settings
        JPanel profileForm = new JPanel(new GridLayout(0, 2, 15, 15));
        profileForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        profileForm.add(new JLabel("Username:"));
        JTextField usernameField = new JTextField(currentUser.getUsername());
        usernameField.setEditable(false);
        profileForm.add(usernameField);
        
        profileForm.add(new JLabel("Full Name:"));
        final JTextField fullNameField = new JTextField(currentUser.getFullName());
        profileForm.add(fullNameField);
        
        profileForm.add(new JLabel("Email:"));
        final JTextField emailField = new JTextField(currentUser.getEmail());
        profileForm.add(emailField);
        
        profileForm.add(new JLabel("Phone:"));
        final JTextField phoneField = new JTextField(currentUser.getPhone());
        profileForm.add(phoneField);
        
        profileForm.add(new JLabel("Address:"));
        final JTextArea addressArea = new JTextArea(3, 20);
        addressArea.setText(currentUser.getAddress());
        JScrollPane addressScroll = new JScrollPane(addressArea);
        profileForm.add(addressScroll);
        
        profileForm.add(new JLabel("Date of Birth:"));
        final JTextField dobField = new JTextField(currentUser.getDob());
        profileForm.add(dobField);
        
        profileForm.add(new JLabel("Change Password:"));
        final JCheckBox changePasswordCheck = new JCheckBox();
        profileForm.add(changePasswordCheck);
        
        profileForm.add(new JLabel("New Password:"));
        final JPasswordField newPasswordField = new JPasswordField();
        newPasswordField.setEnabled(false);
        profileForm.add(newPasswordField);
        
        profileForm.add(new JLabel("Confirm Password:"));
        final JPasswordField confirmPasswordField = new JPasswordField();
        confirmPasswordField.setEnabled(false);
        profileForm.add(confirmPasswordField);
        
        changePasswordCheck.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean enabled = changePasswordCheck.isSelected();
                newPasswordField.setEnabled(enabled);
                confirmPasswordField.setEnabled(enabled);
            }
        });
        
        // Save button
        JButton saveBtn = new JButton("Save Profile");
        saveBtn.setBackground(new Color(76, 175, 80));
        saveBtn.setForeground(Color.BLACK);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveBtn.setPreferredSize(new Dimension(150, 40));
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveProfile(fullNameField.getText(), emailField.getText(), 
                           phoneField.getText(), addressArea.getText(), 
                           dobField.getText(), new String(newPasswordField.getPassword()),
                           new String(confirmPasswordField.getPassword()));
            }
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(saveBtn);
        
        profilePanel.add(profileForm, BorderLayout.CENTER);
        profilePanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return profilePanel;
    }
    
    // ============== EVENT MANAGEMENT METHODS ==============
    
    private void addNewEvent() {
        final JDialog dialog = new JDialog(this, "Add New Event", true);
        dialog.setSize(500, 550);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Event Name:"));
        final JTextField nameField = new JTextField();
        formPanel.add(nameField);
        
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        final JTextField dateField = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        formPanel.add(dateField);
        
        formPanel.add(new JLabel("Venue:"));
        final JTextField venueField = new JTextField();
        formPanel.add(venueField);
        
        formPanel.add(new JLabel("Capacity:"));
        final JSpinner capacitySpinner = new JSpinner(new SpinnerNumberModel(100, 10, 10000, 10));
        formPanel.add(capacitySpinner);
        
        formPanel.add(new JLabel("Ticket Price ($):"));
        final JSpinner priceSpinner = new JSpinner(new SpinnerNumberModel(50.0, 0.0, 1000.0, 5.0));
        formPanel.add(priceSpinner);
        
        formPanel.add(new JLabel("Event Type:"));
        final JComboBox<String> typeCombo = new JComboBox<String>(new String[]{"Concert", "Conference", "Exhibition", 
            "Sports", "Festival", "Theater", "Workshop", "Party", "Seminar", "Other"});
        formPanel.add(typeCombo);
        
        formPanel.add(new JLabel("Status:"));
        final JComboBox<String> statusCombo = new JComboBox<String>(new String[]{"Planning", "Upcoming", "Active", "Completed"});
        formPanel.add(statusCombo);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn = new JButton("Save Event");
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (nameField.getText().trim().isEmpty() || venueField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Event name and venue are required!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    // Generate new ID
                    int newId = userEvents.isEmpty() ? 1 : userEvents.get(userEvents.size() - 1).id + 1;
                    
                    // Create new event
                    Event newEvent = new Event(
                        newId,
                        nameField.getText().trim(),
                        dateField.getText().trim(),
                        venueField.getText().trim(),
                        ((Integer) capacitySpinner.getValue()).intValue(),
                        ((Double) priceSpinner.getValue()).doubleValue(),
                        (String) typeCombo.getSelectedItem(),
                        (String) statusCombo.getSelectedItem(),
                        true
                    );
                    
                    // Add to data list
                    userEvents.add(newEvent);
                    
                    // Add to table
                    eventModel.addRow(new Object[]{
                        Integer.valueOf(newEvent.id),
                        newEvent.name,
                        newEvent.date,
                        newEvent.venue,
                        Integer.valueOf(newEvent.capacity),
                        "$" + String.format("%.2f", newEvent.price),
                        newEvent.type,
                        newEvent.status
                    });
                    
                    JOptionPane.showMessageDialog(dialog, "Event added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Error adding event: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void editSelectedEvent() {
        // Get the table from the events panel
        JPanel eventsPanel = (JPanel) tabbedPane.getComponentAt(1);
        JScrollPane scrollPane = null;
        
        // Find the JScrollPane in the events panel
        for (Component comp : eventsPanel.getComponents()) {
            if (comp instanceof JScrollPane) {
                scrollPane = (JScrollPane) comp;
                break;
            }
        }
        
        if (scrollPane == null) {
            JOptionPane.showMessageDialog(this, "Could not find events table!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTable eventTable = (JTable) scrollPane.getViewport().getView();
        int selectedRow = eventTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an event to edit!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int eventId = ((Integer) eventModel.getValueAt(selectedRow, 0)).intValue();
        Event eventToEdit = null;
        
        // Find the event in the list
        for (int i = 0; i < userEvents.size(); i++) {
            Event event = userEvents.get(i);
            if (event.id == eventId) {
                eventToEdit = event;
                break;
            }
        }
        
        if (eventToEdit == null) {
            JOptionPane.showMessageDialog(this, "Event not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        final JDialog dialog = new JDialog(this, "Edit Event", true);
        dialog.setSize(500, 550);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Event Name:"));
        final JTextField nameField = new JTextField(eventToEdit.name);
        formPanel.add(nameField);
        
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        final JTextField dateField = new JTextField(eventToEdit.date);
        formPanel.add(dateField);
        
        formPanel.add(new JLabel("Venue:"));
        final JTextField venueField = new JTextField(eventToEdit.venue);
        formPanel.add(venueField);
        
        formPanel.add(new JLabel("Capacity:"));
        final JSpinner capacitySpinner = new JSpinner(new SpinnerNumberModel(eventToEdit.capacity, 10, 10000, 10));
        formPanel.add(capacitySpinner);
        
        formPanel.add(new JLabel("Ticket Price ($):"));
        final JSpinner priceSpinner = new JSpinner(new SpinnerNumberModel(eventToEdit.price, 0.0, 1000.0, 5.0));
        formPanel.add(priceSpinner);
        
        formPanel.add(new JLabel("Event Type:"));
        final JComboBox<String> typeCombo = new JComboBox<String>(new String[]{"Concert", "Conference", "Exhibition", 
            "Sports", "Festival", "Theater", "Workshop", "Party", "Seminar", "Other"});
        typeCombo.setSelectedItem(eventToEdit.type);
        formPanel.add(typeCombo);
        
        formPanel.add(new JLabel("Status:"));
        final JComboBox<String> statusCombo = new JComboBox<String>(new String[]{"Planning", "Upcoming", "Active", "Completed"});
        statusCombo.setSelectedItem(eventToEdit.status);
        formPanel.add(statusCombo);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn = new JButton("Save Changes");
        
        final int finalSelectedRow = selectedRow;
        final Event finalEventToEdit = eventToEdit;
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (nameField.getText().trim().isEmpty() || venueField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Event name and venue are required!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    // Update the event object
                    finalEventToEdit.name = nameField.getText().trim();
                    finalEventToEdit.date = dateField.getText().trim();
                    finalEventToEdit.venue = venueField.getText().trim();
                    finalEventToEdit.capacity = ((Integer) capacitySpinner.getValue()).intValue();
                    finalEventToEdit.price = ((Double) priceSpinner.getValue()).doubleValue();
                    finalEventToEdit.type = (String) typeCombo.getSelectedItem();
                    finalEventToEdit.status = (String) statusCombo.getSelectedItem();
                    
                    // Update the table with proper error handling
                    try {
                        eventModel.setValueAt(finalEventToEdit.name, finalSelectedRow, 1);
                        eventModel.setValueAt(finalEventToEdit.date, finalSelectedRow, 2);
                        eventModel.setValueAt(finalEventToEdit.venue, finalSelectedRow, 3);
                        eventModel.setValueAt(Integer.valueOf(finalEventToEdit.capacity), finalSelectedRow, 4);
                        eventModel.setValueAt("$" + String.format("%.2f", finalEventToEdit.price), finalSelectedRow, 5);
                        eventModel.setValueAt(finalEventToEdit.type, finalSelectedRow, 6);
                        eventModel.setValueAt(finalEventToEdit.status, finalSelectedRow, 7);
                        
                        JOptionPane.showMessageDialog(dialog, "Event updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        dialog.dispose();
                    } catch (ArrayIndexOutOfBoundsException ex) {
                        JOptionPane.showMessageDialog(dialog, 
                            "Table column error. Please check table structure.", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Error updating event: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void deleteSelectedEvent() {
        // Get the table from the events panel
        JPanel eventsPanel = (JPanel) tabbedPane.getComponentAt(1);
        JScrollPane scrollPane = null;
        
        // Find the JScrollPane in the events panel
        for (Component comp : eventsPanel.getComponents()) {
            if (comp instanceof JScrollPane) {
                scrollPane = (JScrollPane) comp;
                break;
            }
        }
        
        if (scrollPane == null) {
            JOptionPane.showMessageDialog(this, "Could not find events table!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTable eventTable = (JTable) scrollPane.getViewport().getView();
        int selectedRow = eventTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an event to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int eventId = ((Integer) eventModel.getValueAt(selectedRow, 0)).intValue();
        String eventName = (String) eventModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete event:\n" + eventName + "?\n\nThis action cannot be undone.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Remove from data list
            for (int i = 0; i < userEvents.size(); i++) {
                if (userEvents.get(i).id == eventId) {
                    userEvents.remove(i);
                    break;
                }
            }
            
            // Remove from table
            eventModel.removeRow(selectedRow);
            
            JOptionPane.showMessageDialog(this, "Event deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void refreshEventTable() {
        eventModel.setRowCount(0);
        
        // Re-add all events
        for (int i = 0; i < userEvents.size(); i++) {
            Event event = userEvents.get(i);
            eventModel.addRow(new Object[]{
                Integer.valueOf(event.id),
                event.name,
                event.date,
                event.venue,
                Integer.valueOf(event.capacity),
                "$" + String.format("%.2f", event.price),
                event.type,
                event.status
            });
        }
        
        JOptionPane.showMessageDialog(this, "Events table refreshed!", "Refresh", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void searchEvents(String query) {
        if (query.trim().isEmpty()) {
            refreshEventTable();
            return;
        }
        
        eventModel.setRowCount(0);
        
        // Search in events
        for (int i = 0; i < userEvents.size(); i++) {
            Event event = userEvents.get(i);
            if (event.name.toLowerCase().contains(query.toLowerCase()) ||
                event.venue.toLowerCase().contains(query.toLowerCase()) ||
                event.type.toLowerCase().contains(query.toLowerCase()) ||
                event.status.toLowerCase().contains(query.toLowerCase())) {
                
                eventModel.addRow(new Object[]{
                    Integer.valueOf(event.id),
                    event.name,
                    event.date,
                    event.venue,
                    Integer.valueOf(event.capacity),
                    "$" + String.format("%.2f", event.price),
                    event.type,
                    event.status
                });
            }
        }
    }
    
    // ============== BOOKING MANAGEMENT METHODS ==============
    
    private void addNewBooking() {
        final JDialog dialog = new JDialog(this, "Add New Booking", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Event Name:"));
        final JComboBox<String> eventCombo = new JComboBox<String>();
        // Add user's events to combo box
        for (int i = 0; i < userEvents.size(); i++) {
            eventCombo.addItem(userEvents.get(i).name);
        }
        // Add some default events if user has none
        if (userEvents.isEmpty()) {
            eventCombo.addItem("Music Concert");
            eventCombo.addItem("Tech Conference");
            eventCombo.addItem("Art Exhibition");
        }
        formPanel.add(eventCombo);
        
        formPanel.add(new JLabel("Booking Date (YYYY-MM-DD):"));
        final JTextField dateField = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        formPanel.add(dateField);
        
        formPanel.add(new JLabel("Number of Tickets:"));
        final JSpinner ticketsSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        formPanel.add(ticketsSpinner);
        
        formPanel.add(new JLabel("Price per Ticket ($):"));
        final JSpinner priceSpinner = new JSpinner(new SpinnerNumberModel(50.0, 0.0, 1000.0, 5.0));
        formPanel.add(priceSpinner);
        
        formPanel.add(new JLabel("Total Amount ($):"));
        final JLabel totalLabel = new JLabel("$50.00");
        formPanel.add(totalLabel);
        
        // Calculate total when tickets or price changes
        ticketsSpinner.addChangeListener(new javax.swing.event.ChangeListener() {
            @Override
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                int tickets = ((Integer) ticketsSpinner.getValue()).intValue();
                double price = ((Double) priceSpinner.getValue()).doubleValue();
                totalLabel.setText("$" + String.format("%.2f", tickets * price));
            }
        });
        
        priceSpinner.addChangeListener(new javax.swing.event.ChangeListener() {
            @Override
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                int tickets = ((Integer) ticketsSpinner.getValue()).intValue();
                double price = ((Double) priceSpinner.getValue()).doubleValue();
                totalLabel.setText("$" + String.format("%.2f", tickets * price));
            }
        });
        
        formPanel.add(new JLabel("Payment Method:"));
        final JComboBox<String> paymentCombo = new JComboBox<String>(new String[]{"Credit Card", "Debit Card", "PayPal", "Bank Transfer", "Cash"});
        formPanel.add(paymentCombo);
        
        formPanel.add(new JLabel("Status:"));
        final JComboBox<String> statusCombo = new JComboBox<String>(new String[]{"Pending", "Confirmed", "Cancelled", "Completed"});
        formPanel.add(statusCombo);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn = new JButton("Save Booking");
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Generate booking ID
                    String bookingId = "BKG" + String.format("%04d", userBookings.size() + 1);
                    
                    // Calculate total
                    int tickets = ((Integer) ticketsSpinner.getValue()).intValue();
                    double price = ((Double) priceSpinner.getValue()).doubleValue();
                    double total = tickets * price;
                    
                    // Create new booking
                    Booking newBooking = new Booking(
                        bookingId,
                        (String) eventCombo.getSelectedItem(),
                        dateField.getText().trim(),
                        tickets,
                        total,
                        (String) statusCombo.getSelectedItem(),
                        (String) paymentCombo.getSelectedItem()
                    );
                    
                    // Add to data list
                    userBookings.add(newBooking);
                    
                    // Add to table
                    bookingModel.addRow(new Object[]{
                        newBooking.bookingId,
                        newBooking.eventName,
                        newBooking.bookingDate,
                        Integer.valueOf(newBooking.tickets),
                        "$" + String.format("%.2f", newBooking.totalAmount),
                        newBooking.status,
                        newBooking.paymentMethod
                    });
                    
                    JOptionPane.showMessageDialog(dialog, "Booking added successfully!\nBooking ID: " + bookingId, 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Error adding booking: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void editSelectedBooking() {
        // Get the table from the bookings panel
        JPanel bookingsPanel = (JPanel) tabbedPane.getComponentAt(2);
        JScrollPane scrollPane = null;
        
        // Find the JScrollPane in the bookings panel
        for (Component comp : bookingsPanel.getComponents()) {
            if (comp instanceof JScrollPane) {
                scrollPane = (JScrollPane) comp;
                break;
            }
        }
        
        if (scrollPane == null) {
            JOptionPane.showMessageDialog(this, "Could not find bookings table!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTable bookingTable = (JTable) scrollPane.getViewport().getView();
        int selectedRow = bookingTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to edit!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String bookingId = (String) bookingModel.getValueAt(selectedRow, 0);
        Booking bookingToEdit = null;
        
        // Find the booking in the list
        for (int i = 0; i < userBookings.size(); i++) {
            Booking booking = userBookings.get(i);
            if (booking.bookingId.equals(bookingId)) {
                bookingToEdit = booking;
                break;
            }
        }
        
        if (bookingToEdit == null) {
            JOptionPane.showMessageDialog(this, "Booking not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        final JDialog dialog = new JDialog(this, "Edit Booking", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Event Name:"));
        final JTextField eventField = new JTextField(bookingToEdit.eventName);
        eventField.setEditable(false);
        formPanel.add(eventField);
        
        formPanel.add(new JLabel("Booking Date (YYYY-MM-DD):"));
        final JTextField dateField = new JTextField(bookingToEdit.bookingDate);
        formPanel.add(dateField);
        
        formPanel.add(new JLabel("Number of Tickets:"));
        final JSpinner ticketsSpinner = new JSpinner(new SpinnerNumberModel(bookingToEdit.tickets, 1, 20, 1));
        formPanel.add(ticketsSpinner);
        
        formPanel.add(new JLabel("Total Amount ($):"));
        final JSpinner amountSpinner = new JSpinner(new SpinnerNumberModel(bookingToEdit.totalAmount, 0.0, 10000.0, 10.0));
        formPanel.add(amountSpinner);
        
        formPanel.add(new JLabel("Payment Method:"));
        final JComboBox<String> paymentCombo = new JComboBox<String>(new String[]{"Credit Card", "Debit Card", "PayPal", "Bank Transfer", "Cash"});
        paymentCombo.setSelectedItem(bookingToEdit.paymentMethod);
        formPanel.add(paymentCombo);
        
        formPanel.add(new JLabel("Status:"));
        final JComboBox<String> statusCombo = new JComboBox<String>(new String[]{"Pending", "Confirmed", "Cancelled", "Completed"});
        statusCombo.setSelectedItem(bookingToEdit.status);
        formPanel.add(statusCombo);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn = new JButton("Save Changes");
        
        final int finalSelectedRow = selectedRow;
        final Booking finalBookingToEdit = bookingToEdit;
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Update the booking object
                    finalBookingToEdit.bookingDate = dateField.getText().trim();
                    finalBookingToEdit.tickets = ((Integer) ticketsSpinner.getValue()).intValue();
                    finalBookingToEdit.totalAmount = ((Double) amountSpinner.getValue()).doubleValue();
                    finalBookingToEdit.paymentMethod = (String) paymentCombo.getSelectedItem();
                    finalBookingToEdit.status = (String) statusCombo.getSelectedItem();
                    
                    // Update the table with proper column indices
                    try {
                        bookingModel.setValueAt(finalBookingToEdit.bookingDate, finalSelectedRow, 2);
                        bookingModel.setValueAt(Integer.valueOf(finalBookingToEdit.tickets), finalSelectedRow, 3);
                        bookingModel.setValueAt("$" + String.format("%.2f", finalBookingToEdit.totalAmount), finalSelectedRow, 4);
                        bookingModel.setValueAt(finalBookingToEdit.status, finalSelectedRow, 5);
                        bookingModel.setValueAt(finalBookingToEdit.paymentMethod, finalSelectedRow, 6);
                        
                        JOptionPane.showMessageDialog(dialog, "Booking updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        dialog.dispose();
                    } catch (ArrayIndexOutOfBoundsException ex) {
                        JOptionPane.showMessageDialog(dialog, 
                            "Table column error. Please check table structure.", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Error updating booking: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void deleteSelectedBooking() {
        // Get the table from the bookings panel
        JPanel bookingsPanel = (JPanel) tabbedPane.getComponentAt(2);
        JScrollPane scrollPane = null;
        
        // Find the JScrollPane in the bookings panel
        for (Component comp : bookingsPanel.getComponents()) {
            if (comp instanceof JScrollPane) {
                scrollPane = (JScrollPane) comp;
                break;
            }
        }
        
        if (scrollPane == null) {
            JOptionPane.showMessageDialog(this, "Could not find bookings table!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTable bookingTable = (JTable) scrollPane.getViewport().getView();
        int selectedRow = bookingTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String bookingId = (String) bookingModel.getValueAt(selectedRow, 0);
        String eventName = (String) bookingModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete booking:\n" + bookingId + " for " + eventName + "?\n\nThis action cannot be undone.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Remove from data list
            for (int i = 0; i < userBookings.size(); i++) {
                if (userBookings.get(i).bookingId.equals(bookingId)) {
                    userBookings.remove(i);
                    break;
                }
            }
            
            // Remove from table
            bookingModel.removeRow(selectedRow);
            
            JOptionPane.showMessageDialog(this, "Booking deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void refreshBookingTable() {
        bookingModel.setRowCount(0);
        
        // Re-add all bookings
        for (int i = 0; i < userBookings.size(); i++) {
            Booking booking = userBookings.get(i);
            bookingModel.addRow(new Object[]{
                booking.bookingId,
                booking.eventName,
                booking.bookingDate,
                Integer.valueOf(booking.tickets),
                "$" + String.format("%.2f", booking.totalAmount),
                booking.status,
                booking.paymentMethod
            });
        }
        
        JOptionPane.showMessageDialog(this, "Bookings table refreshed!", "Refresh", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void filterBookings(String status) {
        bookingModel.setRowCount(0);
        
        if (status.equals("All")) {
            refreshBookingTable();
            return;
        }
        
        // Filter bookings by status
        for (int i = 0; i < userBookings.size(); i++) {
            Booking booking = userBookings.get(i);
            if (booking.status.equalsIgnoreCase(status)) {
                bookingModel.addRow(new Object[]{
                    booking.bookingId,
                    booking.eventName,
                    booking.bookingDate,
                    Integer.valueOf(booking.tickets),
                    "$" + String.format("%.2f", booking.totalAmount),
                    booking.status,
                    booking.paymentMethod
                });
            }
        }
    }
    
    // ============== REVIEW MANAGEMENT METHODS ==============
    
    private void addNewReview() {
        final JDialog dialog = new JDialog(this, "Add New Review", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Event Name:"));
        final JComboBox<String> eventCombo = new JComboBox<String>();
        // Add user's events to combo box
        for (int i = 0; i < userEvents.size(); i++) {
            eventCombo.addItem(userEvents.get(i).name);
        }
        // Add some default events if user has none
        if (userEvents.isEmpty()) {
            eventCombo.addItem("Music Concert");
            eventCombo.addItem("Tech Conference");
            eventCombo.addItem("Art Exhibition");
        }
        formPanel.add(eventCombo);
        
        formPanel.add(new JLabel("Rating (1-5):"));
        final JPanel ratingPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        final ButtonGroup ratingGroup = new ButtonGroup();
        for (int i = 1; i <= 5; i++) {
            JRadioButton radio = new JRadioButton(String.valueOf(i));
            ratingGroup.add(radio);
            ratingPanel.add(radio);
            if (i == 5) radio.setSelected(true);
        }
        formPanel.add(ratingPanel);
        
        formPanel.add(new JLabel("Review Date (YYYY-MM-DD):"));
        final JTextField dateField = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        formPanel.add(dateField);
        
        formPanel.add(new JLabel("Comment:"));
        final JTextArea commentArea = new JTextArea(4, 20);
        JScrollPane commentScroll = new JScrollPane(commentArea);
        formPanel.add(commentScroll);
        
        formPanel.add(new JLabel("Status:"));
        final JComboBox<String> statusCombo = new JComboBox<String>(new String[]{"Published", "Draft", "Pending"});
        formPanel.add(statusCombo);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn = new JButton("Save Review");
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (commentArea.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a review comment!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    // Get selected rating
                    int rating = 5;
                    Component[] components = ratingPanel.getComponents();
                    for (int i = 0; i < components.length; i++) {
                        if (components[i] instanceof JRadioButton) {
                            JRadioButton radio = (JRadioButton) components[i];
                            if (radio.isSelected()) {
                                rating = Integer.parseInt(radio.getText());
                                break;
                            }
                        }
                    }
                    
                    // Generate review ID
                    int reviewId = userReviews.isEmpty() ? 1 : userReviews.get(userReviews.size() - 1).reviewId + 1;
                    
                    // Create new review
                    Review newReview = new Review(
                        reviewId,
                        (String) eventCombo.getSelectedItem(),
                        rating,
                        commentArea.getText().trim(),
                        dateField.getText().trim(),
                        (String) statusCombo.getSelectedItem()
                    );
                    
                    // Add to data list
                    userReviews.add(newReview);
                    
                    // Add to table
                    String shortComment = newReview.comment;
                    if (shortComment.length() > 30) {
                        shortComment = shortComment.substring(0, 30) + "...";
                    }
                    
                    reviewModel.addRow(new Object[]{
                        Integer.valueOf(newReview.reviewId),
                        newReview.eventName,
                        Integer.valueOf(newReview.rating),
                        shortComment,
                        newReview.reviewDate,
                        newReview.status
                    });
                    
                    JOptionPane.showMessageDialog(dialog, "Review added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Error adding review: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void editSelectedReview() {
        // Get the table from the reviews panel
        JPanel reviewsPanel = (JPanel) tabbedPane.getComponentAt(3);
        JScrollPane scrollPane = null;
        
        // Find the JScrollPane in the reviews panel
        for (Component comp : reviewsPanel.getComponents()) {
            if (comp instanceof JScrollPane) {
                scrollPane = (JScrollPane) comp;
                break;
            }
        }
        
        if (scrollPane == null) {
            JOptionPane.showMessageDialog(this, "Could not find reviews table!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTable reviewTable = (JTable) scrollPane.getViewport().getView();
        int selectedRow = reviewTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a review to edit!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int reviewId = ((Integer) reviewModel.getValueAt(selectedRow, 0)).intValue();
        Review reviewToEdit = null;
        
        // Find the review in the list
        for (int i = 0; i < userReviews.size(); i++) {
            Review review = userReviews.get(i);
            if (review.reviewId == reviewId) {
                reviewToEdit = review;
                break;
            }
        }
        
        if (reviewToEdit == null) {
            JOptionPane.showMessageDialog(this, "Review not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        final JDialog dialog = new JDialog(this, "Edit Review", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Event Name:"));
        final JTextField eventField = new JTextField(reviewToEdit.eventName);
        eventField.setEditable(false);
        formPanel.add(eventField);
        
        formPanel.add(new JLabel("Rating (1-5):"));
        final JPanel ratingPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        final ButtonGroup ratingGroup = new ButtonGroup();
        for (int i = 1; i <= 5; i++) {
            JRadioButton radio = new JRadioButton(String.valueOf(i));
            ratingGroup.add(radio);
            ratingPanel.add(radio);
            if (i == reviewToEdit.rating) radio.setSelected(true);
        }
        formPanel.add(ratingPanel);
        
        formPanel.add(new JLabel("Review Date (YYYY-MM-DD):"));
        final JTextField dateField = new JTextField(reviewToEdit.reviewDate);
        formPanel.add(dateField);
        
        formPanel.add(new JLabel("Comment:"));
        final JTextArea commentArea = new JTextArea(4, 20);
        commentArea.setText(reviewToEdit.comment);
        JScrollPane commentScroll = new JScrollPane(commentArea);
        formPanel.add(commentScroll);
        
        formPanel.add(new JLabel("Status:"));
        final JComboBox<String> statusCombo = new JComboBox<String>(new String[]{"Published", "Draft", "Pending"});
        statusCombo.setSelectedItem(reviewToEdit.status);
        formPanel.add(statusCombo);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn = new JButton("Save Changes");
        
        final int finalSelectedRow = selectedRow;
        final Review finalReviewToEdit = reviewToEdit;
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (commentArea.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a review comment!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    // Get selected rating
                    int rating = finalReviewToEdit.rating;
                    Component[] components = ratingPanel.getComponents();
                    for (int i = 0; i < components.length; i++) {
                        if (components[i] instanceof JRadioButton) {
                            JRadioButton radio = (JRadioButton) components[i];
                            if (radio.isSelected()) {
                                rating = Integer.parseInt(radio.getText());
                                break;
                            }
                        }
                    }
                    
                    // Update the review object
                    finalReviewToEdit.rating = rating;
                    finalReviewToEdit.comment = commentArea.getText().trim();
                    finalReviewToEdit.reviewDate = dateField.getText().trim();
                    finalReviewToEdit.status = (String) statusCombo.getSelectedItem();
                    
                    // Update the table
                    String shortComment = finalReviewToEdit.comment;
                    if (shortComment.length() > 30) {
                        shortComment = shortComment.substring(0, 30) + "...";
                    }
                    
                    reviewModel.setValueAt(Integer.valueOf(finalReviewToEdit.rating), finalSelectedRow, 2);
                    reviewModel.setValueAt(shortComment, finalSelectedRow, 3);
                    reviewModel.setValueAt(finalReviewToEdit.reviewDate, finalSelectedRow, 4);
                    reviewModel.setValueAt(finalReviewToEdit.status, finalSelectedRow, 5);
                    
                    JOptionPane.showMessageDialog(dialog, "Review updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Error updating review: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void deleteSelectedReview() {
        // Get the table from the reviews panel
        JPanel reviewsPanel = (JPanel) tabbedPane.getComponentAt(3);
        JScrollPane scrollPane = null;
        
        // Find the JScrollPane in the reviews panel
        for (Component comp : reviewsPanel.getComponents()) {
            if (comp instanceof JScrollPane) {
                scrollPane = (JScrollPane) comp;
                break;
            }
        }
        
        if (scrollPane == null) {
            JOptionPane.showMessageDialog(this, "Could not find reviews table!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTable reviewTable = (JTable) scrollPane.getViewport().getView();
        int selectedRow = reviewTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a review to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int reviewId = ((Integer) reviewModel.getValueAt(selectedRow, 0)).intValue();
        String eventName = (String) reviewModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete your review for:\n" + eventName + "?\n\nThis action cannot be undone.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Remove from data list
            for (int i = 0; i < userReviews.size(); i++) {
                if (userReviews.get(i).reviewId == reviewId) {
                    userReviews.remove(i);
                    break;
                }
            }
            
            // Remove from table
            reviewModel.removeRow(selectedRow);
            
            JOptionPane.showMessageDialog(this, "Review deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void refreshReviewTable() {
        reviewModel.setRowCount(0);
        
        // Re-add all reviews
        for (int i = 0; i < userReviews.size(); i++) {
            Review review = userReviews.get(i);
            String shortComment = review.comment;
            if (shortComment.length() > 30) {
                shortComment = shortComment.substring(0, 30) + "...";
            }
            
            reviewModel.addRow(new Object[]{
                Integer.valueOf(review.reviewId),
                review.eventName,
                Integer.valueOf(review.rating),
                shortComment,
                review.reviewDate,
                review.status
            });
        }
        
        JOptionPane.showMessageDialog(this, "Reviews table refreshed!", "Refresh", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void searchReviews(String query) {
        if (query.trim().isEmpty()) {
            refreshReviewTable();
            return;
        }
        
        reviewModel.setRowCount(0);
        
        // Search in reviews
        for (int i = 0; i < userReviews.size(); i++) {
            Review review = userReviews.get(i);
            if (review.eventName.toLowerCase().contains(query.toLowerCase()) ||
                review.comment.toLowerCase().contains(query.toLowerCase()) ||
                review.status.toLowerCase().contains(query.toLowerCase())) {
                
                String shortComment = review.comment;
                if (shortComment.length() > 30) {
                    shortComment = shortComment.substring(0, 30) + "...";
                }
                
                reviewModel.addRow(new Object[]{
                    Integer.valueOf(review.reviewId),
                    review.eventName,
                    Integer.valueOf(review.rating),
                    shortComment,
                    review.reviewDate,
                    review.status
                });
            }
        }
    }
    
    // ============== PREFERENCE MANAGEMENT METHODS ==============
    
    private void addNewPreference() {
        final JDialog dialog = new JDialog(this, "Add New Preference", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Category:"));
        final JComboBox<String> categoryCombo = new JComboBox<String>(new String[]{"Event Type", "Venue", "Price Range", 
            "Date/Time", "Artist/Performer", "Genre", "Location", "Other"});
        formPanel.add(categoryCombo);
        
        formPanel.add(new JLabel("Preference:"));
        final JTextField prefField = new JTextField();
        formPanel.add(prefField);
        
        formPanel.add(new JLabel("Notification Type:"));
        final JComboBox<String> notifCombo = new JComboBox<String>(new String[]{"Email", "SMS", "Push Notification", "All", "None"});
        formPanel.add(notifCombo);
        
        formPanel.add(new JLabel("Status:"));
        final JCheckBox activeCheck = new JCheckBox("Active");
        activeCheck.setSelected(true);
        formPanel.add(activeCheck);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn = new JButton("Save Preference");
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (prefField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a preference value!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    // Generate preference ID
                    int prefId = userPreferences.isEmpty() ? 1 : userPreferences.get(userPreferences.size() - 1).prefId + 1;
                    
                    // Create new preference
                    Preference newPref = new Preference(
                        prefId,
                        (String) categoryCombo.getSelectedItem(),
                        prefField.getText().trim(),
                        (String) notifCombo.getSelectedItem(),
                        activeCheck.isSelected()
                    );
                    
                    // Add to data list
                    userPreferences.add(newPref);
                    
                    // Add to table
                    preferenceModel.addRow(new Object[]{
                        Integer.valueOf(newPref.prefId),
                        newPref.category,
                        newPref.preference,
                        newPref.notificationType,
                        newPref.isActive ? "Active" : "Inactive"
                    });
                    
                    JOptionPane.showMessageDialog(dialog, "Preference added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Error adding preference: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void editSelectedPreference() {
        // Get the table from the preferences panel
        JPanel prefsPanel = (JPanel) tabbedPane.getComponentAt(4);
        JScrollPane scrollPane = null;
        
        // Find the JScrollPane in the preferences panel
        for (Component comp : prefsPanel.getComponents()) {
            if (comp instanceof JScrollPane) {
                scrollPane = (JScrollPane) comp;
                break;
            }
        }
        
        if (scrollPane == null) {
            JOptionPane.showMessageDialog(this, "Could not find preferences table!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTable prefTable = (JTable) scrollPane.getViewport().getView();
        int selectedRow = prefTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a preference to edit!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int prefId = ((Integer) preferenceModel.getValueAt(selectedRow, 0)).intValue();
        Preference prefToEdit = null;
        
        // Find the preference in the list
        for (int i = 0; i < userPreferences.size(); i++) {
            Preference pref = userPreferences.get(i);
            if (pref.prefId == prefId) {
                prefToEdit = pref;
                break;
            }
        }
        
        if (prefToEdit == null) {
            JOptionPane.showMessageDialog(this, "Preference not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        final JDialog dialog = new JDialog(this, "Edit Preference", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        formPanel.add(new JLabel("Category:"));
        final JComboBox<String> categoryCombo = new JComboBox<String>(new String[]{"Event Type", "Venue", "Price Range", 
            "Date/Time", "Artist/Performer", "Genre", "Location", "Other"});
        categoryCombo.setSelectedItem(prefToEdit.category);
        formPanel.add(categoryCombo);
        
        formPanel.add(new JLabel("Preference:"));
        final JTextField prefField = new JTextField(prefToEdit.preference);
        formPanel.add(prefField);
        
        formPanel.add(new JLabel("Notification Type:"));
        final JComboBox<String> notifCombo = new JComboBox<String>(new String[]{"Email", "SMS", "Push Notification", "All", "None"});
        notifCombo.setSelectedItem(prefToEdit.notificationType);
        formPanel.add(notifCombo);
        
        formPanel.add(new JLabel("Status:"));
        final JCheckBox activeCheck = new JCheckBox("Active");
        activeCheck.setSelected(prefToEdit.isActive);
        formPanel.add(activeCheck);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn = new JButton("Save Changes");
        
        final int finalSelectedRow = selectedRow;
        final Preference finalPrefToEdit = prefToEdit;
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (prefField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a preference value!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    // Update the preference object
                    finalPrefToEdit.category = (String) categoryCombo.getSelectedItem();
                    finalPrefToEdit.preference = prefField.getText().trim();
                    finalPrefToEdit.notificationType = (String) notifCombo.getSelectedItem();
                    finalPrefToEdit.isActive = activeCheck.isSelected();
                    
                    // Update the table
                    preferenceModel.setValueAt(finalPrefToEdit.category, finalSelectedRow, 1);
                    preferenceModel.setValueAt(finalPrefToEdit.preference, finalSelectedRow, 2);
                    preferenceModel.setValueAt(finalPrefToEdit.notificationType, finalSelectedRow, 3);
                    preferenceModel.setValueAt(finalPrefToEdit.isActive ? "Active" : "Inactive", finalSelectedRow, 4);
                    
                    JOptionPane.showMessageDialog(dialog, "Preference updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Error updating preference: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void deleteSelectedPreference() {
        // Get the table from the preferences panel
        JPanel prefsPanel = (JPanel) tabbedPane.getComponentAt(4);
        JScrollPane scrollPane = null;
        
        // Find the JScrollPane in the preferences panel
        for (Component comp : prefsPanel.getComponents()) {
            if (comp instanceof JScrollPane) {
                scrollPane = (JScrollPane) comp;
                break;
            }
        }
        
        if (scrollPane == null) {
            JOptionPane.showMessageDialog(this, "Could not find preferences table!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTable prefTable = (JTable) scrollPane.getViewport().getView();
        int selectedRow = prefTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a preference to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int prefId = ((Integer) preferenceModel.getValueAt(selectedRow, 0)).intValue();
        String prefValue = (String) preferenceModel.getValueAt(selectedRow, 2);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete preference:\n" + prefValue + "?\n\nThis action cannot be undone.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Remove from data list
            for (int i = 0; i < userPreferences.size(); i++) {
                if (userPreferences.get(i).prefId == prefId) {
                    userPreferences.remove(i);
                    break;
                }
            }
            
            // Remove from table
            preferenceModel.removeRow(selectedRow);
            
            JOptionPane.showMessageDialog(this, "Preference deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void refreshPreferenceTable() {
        preferenceModel.setRowCount(0);
        
        // Re-add all preferences
        for (int i = 0; i < userPreferences.size(); i++) {
            Preference pref = userPreferences.get(i);
            preferenceModel.addRow(new Object[]{
                Integer.valueOf(pref.prefId),
                pref.category,
                pref.preference,
                pref.notificationType,
                pref.isActive ? "Active" : "Inactive"
            });
        }
        
        JOptionPane.showMessageDialog(this, "Preferences table refreshed!", "Refresh", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // ============== PROFILE MANAGEMENT ==============
    
    private void saveProfile(String fullName, String email, String phone, String address, 
                           String dob, String newPassword, String confirmPassword) {
        // Validate passwords if changing
        if (!newPassword.isEmpty()) {
            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "New passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (newPassword.length() < 6) {
                JOptionPane.showMessageDialog(this, "Password must be at least 6 characters!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        // Update user object
        currentUser.setFullName(fullName);
        currentUser.setEmail(email);
        currentUser.setPhone(phone);
        currentUser.setAddress(address);
        currentUser.setDob(dob);
        
        JOptionPane.showMessageDialog(this, 
            "Profile updated successfully!\n\n" +
            "Full Name: " + fullName + "\n" +
            "Email: " + email + "\n" +
            "Phone: " + phone + "\n" +
            (!newPassword.isEmpty() ? "Password has been updated." : ""),
            "Profile Saved", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // ============== HELPER METHODS ==============
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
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
    
    private JButton createToolbarButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return button;
    }
    
    private JButton createQuickActionButton(String text, Color color) {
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
            JOptionPane.showMessageDialog(null, "Logged out successfully!\n\nReturning to login screen...");
        }
    }
    
    // Custom cell renderer for star ratings
    class RatingCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (value instanceof Integer) {
                int rating = ((Integer) value).intValue();
                StringBuilder stars = new StringBuilder();
                for (int i = 0; i < 5; i++) {
                    if (i < rating) {
                        stars.append("★");
                    } else {
                        stars.append("☆");
                    }
                }
                setText(stars.toString());
                setHorizontalAlignment(SwingConstants.CENTER);
                setForeground(Color.ORANGE);
            }
            
            return c;
        }
    }
    
    // Main function for testing
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create a sample user for testings
        final User testUser = new User();
        testUser.setUsername1("johndoe");
        testUser.setFullName("John Doe");
        testUser.setEmail("john@example.com");
        testUser.setPhone("123-456-7890");
        testUser.setAddress("123 Main St");
        testUser.setDob("1990-01-01");
        
        // Launch the UserDashboard
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                UserDashboard dashboard = new UserDashboard(testUser);
                dashboard.setVisible(true);
            }
        });
    }
}

// User class
class User {
    private String username;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String dob;
    
    public User() {
        this.username = "";
        this.fullName = "";
        this.email = "";
        this.phone = "";
        this.address = "";
        this.dob = "";
    }
    
    public String getUsername() { return username; }
    public void setUsername1(String i) { this.username = i; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

	public void setLastLogin(Timestamp timestamp) {
		// TODO Auto-generated method stub
		
	}

	public void setCreatedAt(Timestamp timestamp) {
		// TODO Auto-generated method stub
		
	}

	public void setUsername(String string) {
		// TODO Auto-generated method stub
		
	}

	public static List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getPasswordHash() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getCreatedAt() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getLastLogin() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setRole(String string) {
		// TODO Auto-generated method stub
		
	}

	public int getUserID() {
		// TODO Auto-generated method stub
		return 0;
	}

	public void setUserID(int int1) {
		// TODO Auto-generated method stub
		
	}

	public String getRole() {
		// TODO Auto-generated method stub
		return null;
	}
}