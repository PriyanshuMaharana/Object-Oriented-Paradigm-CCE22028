// A class that demonstrates constructor overloading
class Box {
    double width, height, depth;

    // Default constructor: Initializes a unit cube
    Box() {
        System.out.println("Constructing a Box with no dimensions (default).");
        width = height = depth = 1;
    }

    // Constructor for a cube
    Box(double len) {
        System.out.println("Constructing a cube.");
        width = height = depth = len;
    }

    // Constructor for a cuboid
    Box(double w, double h, double d) {
        System.out.println("Constructing a cuboid.");
        width = w;
        height = h;
        depth = d;
    }

    // Method to calculate and return volume
    double volume() {
        return width * height * depth;
    }
}

// Main class to run the demo
public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        System.out.println("--- Constructor Overloading Demo ---");

        Box box1 = new Box();
        System.out.println("Volume of box1 is " + box1.volume());

        Box box2 = new Box(5);
        System.out.println("Volume of box2 is " + box2.volume());
        
        Box box3 = new Box(3, 4, 5);
        System.out.println("Volume of box3 is " + box3.volume());
    }
}