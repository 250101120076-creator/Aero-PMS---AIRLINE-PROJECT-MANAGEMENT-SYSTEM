import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Data Classes for OOP Principles
class ProjectData {
    int projectId;
    String name;
    String manager;
    double budget;
    String status = "On Track";
    
    public ProjectData(int id, String n, String m, double b) {
        projectId = id; name = n; manager = m; budget = b;
    }
}

class FlightData {
    String flightNo;
    String origin;
    String destination;
    String status = "Scheduled";
    
    public FlightData(String f, String o, String d) {
        flightNo = f; origin = o; destination = d;
    }
}

public class GuiAeroPMS extends JFrame {
    // Data Storage (Collections)
    private Map<Integer, ProjectData> projects = new HashMap<>();
    private List<FlightData> flights = new ArrayList<>();
    private int nextProjectId = 1001;
    
    // GUI Components
    private JTextArea displayArea;

    public GuiAeroPMS() {
        super("AeroPMS - Java GUI Dashboard (AWT/Swing)");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Preload Data for demonstration
        projects.put(nextProjectId, new ProjectData(nextProjectId++, "Fleet Induction", "Capt. Sharma", 5000000));
        projects.put(nextProjectId, new ProjectData(nextProjectId++, "Runway Expansion", "Mr. Gupta", 12000000));
        flights.add(new FlightData("SW-101", "Delhi", "Mumbai"));
        flights.add(new FlightData("SW-202", "Bangalore", "Chennai"));

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(26, 55, 108));
        JLabel headerLabel = new JLabel("AeroPMS Airline Management System");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Display Area (Center)
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.BOLD, 15));
        displayArea.setBackground(new Color(33, 37, 43));
        displayArea.setForeground(new Color(152, 195, 121)); // Green text like terminal
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Buttons Panel (Bottom)
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanel.setBackground(new Color(40, 44, 52));

        JButton btnAddProj = createButton("Add Project", new Color(97, 175, 239));
        JButton btnAddFlight = createButton("Add Flight", new Color(198, 120, 221));
        JButton btnViewProj = createButton("View Projects", new Color(229, 192, 123));
        JButton btnViewFlights = createButton("View Flights", new Color(209, 154, 102));
        JButton btnFinance = createButton("Finance Summary", new Color(224, 108, 117));

        btnPanel.add(btnAddProj);
        btnPanel.add(btnAddFlight);
        btnPanel.add(btnViewProj);
        btnPanel.add(btnViewFlights);
        btnPanel.add(btnFinance);
        add(btnPanel, BorderLayout.SOUTH);

        // Button Actions
        btnAddProj.addActionListener(e -> addProject());
        btnAddFlight.addActionListener(e -> addFlight());
        btnViewProj.addActionListener(e -> viewProjects());
        btnViewFlights.addActionListener(e -> viewFlights());
        btnFinance.addActionListener(e -> viewFinance());

        // Welcome Text
        displayArea.setText("\n\n" +
                "    Welcome to the AeroPMS GUI Application.\n" +
                "    Developed using Java AWT and Swing Components.\n\n" +
                "    Click the buttons below to manage the system.");
        
        setLocationRelativeTo(null); // Center on screen
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        return btn;
    }

    // --- Action Methods ---

    private void addProject() {
        try {
            String name = JOptionPane.showInputDialog(this, "Enter Project Name:", "Add Project", JOptionPane.QUESTION_MESSAGE);
            if(name == null || name.trim().isEmpty()) return;
            
            String manager = JOptionPane.showInputDialog(this, "Enter Manager Name:", "Add Project", JOptionPane.QUESTION_MESSAGE);
            if(manager == null) return;
            
            String budgetStr = JOptionPane.showInputDialog(this, "Enter Budget (Rs):", "Add Project", JOptionPane.QUESTION_MESSAGE);
            if(budgetStr == null) return;
            
            double budget = Double.parseDouble(budgetStr);
            projects.put(nextProjectId, new ProjectData(nextProjectId++, name, manager, budget));
            
            displayArea.setText("\n  [SUCCESS] Project Added!\n\n  ID: " + (nextProjectId-1) + "\n  Name: " + name + "\n  Manager: " + manager);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Budget! Please enter numbers only.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addFlight() {
        try {
            String fNo = JOptionPane.showInputDialog(this, "Enter Flight No (e.g. SW-101):", "Add Flight", JOptionPane.QUESTION_MESSAGE);
            if(fNo == null || fNo.trim().isEmpty()) return;
            
            String origin = JOptionPane.showInputDialog(this, "Enter Origin:", "Add Flight", JOptionPane.QUESTION_MESSAGE);
            if(origin == null) return;
            
            String dest = JOptionPane.showInputDialog(this, "Enter Destination:", "Add Flight", JOptionPane.QUESTION_MESSAGE);
            if(dest == null) return;
            
            flights.add(new FlightData(fNo, origin, dest));
            displayArea.setText("\n  [SUCCESS] Flight " + fNo + " Added!\n\n  Route: " + origin + " -> " + dest);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewProjects() {
        StringBuilder sb = new StringBuilder("\n  --- ACTIVE PROJECTS ---\n\n");
        sb.append(String.format("  %-5s | %-22s | %-15s | %-12s | %-10s\n", "ID", "Project Name", "Manager", "Budget (Rs)", "Status"));
        sb.append("  ----------------------------------------------------------------------------------\n");
        for (ProjectData p : projects.values()) {
            sb.append(String.format("  %-5d | %-22s | %-15s | %-12.0f | %-10s\n", 
                    p.projectId, p.name, p.manager, p.budget, p.status));
        }
        displayArea.setText(sb.toString());
    }

    private void viewFlights() {
        StringBuilder sb = new StringBuilder("\n  --- FLIGHT SCHEDULES ---\n\n");
        sb.append(String.format("  %-10s | %-15s | %-15s | %-10s\n", "Flight No", "Origin", "Destination", "Status"));
        sb.append("  -------------------------------------------------------------------\n");
        for (FlightData f : flights) {
            sb.append(String.format("  %-10s | %-15s | %-15s | %-10s\n", 
                    f.flightNo, f.origin, f.destination, f.status));
        }
        displayArea.setText(sb.toString());
    }

    private void viewFinance() {
        double total = projects.values().stream().mapToDouble(p -> p.budget).sum();
        displayArea.setText("\n  --- FINANCIAL SUMMARY ---\n\n" +
                            "  Total Active Projects : " + projects.size() + "\n" +
                            "  Total Allocated Budget: Rs. " + String.format("%,.2f", total) + "\n\n" +
                            "  System Status         : HEALTHY\n" +
                            "  Server Connection     : ONLINE");
    }

    public static void main(String[] args) {
        // Set Look and Feel to match OS
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new GuiAeroPMS().setVisible(true);
        });
    }
}
