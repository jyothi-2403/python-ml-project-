package ui;

import model.Bike;
import model.Car;
import model.Vehicle;
import service.RentalService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Main GUI for the Vehicle Rental System.
 */
public class MainGUI extends JFrame {
    private RentalService service;
    private DefaultTableModel tableModel;
    private JTable table;
    private boolean isAdmin;

    public MainGUI(boolean isAdmin) {
        this.isAdmin = isAdmin;
        service = new RentalService();

        String role = isAdmin ? "Admin" : "User";
        setTitle("Vehicle Rental System - Logged in as: " + role);
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Create the top title panel
        JLabel titleLabel = new JLabel("Vehicle Rental Management (" + role + " Dashboard)", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Setup the center table to display vehicles
        String[] columns = {"ID", "Type", "Brand", "Rent/hr ($)", "Status", "Extra Info"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Create the bottom buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnShowVehicles = new JButton("Refresh List");
        JButton btnRentVehicle = new JButton("Rent Vehicle");
        JButton btnReturnVehicle = new JButton("Return Vehicle");

        if (isAdmin) {
            JButton btnAddCar = new JButton("Add Car");
            JButton btnAddBike = new JButton("Add Bike");
            buttonPanel.add(btnAddCar);
            buttonPanel.add(btnAddBike);
            btnAddCar.addActionListener(e -> addCar());
            btnAddBike.addActionListener(e -> addBike());
        }

        buttonPanel.add(btnShowVehicles);
        buttonPanel.add(btnRentVehicle);
        buttonPanel.add(btnReturnVehicle);

        // Logout Button
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(255, 100, 100));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.addActionListener(e -> {
            new LoginGUI().setVisible(true);
            this.dispose();
        });
        buttonPanel.add(btnLogout);

        add(buttonPanel, BorderLayout.SOUTH);

        // Action Listeners for general buttons
        btnShowVehicles.addActionListener(e -> refreshTable());
        btnRentVehicle.addActionListener(e -> rentVehicle());
        btnReturnVehicle.addActionListener(e -> returnVehicle());

        setLocationRelativeTo(null); // Center on screen
    }

    private void addCar() {
        try {
            String brand = JOptionPane.showInputDialog(this, "Enter Car Brand:");
            if (brand == null || brand.trim().isEmpty()) return;

            String rentStr = JOptionPane.showInputDialog(this, "Enter Rent Per Hour ($):");
            if (rentStr == null) return;
            double rent = Double.parseDouble(rentStr);

            String doorsStr = JOptionPane.showInputDialog(this, "Enter Number of Doors:");
            if (doorsStr == null) return;
            int doors = Integer.parseInt(doorsStr);

            int id = service.generateId();
            Car car = new Car(id, brand, rent, doors);
            service.addVehicle(car);
            
            JOptionPane.showMessageDialog(this, "Car added successfully!\nVehicle ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number format. Please enter numerical values where expected.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addBike() {
        try {
            String brand = JOptionPane.showInputDialog(this, "Enter Bike Brand:");
            if (brand == null || brand.trim().isEmpty()) return;

            String rentStr = JOptionPane.showInputDialog(this, "Enter Rent Per Hour ($):");
            if (rentStr == null) return;
            double rent = Double.parseDouble(rentStr);

            String ccStr = JOptionPane.showInputDialog(this, "Enter Engine Capacity (cc):");
            if (ccStr == null) return;
            int cc = Integer.parseInt(ccStr);

            int id = service.generateId();
            Bike bike = new Bike(id, brand, rent, cc);
            service.addVehicle(bike);
            
            JOptionPane.showMessageDialog(this, "Bike added successfully!\nVehicle ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number format. Please enter numerical values where expected.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0); // Clear existing rows
        List<Vehicle> vehicles = service.getVehicles();
        
        for (Vehicle v : vehicles) {
            String type = v instanceof Car ? "Car" : "Bike";
            String status = v.isAvailable() ? "Available" : "Rented";
            String extraInfo = "";
            
            if (v instanceof Car) {
                extraInfo = ((Car) v).getNumberOfDoors() + " Doors";
            } else if (v instanceof Bike) {
                extraInfo = ((Bike) v).getEngineCapacity() + " cc";
            }

            Object[] row = {
                v.getVehicleId(),
                type,
                v.getBrand(),
                v.getRentPerHour(),
                status,
                extraInfo
            };
            tableModel.addRow(row);
        }
    }

    private void rentVehicle() {
        try {
            String idStr = JOptionPane.showInputDialog(this, "Enter Vehicle ID to Rent:");
            if (idStr == null || idStr.trim().isEmpty()) return;
            int id = Integer.parseInt(idStr);

            Vehicle rentedVehicle = service.rentVehicle(id);
            JOptionPane.showMessageDialog(this, "Successfully rented: " + rentedVehicle.getBrand(), "Rented", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format. Please enter a valid integer ID.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Rental Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void returnVehicle() {
        try {
            String idStr = JOptionPane.showInputDialog(this, "Enter Vehicle ID to Return:");
            if (idStr == null || idStr.trim().isEmpty()) return;
            int id = Integer.parseInt(idStr);

            String hoursStr = JOptionPane.showInputDialog(this, "Enter Number of Hours Rented:");
            if (hoursStr == null || hoursStr.trim().isEmpty()) return;
            int hours = Integer.parseInt(hoursStr);

            double bill = service.returnVehicle(id, hours);
            JOptionPane.showMessageDialog(this, "Vehicle returned successfully.\nTotal Bill: $" + String.format("%.2f", bill), "Return Successful", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input format. Please enter numerical values.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Return Error", JOptionPane.WARNING_MESSAGE);
        }
    }
}
