// A class that demonstrates method overloading
class Calculator {
    // Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Overloaded method to add three integers
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Overloaded method to add two double values
    public double add(double a, double b) {
        return a + b;
    }
}

// Main class to run the demo
public class MethodOverloadingDemo {
    public static void main(String[] args) {
        System.out.println("--- Method Overloading Demo ---");
        Calculator calc = new Calculator();
        
        System.out.println("Sum of 5 and 10 is: " + calc.add(5, 10));
        System.out.println("Sum of 5, 10, and 15 is: " + calc.add(5, 10, 15));
        System.out.println("Sum of 3.5 and 2.5 is: " + calc.add(3.5, 2.5));
    }
}