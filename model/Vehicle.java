package model;

/**
 * Abstract class representing a generic vehicle in the rental system.
 */
public abstract class Vehicle {
    private int vehicleId;
    private String brand;
    private double rentPerHour;
    private boolean isAvailable;

    public Vehicle(int vehicleId, String brand, double rentPerHour) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.rentPerHour = rentPerHour;
        this.isAvailable = true; // By default, a new vehicle is available
    }

    // Getters and Setters
    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public double getRentPerHour() {
        return rentPerHour;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Abstract method to calculate rent based on the number of hours rented.
     * Must be implemented by subclasses.
     * @param hours Number of hours the vehicle is rented for
     * @return Total rent amount
     */
    public abstract double calculateRent(int hours);

    /**
     * Displays basic details of the vehicle.
     * @return A formatted string containing vehicle details
     */
    public String displayDetails() {
        return "ID: " + vehicleId + ", Brand: " + brand + ", Rent/hr: $" + rentPerHour + ", Available: " + (isAvailable ? "Yes" : "No");
    }
}
