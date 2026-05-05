package model;

/**
 * Bike class extending Vehicle with an additional attribute for engine capacity.
 */
public class Bike extends Vehicle {
    private int engineCapacity;

    public Bike(int vehicleId, String brand, double rentPerHour, int engineCapacity) {
        super(vehicleId, brand, rentPerHour);
        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    @Override
    public double calculateRent(int hours) {
        // Rent for a bike is simply rentPerHour * hours
        return getRentPerHour() * hours;
    }

    @Override
    public String displayDetails() {
        return super.displayDetails() + ", Type: Bike, Engine: " + engineCapacity + "cc";
    }
}
