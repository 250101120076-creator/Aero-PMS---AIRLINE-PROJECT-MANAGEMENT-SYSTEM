import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Project {
    private int projectId;
    private String name;
    private String manager;
    private double budget;
    private String status;

    public Project(int projectId, String name, String manager, double budget) {
        this.projectId = projectId;
        this.name = name;
        this.manager = manager;
        this.budget = budget;
        this.status = "On Track";
    }

    public int getProjectId() { return projectId; }
    public double getBudget() { return budget; }
    
    @Override
    public String toString() {
        return String.format("%-4d | %-20s | %-15s | Rs. %-10.2f | %-10s", 
                projectId, name, manager, budget, status);
    }
}

class Flight {
    private String flightNo;
    private String origin;
    private String destination;
    private String status;

    public Flight(String flightNo, String origin, String destination) {
        this.flightNo = flightNo;
        this.origin = origin;
        this.destination = destination;
        this.status = "Scheduled";
    }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("%-8s | %-12s to %-12s | Status: %-10s", 
                flightNo, origin, destination, status);
    }
}

class AeroManager {
    private Map<Integer, Project> projects = new HashMap<>();
    private List<Flight> flights = new ArrayList<>();
    private int nextProjectId = 1001;

    public int addProject(String name, String manager, double budget) {
        Project p = new Project(nextProjectId, name, manager, budget);
        projects.put(nextProjectId, p);
        return nextProjectId++;
    }

    public void addFlight(String flightNo, String origin, String destination) {
        flights.add(new Flight(flightNo, origin, destination));
    }

    public void viewAllProjects() {
        if (projects.isEmpty()) {
            System.out.println("  [INFO] No projects found.");
            return;
        }
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("%-4s | %-20s | %-15s | %-14s | %-10s\n", "ID", "Project Name", "Manager", "Budget", "Status");
        System.out.println("-------------------------------------------------------------------------");
        projects.values().stream()
                .sorted((p1, p2) -> Integer.compare(p1.getProjectId(), p2.getProjectId()))
                .forEach(p -> System.out.println(p));
        System.out.println("-------------------------------------------------------------------------");
    }

    public void viewAllFlights() {
        if (flights.isEmpty()) {
            System.out.println("  [INFO] No flights found.");
            return;
        }
        System.out.println("-------------------------------------------------------");
        for (Flight f : flights) {
            System.out.println(f);
        }
        System.out.println("-------------------------------------------------------");
    }

    public void financeSummary() {
        double totalBudget = projects.values().stream()
                .mapToDouble(Project::getBudget)
                .sum();
        System.out.println("\n--- FINANCIAL SUMMARY ---");
        System.out.println("Total Active Projects : " + projects.size());
        System.out.println("Total Allocated Budget: Rs. " + totalBudget);
        System.out.println("-------------------------");
    }
}

public class TerminalAeroPMS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AeroManager manager = new AeroManager();
        int choice = -1;

        // Pre-load some demo data
        manager.addProject("Fleet Induction", "Capt. Sharma", 5000000);
        manager.addFlight("SW-101", "Delhi", "Mumbai");
        manager.addFlight("SW-202", "Bangalore", "Chennai");

        do {
            System.out.println("\n=============================================");
            System.out.println("  AeroPMS - Terminal Management System       ");
            System.out.println("=============================================");
            System.out.println(" 1. Add New Project");
            System.out.println(" 2. Add New Flight");
            System.out.println(" 3. View All Projects");
            System.out.println(" 4. View All Flights");
            System.out.println(" 5. Financial Summary");
            System.out.println(" 0. Exit System");
            System.out.println("=============================================");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Project Name: ");
                    String pName = sc.nextLine();
                    System.out.print("Enter Manager Name: ");
                    String pManager = sc.nextLine();
                    System.out.print("Enter Budget (Rs): ");
                    double budget = Double.parseDouble(sc.nextLine());
                    int id = manager.addProject(pName, pManager, budget);
                    System.out.println("  [SUCCESS] Project Added with ID: " + id);
                    break;
                case 2:
                    System.out.print("Enter Flight No (e.g. SW-101): ");
                    String fNo = sc.nextLine();
                    System.out.print("Enter Origin: ");
                    String origin = sc.nextLine();
                    System.out.print("Enter Destination: ");
                    String dest = sc.nextLine();
                    manager.addFlight(fNo, origin, dest);
                    System.out.println("  [SUCCESS] Flight " + fNo + " Added.");
                    break;
                case 3:
                    manager.viewAllProjects();
                    break;
                case 4:
                    manager.viewAllFlights();
                    break;
                case 5:
                    manager.financeSummary();
                    break;
                case 0:
                    System.out.println("  [EXIT] Shutting down AeroPMS Terminal. Goodbye!");
                    break;
                default:
                    System.out.println("  [ERROR] Invalid choice. Select between 0-5.");
            }
        } while (choice != 0);

        sc.close();
    }
}
