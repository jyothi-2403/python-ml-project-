package service;

import model.Vehicle;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class to manage the collection of vehicles and handle rental operations.
 */
public class RentalService {
    private List<Vehicle> vehicles;
    private int nextId;

    public RentalService() {
        this.vehicles = new ArrayList<>();
        this.nextId = 1; // Start IDs from 1
    }

    /**
     * Adds a new vehicle to the system.
     * @param v The vehicle to add
     */
    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    /**
     * Retrieves all vehicles in the system.
     * @return List of all vehicles
     */
    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * Rents a vehicle by marking it as unavailable.
     * @param id The ID of the vehicle to rent
     * @return The rented vehicle
     * @throws Exception If vehicle is not found or already rented
     */
    public Vehicle rentVehicle(int id) throws Exception {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId() == id) {
                if (v.isAvailable()) {
                    v.setAvailable(false);
                    return v;
                } else {
                    throw new Exception("Vehicle with ID " + id + " is already rented.");
                }
            }
        }
        throw new Exception("Vehicle with ID " + id + " not found.");
    }

    /**
     * Returns a vehicle, marking it as available, and calculates the rent.
     * @param id The ID of the vehicle to return
     * @param hours The number of hours the vehicle was rented
     * @return The total bill amount
     * @throws Exception If vehicle is not found or not currently rented
     */
    public double returnVehicle(int id, int hours) throws Exception {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId() == id) {
                if (!v.isAvailable()) {
                    v.setAvailable(true);
                    return v.calculateRent(hours);
                } else {
                    throw new Exception("Vehicle with ID " + id + " is not currently rented.");
                }
            }
        }
        throw new Exception("Vehicle with ID " + id + " not found.");
    }

    /**
     * Generates a unique ID for a new vehicle.
     * @return Unique integer ID
     */
    public int generateId() {
        return nextId++;
    }
}
