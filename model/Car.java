package model;

/**
 * Car class extending Vehicle with an additional attribute for doors.
 */
public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(int vehicleId, String brand, double rentPerHour, int numberOfDoors) {
        super(vehicleId, brand, rentPerHour);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public double calculateRent(int hours) {
        // Rent for a car is simply rentPerHour * hours
        return getRentPerHour() * hours;
    }

    @Override
    public String displayDetails() {
        return super.displayDetails() + ", Type: Car, Doors: " + numberOfDoors;
    }
}
