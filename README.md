# Vehicle Rental System (Java OOP + Swing GUI)



A complete, Object-Oriented Java application that provides a full graphical user interface for a vehicle rental service.

## Features
- **Role-Based Access**: 
  - **Admin** (`admin` / `admin123`): Can add new Cars and Bikes to the fleet, as well as rent and return vehicles.
  - **User** (`user` / `user123`): Can view available vehicles, rent vehicles, and return them.
- **Polymorphism & Inheritance**: The system uses an abstract `Vehicle` base class with `Car` and `Bike` subclasses that provide specific implementations for rent calculations and information displays.
- **Encapsulation**: All data fields are kept private and accessed via getters and setters.
- **Swing UI**: Features dynamic interactive elements like `JTable` for displaying records, and `JOptionPane` dialogs for taking user input.
- **Dynamic Status Updates**: Automatically tracks and toggles vehicle availability and calculates final rental bills based on hours rented.

## Package Structure
- `model/`: Contains `Vehicle.java`, `Car.java`, and `Bike.java` (The Data Models).
- `service/`: Contains `RentalService.java` (The Core Business Logic).
- `ui/`: Contains `LoginGUI.java` and `MainGUI.java` (The View and Interactive Elements).
- `Main.java`: The Entry Point for the application.

## Prerequisites
- Java Development Kit (JDK) 8 or higher.

## How to Run
1. Open your terminal in the project's root directory.
2. Compile the Java files:
   ```bash
   javac -d out Main.java model/*.java service/*.java ui/*.java
   ```
3. Run the application:
   ```bash
   java -cp out Main
   ```

## Usage
1. Upon running the application, a **Login Screen** will appear.
2. Log in as an **Admin** to access all features, or as a **User** to browse and rent vehicles.
3. The main dashboard updates live as you rent or return vehicles.

## Error Handling
The application safely handles invalid inputs (e.g. text instead of numbers) using Java's robust `try-catch` exception handling system, ensuring the program does not crash during runtime.

---
**Developed by Jyothi**
