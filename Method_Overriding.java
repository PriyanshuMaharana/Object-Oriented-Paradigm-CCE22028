// Superclass
class Vehicle {
    void run() {
        System.out.println("Vehicle is running.");
    }
}

// Subclass
class Bike extends Vehicle {
    // Overriding the run method of the Vehicle class
    @Override
    void run() {
        System.out.println("Bike is running safely.");
    }
}

// Main class to demonstrate Method Overriding
public class MethodOverridingDemo {
    public static void main(String[] args) {
        System.out.println("--- Method Overriding Demo ---");
        
        // Creating an object of the subclass
        Bike myBike = new Bike();
        
        // This will call the overridden method in the Bike class
        myBike.run(); 
    }
}